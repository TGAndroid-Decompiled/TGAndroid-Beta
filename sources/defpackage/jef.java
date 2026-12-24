package defpackage;
public abstract class jef {
    public static x13 a(x13 x13Var) {
        y13 y13Var;
        x13 intercepted;
        x13Var.getClass();
        if (x13Var instanceof y13) {
            y13Var = (y13) x13Var;
        } else {
            y13Var = null;
        }
        if (y13Var != null && (intercepted = y13Var.intercepted()) != null) {
            return intercepted;
        }
        return x13Var;
    }
}
