package defpackage;

import java.util.HashSet;
public abstract class h57 {
    public static final HashSet a = new HashSet();
    public static String b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (h57.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (h57.class) {
            str = b;
        }
        return str;
    }
}
