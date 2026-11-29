package defpackage;
public abstract class axe {
    public static ki8 a(ki8 ki8Var, ki8 ki8Var2) {
        if (ki8Var != null) {
            pl4 pl4Var = ki8Var.a;
            if (ki8Var2 != null) {
                ji8 ji8Var = new ji8();
                for (int i = 0; i < pl4Var.a.size(); i++) {
                    if (ki8Var2.a(pl4Var.a(i))) {
                        ji8Var.a.b(pl4Var.a(i));
                    }
                }
                return ji8Var.b();
            }
        }
        return ki8.b;
    }

    public static void b(oi8 oi8Var, vy6 vy6Var) {
        int i = vy6Var.b;
        long j = vy6Var.c;
        kq5 kq5Var = vy6Var.a;
        if (i == -1) {
            if (oi8Var.m0(20)) {
                oi8Var.N0(kq5Var);
            } else if (!kq5Var.isEmpty()) {
                oi8Var.D0((dv6) kq5Var.get(0));
            }
        } else if (oi8Var.m0(20)) {
            oi8Var.T(kq5Var, vy6Var.b, j);
        } else if (!kq5Var.isEmpty()) {
            oi8Var.r((dv6) kq5Var.get(0), j);
        }
    }
}
