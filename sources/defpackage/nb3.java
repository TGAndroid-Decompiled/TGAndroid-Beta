package defpackage;
public abstract class nb3 {
    public static final he3 a;

    static {
        String str;
        boolean z;
        he3 he3Var;
        int i = zkb.a;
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
            he3Var = mb3.w;
        } else {
            cd3 cd3Var = op3.a;
            ng5 ng5Var = il6.a;
            ng5 ng5Var2 = ng5Var.e;
            he3Var = ng5Var;
            if (ng5Var == null) {
                he3Var = mb3.w;
            }
        }
        a = he3Var;
    }
}
