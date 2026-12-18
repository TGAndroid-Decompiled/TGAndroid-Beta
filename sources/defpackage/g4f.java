package defpackage;
public abstract class g4f {
    public static final Object a(long j, v03 v03Var) {
        if (j > 0) {
            ad1 ad1Var = new ad1(1, wbf.a(v03Var));
            ad1Var.s();
            if (j < Long.MAX_VALUE) {
                b(ad1Var.e).b(j, ad1Var);
            }
            Object q = ad1Var.q();
            if (q == r13.a) {
                return q;
            }
        }
        return fsc.a;
    }

    public static final fj3 b(i13 i13Var) {
        fj3 fj3Var;
        g13 g13Var = i13Var.get(uq5.a);
        if (g13Var instanceof fj3) {
            fj3Var = (fj3) g13Var;
        } else {
            fj3Var = null;
        }
        if (fj3Var == null) {
            return rf3.a;
        }
        return fj3Var;
    }
}
