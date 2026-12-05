package defpackage;
public abstract class oqe {
    public static final Object a(long j, wy2 wy2Var) {
        if (j > 0) {
            wb1 wb1Var = new wb1(1, hye.a(wy2Var));
            wb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(wb1Var.e).b(j, wb1Var);
            }
            Object q = wb1Var.q();
            if (q == sz2.a) {
                return q;
            }
        }
        return vgc.a;
    }

    public static final vf3 b(jz2 jz2Var) {
        vf3 vf3Var;
        hz2 hz2Var = jz2Var.get(gl2.b);
        if (hz2Var instanceof vf3) {
            vf3Var = (vf3) hz2Var;
        } else {
            vf3Var = null;
        }
        if (vf3Var == null) {
            return ad3.a;
        }
        return vf3Var;
    }
}
