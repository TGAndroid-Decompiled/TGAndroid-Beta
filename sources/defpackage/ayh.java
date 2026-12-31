package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ayh {
    public static volatile ayh a;
    public static volatile ayh b;
    public static final ayh c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (ayh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
