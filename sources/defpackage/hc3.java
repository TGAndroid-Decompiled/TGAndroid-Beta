package defpackage;
public abstract class hc3 {
    public static final cf3 a;

    static {
        String str;
        boolean z;
        cf3 cf3Var;
        int i = bmb.a;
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
            wd3 wd3Var = hq3.a;
            kh5 kh5Var = fm6.a;
            kh5 kh5Var2 = kh5Var.e;
            cf3Var = kh5Var;
            if (kh5Var == null) {
                cf3Var = gc3.w;
            }
        }
        a = cf3Var;
    }
}
