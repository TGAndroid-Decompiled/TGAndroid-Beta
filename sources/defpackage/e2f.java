package defpackage;
public abstract class e2f {
    public static tm8 a(tm8 tm8Var, tm8 tm8Var2) {
        if (tm8Var != null) {
            on4 on4Var = tm8Var.a;
            if (tm8Var2 != null) {
                sm8 sm8Var = new sm8();
                for (int i = 0; i < on4Var.a.size(); i++) {
                    if (tm8Var2.a(on4Var.a(i))) {
                        sm8Var.a.b(on4Var.a(i));
                    }
                }
                return sm8Var.b();
            }
        }
        return tm8.b;
    }

    public static void b(xm8 xm8Var, m17 m17Var) {
        int i = m17Var.b;
        long j = m17Var.c;
        ys5 ys5Var = m17Var.a;
        if (i == -1) {
            if (xm8Var.m0(20)) {
                xm8Var.N0(ys5Var);
            } else if (!ys5Var.isEmpty()) {
                xm8Var.D0((tx6) ys5Var.get(0));
            }
        } else if (xm8Var.m0(20)) {
            xm8Var.T(ys5Var, m17Var.b, j);
        } else if (!ys5Var.isEmpty()) {
            xm8Var.r((tx6) ys5Var.get(0), j);
        }
    }
}
