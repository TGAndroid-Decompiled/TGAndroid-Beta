package defpackage;
public abstract class qd3 {
    public static final gh3 a;

    static {
        String str;
        boolean z;
        gh3 gh3Var;
        int i = ipb.a;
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
            gh3Var = pd3.w;
        } else {
            jf3 jf3Var = qs3.a;
            zk5 zk5Var = xp6.a;
            zk5 zk5Var2 = zk5Var.e;
            gh3Var = zk5Var;
            if (zk5Var == null) {
                gh3Var = pd3.w;
            }
        }
        a = gh3Var;
    }
}
