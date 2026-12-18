package defpackage;
public abstract class rf3 {
    public static final fj3 a;

    static {
        String str;
        boolean z;
        fj3 fj3Var;
        int i = lzb.a;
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
            fj3Var = qf3.w;
        } else {
            ih3 ih3Var = qu3.a;
            pp5 pp5Var = cv6.a;
            pp5 pp5Var2 = pp5Var.e;
            fj3Var = pp5Var;
            if (pp5Var == null) {
                fj3Var = qf3.w;
            }
        }
        a = fj3Var;
    }
}
