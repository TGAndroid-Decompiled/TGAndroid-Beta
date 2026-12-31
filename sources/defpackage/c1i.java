package defpackage;
public abstract class c1i {
    public static hx2 a(hx2 hx2Var) {
        ix2 ix2Var;
        hx2 intercepted;
        hx2Var.getClass();
        if (hx2Var instanceof ix2) {
            ix2Var = (ix2) hx2Var;
        } else {
            ix2Var = null;
        }
        if (ix2Var != null && (intercepted = ix2Var.intercepted()) != null) {
            return intercepted;
        }
        return hx2Var;
    }
}
