package defpackage;

import java.util.Collections;
import java.util.Map;
public final class h0f {
    public static volatile h0f a;
    public static volatile h0f b;
    public static final h0f c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (h0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
