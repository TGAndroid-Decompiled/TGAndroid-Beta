package defpackage;

import java.util.Collections;
import java.util.Map;
public final class fse {
    public static volatile fse a;
    public static volatile fse b;
    public static final fse c;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        c = obj;
    }

    public static void a() {
        if (a == null) {
            synchronized (fse.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
