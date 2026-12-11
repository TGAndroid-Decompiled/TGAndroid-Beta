package defpackage;

import java.util.Collections;
import java.util.Map;
public final class da4 {
    public static volatile da4 a;
    public static final da4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static da4 a() {
        da4 da4Var;
        o49 o49Var = o49.c;
        da4 da4Var2 = a;
        if (da4Var2 == null) {
            synchronized (da4.class) {
                da4Var = a;
                if (da4Var == null) {
                    Class cls = ca4.a;
                    da4 da4Var3 = null;
                    if (cls != null) {
                        try {
                            da4Var3 = (da4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (da4Var3 != null) {
                        da4Var = da4Var3;
                    } else {
                        da4Var = b;
                    }
                    a = da4Var;
                }
            }
            return da4Var;
        }
        return da4Var2;
    }
}
