package defpackage;
public abstract class hye {
    public static wy2 a(wy2 wy2Var) {
        xy2 xy2Var;
        wy2 intercepted;
        wy2Var.getClass();
        if (wy2Var instanceof xy2) {
            xy2Var = (xy2) wy2Var;
        } else {
            xy2Var = null;
        }
        if (xy2Var != null && (intercepted = xy2Var.intercepted()) != null) {
            return intercepted;
        }
        return wy2Var;
    }
}
