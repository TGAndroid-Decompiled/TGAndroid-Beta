package defpackage;
public abstract class kje {
    public static oy2 a(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        if (vu5.a(oy2Var.getKey(), py2Var)) {
            return oy2Var;
        }
        return null;
    }

    public static qy2 b(oy2 oy2Var, py2 py2Var) {
        py2Var.getClass();
        if (vu5.a(oy2Var.getKey(), py2Var)) {
            return d44.a;
        }
        return oy2Var;
    }

    public static qy2 c(oy2 oy2Var, qy2 qy2Var) {
        qy2Var.getClass();
        if (qy2Var == d44.a) {
            return oy2Var;
        }
        return (qy2) qy2Var.fold(oy2Var, new ao2((byte) 1));
    }
}
