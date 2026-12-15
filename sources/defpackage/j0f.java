package defpackage;

import java.util.Collections;
import java.util.Map;
public final class j0f {
    public static volatile j0f a;
    public static volatile j0f b;
    public static final j0f c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (j0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
