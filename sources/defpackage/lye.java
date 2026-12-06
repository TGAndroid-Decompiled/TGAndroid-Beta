package defpackage;
public abstract class lye {
    public static bz2 a(bz2 bz2Var) {
        cz2 cz2Var;
        bz2 intercepted;
        bz2Var.getClass();
        if (bz2Var instanceof cz2) {
            cz2Var = (cz2) bz2Var;
        } else {
            cz2Var = null;
        }
        if (cz2Var != null && (intercepted = cz2Var.intercepted()) != null) {
            return intercepted;
        }
        return bz2Var;
    }
}
