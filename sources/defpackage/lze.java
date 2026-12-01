package defpackage;
public abstract class lze {
    public static nk8 a(nk8 nk8Var, nk8 nk8Var2) {
        if (nk8Var != null) {
            km4 km4Var = nk8Var.a;
            if (nk8Var2 != null) {
                mk8 mk8Var = new mk8();
                for (int i = 0; i < km4Var.a.size(); i++) {
                    if (nk8Var2.a(km4Var.a(i))) {
                        mk8Var.a.b(km4Var.a(i));
                    }
                }
                return mk8Var.b();
            }
        }
        return nk8.b;
    }

    public static void b(rk8 rk8Var, c07 c07Var) {
        int i = c07Var.b;
        long j = c07Var.c;
        pr5 pr5Var = c07Var.a;
        if (i == -1) {
            if (rk8Var.m0(20)) {
                rk8Var.N0(pr5Var);
            } else if (!pr5Var.isEmpty()) {
                rk8Var.D0((jw6) pr5Var.get(0));
            }
        } else if (rk8Var.m0(20)) {
            rk8Var.T(pr5Var, c07Var.b, j);
        } else if (!pr5Var.isEmpty()) {
            rk8Var.r((jw6) pr5Var.get(0), j);
        }
    }
}
