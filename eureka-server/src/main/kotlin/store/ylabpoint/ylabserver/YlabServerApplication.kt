package store.ylabpoint.ylabserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer

@EnableEurekaServer
@SpringBootApplication
class YlabServerApplication

fun main(args: Array<String>) {
    runApplication<YlabServerApplication>(*args)
}
