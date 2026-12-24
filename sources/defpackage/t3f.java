package defpackage;

import java.util.Collections;
import java.util.Map;
public final class t3f {
    public static volatile t3f a;
    public static volatile t3f b;
    public static final t3f c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (t3f.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
