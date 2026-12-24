package defpackage;
public abstract class rd3 {
    public static final og3 a;

    static {
        String str;
        boolean z;
        og3 og3Var;
        int i = ptb.a;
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
            og3Var = qd3.w;
        } else {
            if3 if3Var = es3.a;
            il5 il5Var = kq6.a;
            il5 il5Var2 = il5Var.e;
            og3Var = il5Var;
            if (il5Var == null) {
                og3Var = qd3.w;
            }
        }
        a = og3Var;
    }
}
