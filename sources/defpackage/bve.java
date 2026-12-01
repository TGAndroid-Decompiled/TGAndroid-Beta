package defpackage;

import java.util.Collections;
import java.util.Map;
public final class bve {
    public static volatile bve a;
    public static volatile bve b;
    public static final bve c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (bve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
