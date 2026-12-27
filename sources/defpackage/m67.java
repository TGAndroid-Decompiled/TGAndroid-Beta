package defpackage;

import java.util.HashSet;
public abstract class m67 {
    public static final HashSet a = new HashSet();
    public static String b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (m67.class) {
            if (a.add(str)) {
                b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (m67.class) {
            str = b;
        }
        return str;
    }
}
