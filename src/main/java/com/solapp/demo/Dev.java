package com.solapp.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {
//    @Autowired //field injection
    @Autowired
    public void  setLaptop(Laptop laptop){
        this.laptop = laptop;
    }
    private Laptop laptop;
    public void build(){
        laptop.compile();
        System.out.println("Solomon is back to coding");
    }
}
