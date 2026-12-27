package defpackage;

import java.util.Collections;
import java.util.Map;
public final class lwg {
    public static volatile lwg a;
    public static volatile lwg b;
    public static final lwg c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (lwg.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
