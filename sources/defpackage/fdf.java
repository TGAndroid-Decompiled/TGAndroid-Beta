package defpackage;
public abstract class fdf {
    public static v13 a(v13 v13Var) {
        w13 w13Var;
        v13 intercepted;
        v13Var.getClass();
        if (v13Var instanceof w13) {
            w13Var = (w13) v13Var;
        } else {
            w13Var = null;
        }
        if (w13Var != null && (intercepted = w13Var.intercepted()) != null) {
            return intercepted;
        }
        return v13Var;
    }
}
