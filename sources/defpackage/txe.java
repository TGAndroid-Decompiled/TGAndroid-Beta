package defpackage;

import java.util.Collections;
import java.util.Map;
public final class txe {
    public static volatile txe a;
    public static volatile txe b;
    public static final txe c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (txe.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
