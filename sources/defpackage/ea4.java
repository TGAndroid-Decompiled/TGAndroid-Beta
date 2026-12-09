package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ea4 {
    public static volatile ea4 a;
    public static final ea4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static ea4 a() {
        ea4 ea4Var;
        z49 z49Var = z49.c;
        ea4 ea4Var2 = a;
        if (ea4Var2 == null) {
            synchronized (ea4.class) {
                ea4Var = a;
                if (ea4Var == null) {
                    Class cls = da4.a;
                    ea4 ea4Var3 = null;
                    if (cls != null) {
                        try {
                            ea4Var3 = (ea4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (ea4Var3 != null) {
                        ea4Var = ea4Var3;
                    } else {
                        ea4Var = b;
                    }
                    a = ea4Var;
                }
            }
            return ea4Var;
        }
        return ea4Var2;
    }
}
