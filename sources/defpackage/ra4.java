package defpackage;

import java.util.Collections;
import java.util.Map;
public final class ra4 {
    public static volatile ra4 a;
    public static final ra4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static ra4 a() {
        ra4 ra4Var;
        q59 q59Var = q59.c;
        ra4 ra4Var2 = a;
        if (ra4Var2 == null) {
            synchronized (ra4.class) {
                ra4Var = a;
                if (ra4Var == null) {
                    Class cls = qa4.a;
                    ra4 ra4Var3 = null;
                    if (cls != null) {
                        try {
                            ra4Var3 = (ra4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (ra4Var3 != null) {
                        ra4Var = ra4Var3;
                    } else {
                        ra4Var = b;
                    }
                    a = ra4Var;
                }
            }
            return ra4Var;
        }
        return ra4Var2;
    }
}
