package defpackage;
public abstract class p5f {
    public static final Object a(long j, v13 v13Var) {
        if (j > 0) {
            xd1 xd1Var = new xd1(1, fdf.a(v13Var));
            xd1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xd1Var.e).b(j, xd1Var);
            }
            Object q = xd1Var.q();
            if (q == r23.a) {
                return q;
            }
        }
        return etc.a;
    }

    public static final ik3 b(i23 i23Var) {
        ik3 ik3Var;
        g23 g23Var = i23Var.get(xr5.a);
        if (g23Var instanceof ik3) {
            ik3Var = (ik3) g23Var;
        } else {
            ik3Var = null;
        }
        if (ik3Var == null) {
            return tg3.a;
        }
        return ik3Var;
    }
}
