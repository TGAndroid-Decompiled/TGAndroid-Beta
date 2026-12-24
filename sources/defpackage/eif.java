package defpackage;
public abstract class eif {
    public static ax8 a(ax8 ax8Var, ax8 ax8Var2) {
        if (ax8Var != null) {
            ht4 ht4Var = ax8Var.a;
            if (ax8Var2 != null) {
                zw8 zw8Var = new zw8();
                for (int i = 0; i < ht4Var.a.size(); i++) {
                    if (ax8Var2.a(ht4Var.a(i))) {
                        zw8Var.a.b(ht4Var.a(i));
                    }
                }
                return zw8Var.b();
            }
        }
        return ax8.b;
    }

    public static void b(ex8 ex8Var, ia7 ia7Var) {
        int i = ia7Var.b;
        long j = ia7Var.c;
        b16 b16Var = ia7Var.a;
        if (i == -1) {
            if (ex8Var.m0(20)) {
                ex8Var.N0(b16Var);
            } else if (!b16Var.isEmpty()) {
                ex8Var.D0((s67) b16Var.get(0));
            }
        } else if (ex8Var.m0(20)) {
            ex8Var.T(b16Var, ia7Var.b, j);
        } else if (!b16Var.isEmpty()) {
            ex8Var.r((s67) b16Var.get(0), j);
        }
    }
}
