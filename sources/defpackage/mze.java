package defpackage;
public abstract class mze {
    public static pk8 a(pk8 pk8Var, pk8 pk8Var2) {
        if (pk8Var != null) {
            jm4 jm4Var = pk8Var.a;
            if (pk8Var2 != null) {
                ok8 ok8Var = new ok8();
                for (int i = 0; i < jm4Var.a.size(); i++) {
                    if (pk8Var2.a(jm4Var.a(i))) {
                        ok8Var.a.b(jm4Var.a(i));
                    }
                }
                return ok8Var.b();
            }
        }
        return pk8.b;
    }

    public static void b(tk8 tk8Var, b07 b07Var) {
        int i = b07Var.b;
        long j = b07Var.c;
        or5 or5Var = b07Var.a;
        if (i == -1) {
            if (tk8Var.m0(20)) {
                tk8Var.N0(or5Var);
            } else if (!or5Var.isEmpty()) {
                tk8Var.D0((iw6) or5Var.get(0));
            }
        } else if (tk8Var.m0(20)) {
            tk8Var.T(or5Var, b07Var.b, j);
        } else if (!or5Var.isEmpty()) {
            tk8Var.r((iw6) or5Var.get(0), j);
        }
    }
}
