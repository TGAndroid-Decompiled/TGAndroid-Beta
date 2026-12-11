package defpackage;
public abstract class q2f {
    public static qn8 a(qn8 qn8Var, qn8 qn8Var2) {
        if (qn8Var != null) {
            sn4 sn4Var = qn8Var.a;
            if (qn8Var2 != null) {
                pn8 pn8Var = new pn8();
                for (int i = 0; i < sn4Var.a.size(); i++) {
                    if (qn8Var2.a(sn4Var.a(i))) {
                        pn8Var.a.b(sn4Var.a(i));
                    }
                }
                return pn8Var.b();
            }
        }
        return qn8.b;
    }

    public static void b(un8 un8Var, e27 e27Var) {
        int i = e27Var.b;
        long j = e27Var.c;
        bu5 bu5Var = e27Var.a;
        if (i == -1) {
            if (un8Var.m0(20)) {
                un8Var.N0(bu5Var);
            } else if (!bu5Var.isEmpty()) {
                un8Var.D0((my6) bu5Var.get(0));
            }
        } else if (un8Var.m0(20)) {
            un8Var.T(bu5Var, e27Var.b, j);
        } else if (!bu5Var.isEmpty()) {
            un8Var.r((my6) bu5Var.get(0), j);
        }
    }
}
