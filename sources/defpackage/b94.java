package defpackage;

import java.util.Collections;
import java.util.Map;
public final class b94 {
    public static volatile b94 a;
    public static final b94 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static b94 a() {
        b94 b94Var;
        h19 h19Var = h19.c;
        b94 b94Var2 = a;
        if (b94Var2 == null) {
            synchronized (b94.class) {
                b94Var = a;
                if (b94Var == null) {
                    Class cls = a94.a;
                    b94 b94Var3 = null;
                    if (cls != null) {
                        try {
                            b94Var3 = (b94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (b94Var3 != null) {
                        b94Var = b94Var3;
                    } else {
                        b94Var = b;
                    }
                    a = b94Var;
                }
            }
            return b94Var;
        }
        return b94Var2;
    }
}
