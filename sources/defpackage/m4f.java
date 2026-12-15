package defpackage;
public abstract class m4f {
    public static qo8 a(qo8 qo8Var, qo8 qo8Var2) {
        if (qo8Var != null) {
            fo4 fo4Var = qo8Var.a;
            if (qo8Var2 != null) {
                po8 po8Var = new po8();
                for (int i = 0; i < fo4Var.a.size(); i++) {
                    if (qo8Var2.a(fo4Var.a(i))) {
                        po8Var.a.b(fo4Var.a(i));
                    }
                }
                return po8Var.b();
            }
        }
        return qo8.b;
    }

    public static void b(uo8 uo8Var, y27 y27Var) {
        int i = y27Var.b;
        long j = y27Var.c;
        wu5 wu5Var = y27Var.a;
        if (i == -1) {
            if (uo8Var.m0(20)) {
                uo8Var.N0(wu5Var);
            } else if (!wu5Var.isEmpty()) {
                uo8Var.D0((hz6) wu5Var.get(0));
            }
        } else if (uo8Var.m0(20)) {
            uo8Var.T(wu5Var, y27Var.b, j);
        } else if (!wu5Var.isEmpty()) {
            uo8Var.r((hz6) wu5Var.get(0), j);
        }
    }
}
