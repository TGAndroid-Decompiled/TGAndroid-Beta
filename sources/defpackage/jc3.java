package defpackage;
public abstract class jc3 {
    public static final ff3 a;

    static {
        String str;
        boolean z;
        ff3 ff3Var;
        int i = ckb.a;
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
            ff3Var = ic3.w;
        } else {
            yd3 yd3Var = iq3.a;
            eg5 eg5Var = zk6.a;
            eg5 eg5Var2 = eg5Var.e;
            ff3Var = eg5Var;
            if (eg5Var == null) {
                ff3Var = ic3.w;
            }
        }
        a = ff3Var;
    }
}
