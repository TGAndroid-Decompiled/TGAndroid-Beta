package defpackage;
public abstract class m4f {
    public static nz2 a(nz2 nz2Var) {
        oz2 oz2Var;
        nz2 intercepted;
        nz2Var.getClass();
        if (nz2Var instanceof oz2) {
            oz2Var = (oz2) nz2Var;
        } else {
            oz2Var = null;
        }
        if (oz2Var != null && (intercepted = oz2Var.intercepted()) != null) {
            return intercepted;
        }
        return nz2Var;
    }
}
