package defpackage;
public abstract class t6f {
    public static final Object a(long j, x13 x13Var) {
        if (j > 0) {
            zd1 zd1Var = new zd1(1, jef.a(x13Var));
            zd1Var.s();
            if (j < Long.MAX_VALUE) {
                b(zd1Var.e).b(j, zd1Var);
            }
            Object q = zd1Var.q();
            if (q == t23.a) {
                return q;
            }
        }
        return nuc.a;
    }

    public static final kk3 b(k23 k23Var) {
        kk3 kk3Var;
        i23 i23Var = k23Var.get(bs5.a);
        if (i23Var instanceof kk3) {
            kk3Var = (kk3) i23Var;
        } else {
            kk3Var = null;
        }
        if (kk3Var == null) {
            return vg3.a;
        }
        return kk3Var;
    }
}
