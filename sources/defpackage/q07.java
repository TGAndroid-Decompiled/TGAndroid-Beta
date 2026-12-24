package defpackage;

import java.util.HashSet;
public abstract class q07 {
    public static final HashSet a = new HashSet();
    public static String b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (q07.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (q07.class) {
            str = b;
        }
        return str;
    }
}
