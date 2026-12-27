package defpackage;
public abstract class l1h {
    public static vw8 a(vw8 vw8Var, vw8 vw8Var2) {
        if (vw8Var != null) {
            at4 at4Var = vw8Var.a;
            if (vw8Var2 != null) {
                uw8 uw8Var = new uw8();
                for (int i = 0; i < at4Var.a.size(); i++) {
                    if (vw8Var2.a(at4Var.a(i))) {
                        uw8Var.a.b(at4Var.a(i));
                    }
                }
                return uw8Var.b();
            }
        }
        return vw8.b;
    }

    public static void b(zw8 zw8Var, aa7 aa7Var) {
        int i = aa7Var.b;
        long j = aa7Var.c;
        t06 t06Var = aa7Var.a;
        if (i == -1) {
            if (zw8Var.m0(20)) {
                zw8Var.N0(t06Var);
            } else if (!t06Var.isEmpty()) {
                zw8Var.D0((l67) t06Var.get(0));
            }
        } else if (zw8Var.m0(20)) {
            zw8Var.T(t06Var, aa7Var.b, j);
        } else if (!t06Var.isEmpty()) {
            zw8Var.r((l67) t06Var.get(0), j);
        }
    }
}
