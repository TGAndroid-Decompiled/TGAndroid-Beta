package defpackage;
public abstract class mre {
    public static final Object a(long j, gz2 gz2Var) {
        if (j > 0) {
            gc1 gc1Var = new gc1(1, ize.a(gz2Var));
            gc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(gc1Var.e).b(j, gc1Var);
            }
            Object q = gc1Var.q();
            if (q == c03.a) {
                return q;
            }
        }
        return whc.a;
    }

    public static final fg3 b(tz2 tz2Var) {
        fg3 fg3Var;
        rz2 rz2Var = tz2Var.get(pl2.b);
        if (rz2Var instanceof fg3) {
            fg3Var = (fg3) rz2Var;
        } else {
            fg3Var = null;
        }
        if (fg3Var == null) {
            return ld3.a;
        }
        return fg3Var;
    }
}
