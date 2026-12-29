package defpackage;

import java.util.Collections;
import java.util.Map;
public final class mqh {
    public static volatile mqh a;
    public static volatile mqh b;
    public static final mqh c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (mqh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
