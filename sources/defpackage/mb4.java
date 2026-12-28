package defpackage;

import java.util.Collections;
import java.util.Map;
public final class mb4 {
    public static volatile mb4 a;
    public static final mb4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static mb4 a() {
        mb4 mb4Var;
        f59 f59Var = f59.c;
        mb4 mb4Var2 = a;
        if (mb4Var2 == null) {
            synchronized (mb4.class) {
                mb4Var = a;
                if (mb4Var == null) {
                    Class cls = lb4.a;
                    mb4 mb4Var3 = null;
                    if (cls != null) {
                        try {
                            mb4Var3 = (mb4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (mb4Var3 != null) {
                        mb4Var = mb4Var3;
                    } else {
                        mb4Var = b;
                    }
                    a = mb4Var;
                }
            }
            return mb4Var;
        }
        return mb4Var2;
    }
}
