package defpackage;

import java.util.Collections;
import java.util.Map;
public final class aa4 {
    public static volatile aa4 a;
    public static final aa4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static aa4 a() {
        aa4 aa4Var;
        o39 o39Var = o39.c;
        aa4 aa4Var2 = a;
        if (aa4Var2 == null) {
            synchronized (aa4.class) {
                aa4Var = a;
                if (aa4Var == null) {
                    Class cls = z94.a;
                    aa4 aa4Var3 = null;
                    if (cls != null) {
                        try {
                            aa4Var3 = (aa4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (aa4Var3 != null) {
                        aa4Var = aa4Var3;
                    } else {
                        aa4Var = b;
                    }
                    a = aa4Var;
                }
            }
            return aa4Var;
        }
        return aa4Var2;
    }
}
