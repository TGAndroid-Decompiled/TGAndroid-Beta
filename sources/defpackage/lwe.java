package defpackage;
public abstract class lwe {
    public static bi8 a(bi8 bi8Var, bi8 bi8Var2) {
        if (bi8Var != null) {
            hl4 hl4Var = bi8Var.a;
            if (bi8Var2 != null) {
                ai8 ai8Var = new ai8();
                for (int i = 0; i < hl4Var.a.size(); i++) {
                    if (bi8Var2.a(hl4Var.a(i))) {
                        ai8Var.a.b(hl4Var.a(i));
                    }
                }
                return ai8Var.b();
            }
        }
        return bi8.b;
    }

    public static void b(fi8 fi8Var, cy6 cy6Var) {
        int i = cy6Var.b;
        long j = cy6Var.c;
        op5 op5Var = cy6Var.a;
        if (i == -1) {
            if (fi8Var.m0(20)) {
                fi8Var.N0(op5Var);
            } else if (!op5Var.isEmpty()) {
                fi8Var.D0((ju6) op5Var.get(0));
            }
        } else if (fi8Var.m0(20)) {
            fi8Var.T(op5Var, cy6Var.b, j);
        } else if (!op5Var.isEmpty()) {
            fi8Var.r((ju6) op5Var.get(0), j);
        }
    }
}
