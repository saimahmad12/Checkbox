package com.example.checkbox;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox pizza,burger,coffee;
    Button btn1;
    TextView txt1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        pizza=findViewById(R.id.checkBox1);
        coffee=findViewById(R.id.checkBox2);
        burger=findViewById(R.id.checkBox3);
        btn1=findViewById(R.id.button_order);
        txt1=findViewById(R.id.tv_amount);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int totalamount=0;
                StringBuilder result=new StringBuilder();
                result.append("Selected items:");
                if(pizza.isChecked())
                {
                    result.append("\nPizza 1000Rs");
                    totalamount+=1000;
                }

                if(coffee.isChecked())
                {
                    result.append("\nCoffee 500Rs");
                    totalamount+=500;
                }

                if(burger.isChecked())
                {
                    result.append("\nBurger 1200Rs");
                    totalamount+=1200;
                }
                result.append("\nTotal: "+totalamount+"Rs");

                txt1.setText(result.toString());
                Toast.makeText(getApplicationContext(),result.toString(), Toast.LENGTH_SHORT).show();
            }
        });

    }
}