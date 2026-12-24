package defpackage;

import java.util.Collections;
import java.util.Map;
public final class if4 {
    public static volatile if4 a;
    public static final if4 b;

    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        b = obj;
    }

    public static if4 a() {
        if4 if4Var;
        ge9 ge9Var = ge9.c;
        if4 if4Var2 = a;
        if (if4Var2 == null) {
            synchronized (if4.class) {
                if4Var = a;
                if (if4Var == null) {
                    Class cls = hf4.a;
                    if4 if4Var3 = null;
                    if (cls != null) {
                        try {
                            if4Var3 = (if4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    if (if4Var3 != null) {
                        if4Var = if4Var3;
                    } else {
                        if4Var = b;
                    }
                    a = if4Var;
                }
            }
            return if4Var;
        }
        return if4Var2;
    }
}
