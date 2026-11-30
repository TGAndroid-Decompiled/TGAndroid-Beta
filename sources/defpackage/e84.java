package defpackage;

import java.util.Collections;
import java.util.Map;
public final class e84 {
    public static volatile e84 a;
    public static final e84 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static e84 a() {
        e84 e84Var;
        uy8 uy8Var = uy8.c;
        e84 e84Var2 = a;
        if (e84Var2 == null) {
            synchronized (e84.class) {
                e84Var = a;
                if (e84Var == null) {
                    Class cls = d84.a;
                    e84 e84Var3 = null;
                    if (cls != null) {
                        try {
                            e84Var3 = (e84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (e84Var3 != null) {
                        e84Var = e84Var3;
                    } else {
                        e84Var = b;
                    }
                    a = e84Var;
                }
            }
            return e84Var;
        }
        return e84Var2;
    }
}
