package defpackage;

import java.util.Collections;
import java.util.Map;
public final class smh {
    public static volatile smh a;
    public static volatile smh b;
    public static final smh c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (smh.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
