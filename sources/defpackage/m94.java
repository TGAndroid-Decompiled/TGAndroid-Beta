package defpackage;

import java.util.Collections;
import java.util.Map;
public final class m94 {
    public static volatile m94 a;
    public static final m94 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static m94 a() {
        m94 m94Var;
        q19 q19Var = q19.c;
        m94 m94Var2 = a;
        if (m94Var2 == null) {
            synchronized (m94.class) {
                m94Var = a;
                if (m94Var == null) {
                    Class cls = l94.a;
                    m94 m94Var3 = null;
                    if (cls != null) {
                        try {
                            m94Var3 = (m94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (m94Var3 != null) {
                        m94Var = m94Var3;
                    } else {
                        m94Var = b;
                    }
                    a = m94Var;
                }
            }
            return m94Var;
        }
        return m94Var2;
    }
}
