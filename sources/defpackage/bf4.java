package defpackage;

import java.util.Collections;
import java.util.Map;
public final class bf4 {
    public static volatile bf4 a;
    public static final bf4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static bf4 a() {
        bf4 bf4Var;
        ce9 ce9Var = ce9.c;
        bf4 bf4Var2 = a;
        if (bf4Var2 == null) {
            synchronized (bf4.class) {
                bf4Var = a;
                if (bf4Var == null) {
                    Class cls = af4.a;
                    bf4 bf4Var3 = null;
                    if (cls != null) {
                        try {
                            bf4Var3 = (bf4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (bf4Var3 != null) {
                        bf4Var = bf4Var3;
                    } else {
                        bf4Var = b;
                    }
                    a = bf4Var;
                }
            }
            return bf4Var;
        }
        return bf4Var2;
    }
}
