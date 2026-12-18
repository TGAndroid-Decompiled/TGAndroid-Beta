package defpackage;

import java.util.Collections;
import java.util.Map;
public final class saf {
    public static volatile saf a;
    public static volatile saf b;
    public static final saf c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (saf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
