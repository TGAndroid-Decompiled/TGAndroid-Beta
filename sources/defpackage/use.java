package defpackage;
public abstract class use {
    public static ix2 a(ix2 ix2Var) {
        jx2 jx2Var;
        ix2 intercepted;
        ix2Var.getClass();
        if (ix2Var instanceof jx2) {
            jx2Var = (jx2) ix2Var;
        } else {
            jx2Var = null;
        }
        if (jx2Var != null && (intercepted = jx2Var.intercepted()) != null) {
            return intercepted;
        }
        return ix2Var;
    }
}
