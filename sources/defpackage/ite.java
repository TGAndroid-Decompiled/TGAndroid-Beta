package defpackage;
public abstract class ite {
    public static final Object a(long j, qz2 qz2Var) {
        if (j > 0) {
            jc1 jc1Var = new jc1(1, d1f.a(qz2Var));
            jc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(jc1Var.e).b(j, jc1Var);
            }
            Object q = jc1Var.q();
            if (q == m03.a) {
                return q;
            }
        }
        return mjc.a;
    }

    public static final rg3 b(d03 d03Var) {
        rg3 rg3Var;
        b03 b03Var = d03Var.get(bm2.b);
        if (b03Var instanceof rg3) {
            rg3Var = (rg3) b03Var;
        } else {
            rg3Var = null;
        }
        if (rg3Var == null) {
            return xd3.a;
        }
        return rg3Var;
    }
}
