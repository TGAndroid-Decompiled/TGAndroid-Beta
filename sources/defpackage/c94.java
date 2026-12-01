package defpackage;

import java.util.Collections;
import java.util.Map;
public final class c94 {
    public static volatile c94 a;
    public static final c94 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static c94 a() {
        c94 c94Var;
        g19 g19Var = g19.c;
        c94 c94Var2 = a;
        if (c94Var2 == null) {
            synchronized (c94.class) {
                c94Var = a;
                if (c94Var == null) {
                    Class cls = b94.a;
                    c94 c94Var3 = null;
                    if (cls != null) {
                        try {
                            c94Var3 = (c94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (c94Var3 != null) {
                        c94Var = c94Var3;
                    } else {
                        c94Var = b;
                    }
                    a = c94Var;
                }
            }
            return c94Var;
        }
        return c94Var2;
    }
}
