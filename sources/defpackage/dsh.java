package defpackage;
public abstract class dsh {
    public static lo8 a(lo8 lo8Var, lo8 lo8Var2) {
        if (lo8Var != null) {
            cp4 cp4Var = lo8Var.a;
            if (lo8Var2 != null) {
                ko8 ko8Var = new ko8();
                for (int i = 0; i < cp4Var.a.size(); i++) {
                    if (lo8Var2.a(cp4Var.a(i))) {
                        ko8Var.a.c(cp4Var.a(i));
                    }
                }
                return ko8Var.b();
            }
        }
        return lo8.b;
    }

    public static void b(po8 po8Var, d37 d37Var) {
        int i = d37Var.b;
        long j = d37Var.c;
        dv5 dv5Var = d37Var.a;
        if (i == -1) {
            if (po8Var.m0(20)) {
                po8Var.N0(dv5Var);
            } else if (!dv5Var.isEmpty()) {
                po8Var.D0((nz6) dv5Var.get(0));
            }
        } else if (po8Var.m0(20)) {
            po8Var.T(dv5Var, d37Var.b, j);
        } else if (!dv5Var.isEmpty()) {
            po8Var.r((nz6) dv5Var.get(0), j);
        }
    }
}
