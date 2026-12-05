package defpackage;
public abstract class ad3 {
    public static final vf3 a;

    static {
        String str;
        boolean z;
        vf3 vf3Var;
        int i = lob.a;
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
            vf3Var = zc3.w;
        } else {
            pe3 pe3Var = dr3.a;
            oi5 oi5Var = kn6.a;
            oi5 oi5Var2 = oi5Var.e;
            vf3Var = oi5Var;
            if (oi5Var == null) {
                vf3Var = zc3.w;
            }
        }
        a = vf3Var;
    }
}
