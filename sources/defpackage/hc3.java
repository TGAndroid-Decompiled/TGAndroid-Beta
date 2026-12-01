package defpackage;
public abstract class hc3 {
    public static final cf3 a;

    static {
        String str;
        boolean z;
        cf3 cf3Var;
        int i = emb.a;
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
            cf3Var = gc3.w;
        } else {
            wd3 wd3Var = iq3.a;
            lh5 lh5Var = gm6.a;
            lh5 lh5Var2 = lh5Var.e;
            cf3Var = lh5Var;
            if (lh5Var == null) {
                cf3Var = gc3.w;
            }
        }
        a = cf3Var;
    }
}
