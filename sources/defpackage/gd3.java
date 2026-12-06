package defpackage;
public abstract class gd3 {
    public static final bg3 a;

    static {
        String str;
        boolean z;
        bg3 bg3Var;
        int i = tob.a;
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
            bg3Var = fd3.w;
        } else {
            ve3 ve3Var = ir3.a;
            ui5 ui5Var = qn6.a;
            ui5 ui5Var2 = ui5Var.e;
            bg3Var = ui5Var;
            if (ui5Var == null) {
                bg3Var = fd3.w;
            }
        }
        a = bg3Var;
    }
}
