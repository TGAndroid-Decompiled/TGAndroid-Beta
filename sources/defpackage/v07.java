package defpackage;

import java.util.HashSet;
public abstract class v07 {
    public static final HashSet a = new HashSet();
    public static String b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (v07.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (v07.class) {
            str = b;
        }
        return str;
    }
}
