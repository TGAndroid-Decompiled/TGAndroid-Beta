package defpackage;
public abstract class rd3 {
    public static final hh3 a;

    static {
        String str;
        boolean z;
        hh3 hh3Var;
        int i = prb.a;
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
            hh3Var = qd3.w;
        } else {
            kf3 kf3Var = rs3.a;
            bl5 bl5Var = sq6.a;
            bl5 bl5Var2 = bl5Var.e;
            hh3Var = bl5Var;
            if (bl5Var == null) {
                hh3Var = qd3.w;
            }
        }
        a = hh3Var;
    }
}
