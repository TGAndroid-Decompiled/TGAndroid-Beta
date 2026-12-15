package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ua4 {
    public static volatile ua4 a;
    public static final ua4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static ua4 a() {
        ua4 ua4Var;
        u59 u59Var = u59.c;
        ua4 ua4Var2 = a;
        if (ua4Var2 == null) {
            synchronized (ua4.class) {
                ua4Var = a;
                if (ua4Var == null) {
                    Class cls = ta4.a;
                    ua4 ua4Var3 = null;
                    if (cls != null) {
                        try {
                            ua4Var3 = (ua4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (ua4Var3 != null) {
                        ua4Var = ua4Var3;
                    } else {
                        ua4Var = b;
                    }
                    a = ua4Var;
                }
            }
            return ua4Var;
        }
        return ua4Var2;
    }
}
