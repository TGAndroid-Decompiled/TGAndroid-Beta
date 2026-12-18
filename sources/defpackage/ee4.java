package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ee4 {
    public static volatile ee4 a;
    public static final ee4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static ee4 a() {
        ee4 ee4Var;
        oc9 oc9Var = oc9.c;
        ee4 ee4Var2 = a;
        if (ee4Var2 == null) {
            synchronized (ee4.class) {
                ee4Var = a;
                if (ee4Var == null) {
                    Class cls = de4.a;
                    ee4 ee4Var3 = null;
                    if (cls != null) {
                        try {
                            ee4Var3 = (ee4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (ee4Var3 != null) {
                        ee4Var = ee4Var3;
                    } else {
                        ee4Var = b;
                    }
                    a = ee4Var;
                }
            }
            return ee4Var;
        }
        return ee4Var2;
    }
}
