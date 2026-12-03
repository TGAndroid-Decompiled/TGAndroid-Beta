package defpackage;
public abstract class j0f {
    public static el8 a(el8 el8Var, el8 el8Var2) {
        if (el8Var != null) {
            cn4 cn4Var = el8Var.a;
            if (el8Var2 != null) {
                dl8 dl8Var = new dl8();
                for (int i = 0; i < cn4Var.a.size(); i++) {
                    if (el8Var2.a(cn4Var.a(i))) {
                        dl8Var.a.b(cn4Var.a(i));
                    }
                }
                return dl8Var.b();
            }
        }
        return el8.b;
    }

    public static void b(il8 il8Var, u07 u07Var) {
        int i = u07Var.b;
        long j = u07Var.c;
        is5 is5Var = u07Var.a;
        if (i == -1) {
            if (il8Var.m0(20)) {
                il8Var.N0(is5Var);
            } else if (!is5Var.isEmpty()) {
                il8Var.D0((bx6) is5Var.get(0));
            }
        } else if (il8Var.m0(20)) {
            il8Var.T(is5Var, u07Var.b, j);
        } else if (!is5Var.isEmpty()) {
            il8Var.r((bx6) is5Var.get(0), j);
        }
    }
}
