package defpackage;

import java.util.Collections;
import java.util.Map;
public final class nb4 {
    public static volatile nb4 a;
    public static final nb4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static nb4 a() {
        nb4 nb4Var;
        x69 x69Var = x69.c;
        nb4 nb4Var2 = a;
        if (nb4Var2 == null) {
            synchronized (nb4.class) {
                nb4Var = a;
                if (nb4Var == null) {
                    Class cls = mb4.a;
                    nb4 nb4Var3 = null;
                    if (cls != null) {
                        try {
                            nb4Var3 = (nb4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (nb4Var3 != null) {
                        nb4Var = nb4Var3;
                    } else {
                        nb4Var = b;
                    }
                    a = nb4Var;
                }
            }
            return nb4Var;
        }
        return nb4Var2;
    }
}
