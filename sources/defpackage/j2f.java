package defpackage;
public abstract class j2f {
    public static void a(qe9 qe9Var, trb trbVar) {
        boolean o;
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        qe9Var.p(xrb.v0(xrb.Fi, trbVar), o);
    }

    public static int b(mk0 mk0Var) {
        int i = 0;
        if (mk0Var == null) {
            return 0;
        }
        int c = c(mk0Var);
        int max = Math.max(0, mk0Var.c);
        if (max > 0) {
            i = hl.M(dp1.h(max, 1, 24, 28));
        }
        return c + i;
    }

    public static int c(mk0 mk0Var) {
        int size;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return hl.M(((size - 1) << 4) + 12);
    }

    public static int d(mk0 mk0Var) {
        int size;
        if (mk0Var == null) {
            size = 0;
        } else {
            size = mk0Var.k.size();
        }
        if (size <= 0) {
            return 0;
        }
        return hl.M(((size - 1) << 4) + 8);
    }
}
