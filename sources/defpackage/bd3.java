package defpackage;
public abstract class bd3 {
    public static final wf3 a;

    static {
        String str;
        boolean z;
        wf3 wf3Var;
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
            wf3Var = ad3.w;
        } else {
            qe3 qe3Var = dr3.a;
            gi5 gi5Var = an6.a;
            gi5 gi5Var2 = gi5Var.e;
            wf3Var = gi5Var;
            if (gi5Var == null) {
                wf3Var = ad3.w;
            }
        }
        a = wf3Var;
    }
}
