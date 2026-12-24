package defpackage;

import java.util.Collections;
import java.util.Map;
public final class fdf {
    public static volatile fdf a;
    public static volatile fdf b;
    public static final fdf c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (fdf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
