package defpackage;
public abstract class kb3 {
    public static final ee3 a;

    static {
        String str;
        boolean z;
        ee3 ee3Var;
        int i = sjb.a;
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
            ee3Var = jb3.w;
        } else {
            zc3 zc3Var = lp3.a;
            jf5 jf5Var = ek6.a;
            jf5 jf5Var2 = jf5Var.e;
            ee3Var = jf5Var;
            if (jf5Var == null) {
                ee3Var = jb3.w;
            }
        }
        a = ee3Var;
    }
}
