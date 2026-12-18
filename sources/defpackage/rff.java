package defpackage;
public abstract class rff {
    public static nv8 a(nv8 nv8Var, nv8 nv8Var2) {
        if (nv8Var != null) {
            bs4 bs4Var = nv8Var.a;
            if (nv8Var2 != null) {
                mv8 mv8Var = new mv8();
                for (int i = 0; i < bs4Var.a.size(); i++) {
                    if (nv8Var2.a(bs4Var.a(i))) {
                        mv8Var.a.b(bs4Var.a(i));
                    }
                }
                return mv8Var.b();
            }
        }
        return nv8.b;
    }

    public static void b(rv8 rv8Var, w87 w87Var) {
        int i = w87Var.b;
        long j = w87Var.c;
        uz5 uz5Var = w87Var.a;
        if (i == -1) {
            if (rv8Var.m0(20)) {
                rv8Var.N0(uz5Var);
            } else if (!uz5Var.isEmpty()) {
                rv8Var.D0((g57) uz5Var.get(0));
            }
        } else if (rv8Var.m0(20)) {
            rv8Var.T(uz5Var, w87Var.b, j);
        } else if (!uz5Var.isEmpty()) {
            rv8Var.r((g57) uz5Var.get(0), j);
        }
    }
}
