package defpackage;

import java.util.Collections;
import java.util.Map;
public final class g84 {
    public static volatile g84 a;
    public static final g84 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static g84 a() {
        g84 g84Var;
        d09 d09Var = d09.c;
        g84 g84Var2 = a;
        if (g84Var2 == null) {
            synchronized (g84.class) {
                g84Var = a;
                if (g84Var == null) {
                    Class cls = f84.a;
                    g84 g84Var3 = null;
                    if (cls != null) {
                        try {
                            g84Var3 = (g84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (g84Var3 != null) {
                        g84Var = g84Var3;
                    } else {
                        g84Var = b;
                    }
                    a = g84Var;
                }
            }
            return g84Var;
        }
        return g84Var2;
    }
}
