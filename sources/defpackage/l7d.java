package defpackage;

import java.util.TimeZone;
public abstract class l7d {
    public static String a;
    public static k7d b;

    public static boolean a() {
        String id = TimeZone.getDefault().getID();
        if (!id.startsWith("US/") && !"America/Nassau".equals(id) && !"America/Belize".equals(id) && !"America/Cayman".equals(id) && !"Pacific/Palau".equals(id)) {
            return true;
        }
        return false;
    }
}
