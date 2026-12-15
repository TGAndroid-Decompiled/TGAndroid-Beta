package defpackage;
public abstract class f1f {
    public static qz2 a(qz2 qz2Var) {
        rz2 rz2Var;
        qz2 intercepted;
        qz2Var.getClass();
        if (qz2Var instanceof rz2) {
            rz2Var = (rz2) qz2Var;
        } else {
            rz2Var = null;
        }
        if (rz2Var != null && (intercepted = rz2Var.intercepted()) != null) {
            return intercepted;
        }
        return qz2Var;
    }
}
