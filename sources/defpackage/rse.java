package defpackage;

import java.util.Collections;
import java.util.Map;
public final class rse {
    public static volatile rse a;
    public static volatile rse b;
    public static final rse c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (rse.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
