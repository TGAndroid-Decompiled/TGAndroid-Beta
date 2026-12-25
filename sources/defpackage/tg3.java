package defpackage;
public abstract class tg3 {
    public static final ik3 a;

    static {
        String str;
        boolean z;
        ik3 ik3Var;
        int i = g0c.a;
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
            ik3Var = sg3.w;
        } else {
            ki3 ki3Var = vv3.a;
            sq5 sq5Var = jw6.a;
            sq5 sq5Var2 = sq5Var.e;
            ik3Var = sq5Var;
            if (sq5Var == null) {
                ik3Var = sg3.w;
            }
        }
        a = ik3Var;
    }
}
