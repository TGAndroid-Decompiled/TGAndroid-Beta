package defpackage;

import java.util.Collections;
import java.util.Map;
public final class eye {
    public static volatile eye a;
    public static volatile eye b;
    public static final eye c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (eye.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
