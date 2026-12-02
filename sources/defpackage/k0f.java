package defpackage;
public abstract class k0f {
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
        js5 js5Var = v07Var.a;
        if (i == -1) {
            if (jl8Var.m0(20)) {
                jl8Var.N0(js5Var);
            } else if (!js5Var.isEmpty()) {
                jl8Var.D0((cx6) js5Var.get(0));
            }
        } else if (jl8Var.m0(20)) {
            jl8Var.T(js5Var, v07Var.b, j);
        } else if (!js5Var.isEmpty()) {
            jl8Var.r((cx6) js5Var.get(0), j);
        }
    }
}
