package com.example.listviewprac;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView mylistview = findViewById(R.id.mylistview);

        String[] apps = {"Whatsapp","Instagram","Facebook","Twitter","Zomato","Swiggy","Amazon","Flipkart","Microsoft","Zepto","Blinkit","Bigbasket","Youtube","Capcut"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, apps);

        mylistview.setAdapter(adapter);

        mylistview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String clickedapp=apps[position];
                Snackbar.make(view,"You tapped: "+clickedapp,Snackbar.LENGTH_SHORT).show();
            }
        });
    }


    }
