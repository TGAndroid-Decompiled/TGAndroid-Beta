package defpackage;

import java.util.Collections;
import java.util.Map;
public final class l0f {
    public static volatile l0f a;
    public static volatile l0f b;
    public static final l0f c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (l0f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
