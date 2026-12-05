package defpackage;
public abstract class a2f {
    public static mm8 a(mm8 mm8Var, mm8 mm8Var2) {
        if (mm8Var != null) {
            nn4 nn4Var = mm8Var.a;
            if (mm8Var2 != null) {
                lm8 lm8Var = new lm8();
                for (int i = 0; i < nn4Var.a.size(); i++) {
                    if (mm8Var2.a(nn4Var.a(i))) {
                        lm8Var.a.b(nn4Var.a(i));
                    }
                }
                return lm8Var.b();
            }
        }
        return mm8.b;
    }

    public static void b(qm8 qm8Var, g17 g17Var) {
        int i = g17Var.b;
        long j = g17Var.c;
        rs5 rs5Var = g17Var.a;
        if (i == -1) {
            if (qm8Var.m0(20)) {
                qm8Var.N0(rs5Var);
            } else if (!rs5Var.isEmpty()) {
                qm8Var.D0((nx6) rs5Var.get(0));
            }
        } else if (qm8Var.m0(20)) {
            qm8Var.T(rs5Var, g17Var.b, j);
        } else if (!rs5Var.isEmpty()) {
            qm8Var.r((nx6) rs5Var.get(0), j);
        }
    }
}
