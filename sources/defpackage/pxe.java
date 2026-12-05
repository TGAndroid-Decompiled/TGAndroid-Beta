package defpackage;

import java.util.Collections;
import java.util.Map;
public final class pxe {
    public static volatile pxe a;
    public static volatile pxe b;
    public static final pxe c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (pxe.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
