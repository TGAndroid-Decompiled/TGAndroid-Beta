package defpackage;
public abstract class ld3 {
    public static final fg3 a;

    static {
        String str;
        boolean z;
        fg3 fg3Var;
        int i = ppb.a;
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
            fg3Var = kd3.w;
        } else {
            af3 af3Var = lr3.a;
            yj5 yj5Var = wo6.a;
            yj5 yj5Var2 = yj5Var.e;
            fg3Var = yj5Var;
            if (yj5Var == null) {
                fg3Var = kd3.w;
            }
        }
        a = fg3Var;
    }
}
