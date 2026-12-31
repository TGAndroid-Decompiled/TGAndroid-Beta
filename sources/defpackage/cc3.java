package defpackage;
public abstract class cc3 {
    public static final qf3 a;

    static {
        String str;
        boolean z;
        qf3 qf3Var;
        int i = ekb.a;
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
            qf3Var = bc3.w;
        } else {
            sd3 sd3Var = br3.a;
            zh5 zh5Var = bn6.a;
            zh5 zh5Var2 = zh5Var.e;
            qf3Var = zh5Var;
            if (zh5Var == null) {
                qf3Var = bc3.w;
            }
        }
        a = qf3Var;
    }
}
