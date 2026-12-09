package defpackage;

import java.util.Collections;
import java.util.Map;
public final class nye {
    public static volatile nye a;
    public static volatile nye b;
    public static final nye c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (nye.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
