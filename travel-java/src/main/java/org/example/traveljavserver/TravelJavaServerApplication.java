package org.example.traveljavserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TravelJavaServerApplication {

    public static void main(String[] args) {
        // 启动 Spring 容器并加载后端接口、服务和配置。
        SpringApplication.run(TravelJavaServerApplication.class, args);
    }

}
