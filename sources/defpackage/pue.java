package defpackage;
public abstract class pue {
    public static kx2 a(kx2 kx2Var) {
        lx2 lx2Var;
        kx2 intercepted;
        kx2Var.getClass();
        if (kx2Var instanceof lx2) {
            lx2Var = (lx2) kx2Var;
        } else {
            lx2Var = null;
        }
        if (lx2Var != null && (intercepted = lx2Var.intercepted()) != null) {
            return intercepted;
        }
        return kx2Var;
    }
}
