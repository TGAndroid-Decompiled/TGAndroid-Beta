package defpackage;
public abstract class ad3 {
    public static final vf3 a;

    static {
        String str;
        boolean z;
        vf3 vf3Var;
        int i = ymb.a;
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
            pe3 pe3Var = cr3.a;
            fi5 fi5Var = zm6.a;
            fi5 fi5Var2 = fi5Var.e;
            vf3Var = fi5Var;
            if (fi5Var == null) {
                vf3Var = zc3.w;
            }
        }
        a = vf3Var;
    }
}
