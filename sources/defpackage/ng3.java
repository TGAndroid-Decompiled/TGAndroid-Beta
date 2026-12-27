package defpackage;
public abstract class ng3 {
    public static final bk3 a;

    static {
        String str;
        boolean z;
        bk3 bk3Var;
        int i = g1c.a;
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
            bk3Var = mg3.w;
        } else {
            di3 di3Var = rv3.a;
            nq5 nq5Var = fw6.a;
            nq5 nq5Var2 = nq5Var.e;
            bk3Var = nq5Var;
            if (nq5Var == null) {
                bk3Var = mg3.w;
            }
        }
        a = bk3Var;
    }
}
