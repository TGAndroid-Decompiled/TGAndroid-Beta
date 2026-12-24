package defpackage;
public abstract class vg3 {
    public static final kk3 a;

    static {
        String str;
        boolean z;
        kk3 kk3Var;
        int i = n1c.a;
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
            kk3Var = ug3.w;
        } else {
            mi3 mi3Var = xv3.a;
            wq5 wq5Var = mw6.a;
            wq5 wq5Var2 = wq5Var.e;
            kk3Var = wq5Var;
            if (wq5Var == null) {
                kk3Var = ug3.w;
            }
        }
        a = kk3Var;
    }
}
