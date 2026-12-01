package defpackage;
public abstract class ize {
    public static lk8 a(lk8 lk8Var, lk8 lk8Var2) {
        if (lk8Var != null) {
            jm4 jm4Var = lk8Var.a;
            if (lk8Var2 != null) {
                kk8 kk8Var = new kk8();
                for (int i = 0; i < jm4Var.a.size(); i++) {
                    if (lk8Var2.a(jm4Var.a(i))) {
                        kk8Var.a.b(jm4Var.a(i));
                    }
                }
                return kk8Var.b();
            }
        }
        return lk8.b;
    }

    public static void b(pk8 pk8Var, b07 b07Var) {
        int i = b07Var.b;
        long j = b07Var.c;
        or5 or5Var = b07Var.a;
        if (i == -1) {
            if (pk8Var.m0(20)) {
                pk8Var.N0(or5Var);
            } else if (!or5Var.isEmpty()) {
                pk8Var.D0((iw6) or5Var.get(0));
            }
        } else if (pk8Var.m0(20)) {
            pk8Var.T(or5Var, b07Var.b, j);
        } else if (!or5Var.isEmpty()) {
            pk8Var.r((iw6) or5Var.get(0), j);
        }
    }
}
