package defpackage;
public abstract class mle {
    public static final Object a(long j, fy2 fy2Var) {
        if (j > 0) {
            xb1 xb1Var = new xb1(1, hte.a(fy2Var));
            xb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xb1Var.e).b(j, xb1Var);
            }
            Object q = xb1Var.q();
            if (q == bz2.a) {
                return q;
            }
        }
        return icc.a;
    }

    public static final ff3 b(sy2 sy2Var) {
        ff3 ff3Var;
        qy2 qy2Var = sy2Var.get(yk2.b);
        if (qy2Var instanceof ff3) {
            ff3Var = (ff3) qy2Var;
        } else {
            ff3Var = null;
        }
        if (ff3Var == null) {
            return jc3.a;
        }
        return ff3Var;
    }
}
