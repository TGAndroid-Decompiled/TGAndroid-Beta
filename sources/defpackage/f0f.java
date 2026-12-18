package defpackage;
public abstract class f0f {
    public static g13 a(g13 g13Var, h13 h13Var) {
        h13Var.getClass();
        if (j36.a(g13Var.getKey(), h13Var)) {
            return g13Var;
        }
        return null;
    }

    public static i13 b(g13 g13Var, h13 h13Var) {
        h13Var.getClass();
        if (j36.a(g13Var.getKey(), h13Var)) {
            return o84.a;
        }
        return g13Var;
    }

    public static i13 c(g13 g13Var, i13 i13Var) {
        i13Var.getClass();
        if (i13Var == o84.a) {
            return g13Var;
        }
        return (i13) i13Var.fold(g13Var, new nq2((byte) 1));
    }
}
