package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ave {
    public static volatile ave a;
    public static volatile ave b;
    public static final ave c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (ave.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
