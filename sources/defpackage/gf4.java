package defpackage;

import java.util.Collections;
import java.util.Map;
public final class gf4 {
    public static volatile gf4 a;
    public static final gf4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static gf4 a() {
        gf4 gf4Var;
        gd9 gd9Var = gd9.c;
        gf4 gf4Var2 = a;
        if (gf4Var2 == null) {
            synchronized (gf4.class) {
                gf4Var = a;
                if (gf4Var == null) {
                    Class cls = ff4.a;
                    gf4 gf4Var3 = null;
                    if (cls != null) {
                        try {
                            gf4Var3 = (gf4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (gf4Var3 != null) {
                        gf4Var = gf4Var3;
                    } else {
                        gf4Var = b;
                    }
                    a = gf4Var;
                }
            }
            return gf4Var;
        }
        return gf4Var2;
    }
}
