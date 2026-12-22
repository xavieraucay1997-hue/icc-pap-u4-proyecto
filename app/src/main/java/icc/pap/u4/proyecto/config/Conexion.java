package icc.pap.u4.proyecto.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Conexion {
    private Conexion() {}

    public static Connection abrir() throws SQLException {
        Configuracion config = Configuracion.cargar();
        //psql -h localhots -p 5432 -U ups -p ups123
        return DriverManager.getConnection(config.url(), config.usuario(), config.clave());
    }
}