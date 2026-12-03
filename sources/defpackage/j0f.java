package defpackage;
public abstract class j0f {
    public static fl8 a(fl8 fl8Var, fl8 fl8Var2) {
        if (fl8Var != null) {
            dn4 dn4Var = fl8Var.a;
            if (fl8Var2 != null) {
                el8 el8Var = new el8();
                for (int i = 0; i < dn4Var.a.size(); i++) {
                    if (fl8Var2.a(dn4Var.a(i))) {
                        el8Var.a.b(dn4Var.a(i));
                    }
                }
                return el8Var.b();
            }
        }
        return fl8.b;
    }

    public static void b(jl8 jl8Var, v07 v07Var) {
        int i = v07Var.b;
        long j = v07Var.c;
        ks5 ks5Var = v07Var.a;
        if (i == -1) {
            if (jl8Var.m0(20)) {
                jl8Var.N0(ks5Var);
            } else if (!ks5Var.isEmpty()) {
                jl8Var.D0((dx6) ks5Var.get(0));
            }
        } else if (jl8Var.m0(20)) {
            jl8Var.T(ks5Var, v07Var.b, j);
        } else if (!ks5Var.isEmpty()) {
            jl8Var.r((dx6) ks5Var.get(0), j);
        }
    }
}
