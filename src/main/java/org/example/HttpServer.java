package org.example;

import org.example.config.Configuration;
import org.example.config.ConfigurationManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class HttpServer {
    public static void main(String[] args) {

        System.out.println("Server is running...");

        ConfigurationManager.getInstance().loadConfigFile("src/main/resources/http.json");
        Configuration confi = ConfigurationManager.getInstance().getCurrentConfig();

        System.out.println("Using prot : "+confi.getPort());
        System.out.println("Using WebRoot : "+confi.getWebroot());
       
    }
}