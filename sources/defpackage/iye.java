package defpackage;
public abstract class iye {
    public static jj8 a(jj8 jj8Var, jj8 jj8Var2) {
        if (jj8Var != null) {
            ml4 ml4Var = jj8Var.a;
            if (jj8Var2 != null) {
                ij8 ij8Var = new ij8();
                for (int i = 0; i < ml4Var.a.size(); i++) {
                    if (jj8Var2.a(ml4Var.a(i))) {
                        ij8Var.a.b(ml4Var.a(i));
                    }
                }
                return ij8Var.b();
            }
        }
        return jj8.b;
    }

    public static void b(nj8 nj8Var, dz6 dz6Var) {
        int i = dz6Var.b;
        long j = dz6Var.c;
        sq5 sq5Var = dz6Var.a;
        if (i == -1) {
            if (nj8Var.m0(20)) {
                nj8Var.N0(sq5Var);
            } else if (!sq5Var.isEmpty()) {
                nj8Var.D0((lv6) sq5Var.get(0));
            }
        } else if (nj8Var.m0(20)) {
            nj8Var.T(sq5Var, dz6Var.b, j);
        } else if (!sq5Var.isEmpty()) {
            nj8Var.r((lv6) sq5Var.get(0), j);
        }
    }
}
