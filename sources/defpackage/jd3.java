package defpackage;
public abstract class jd3 {
    public static final eg3 a;

    static {
        String str;
        boolean z;
        eg3 eg3Var;
        int i = lpb.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z = Boolean.parseBoolean(str);
        } else {
            z = false;
        }
        if (!z) {
            eg3Var = id3.w;
        } else {
            ye3 ye3Var = kr3.a;
            xj5 xj5Var = vo6.a;
            xj5 xj5Var2 = xj5Var.e;
            eg3Var = xj5Var;
            if (xj5Var == null) {
                eg3Var = id3.w;
            }
        }
        a = eg3Var;
    }
}
