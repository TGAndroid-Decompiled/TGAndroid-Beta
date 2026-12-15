package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ta4 {
    public static volatile ta4 a;
    public static final ta4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static ta4 a() {
        ta4 ta4Var;
        t59 t59Var = t59.c;
        ta4 ta4Var2 = a;
        if (ta4Var2 == null) {
            synchronized (ta4.class) {
                ta4Var = a;
                if (ta4Var == null) {
                    Class cls = sa4.a;
                    ta4 ta4Var3 = null;
                    if (cls != null) {
                        try {
                            ta4Var3 = (ta4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (ta4Var3 != null) {
                        ta4Var = ta4Var3;
                    } else {
                        ta4Var = b;
                    }
                    a = ta4Var;
                }
            }
            return ta4Var;
        }
        return ta4Var2;
    }
}
