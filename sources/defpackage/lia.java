package defpackage;
public final class lia implements yy4 {
    public static final lia a;
    private static final lha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        lp8Var.j("sessionsEnabled", false);
        lp8Var.j("sessionSamplingRate", false);
        lp8Var.j("sessionTimeoutSeconds", false);
        lp8Var.j("cacheDurationSeconds", false);
        lp8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = lp8Var;
    }

    @Override
    public final r36[] a() {
        r36 a2 = j5e.a(qn0.a);
        r36 a3 = j5e.a(ss3.a);
        qx5 qx5Var = qx5.a;
        return new r36[]{a2, a3, j5e.a(qx5Var), j5e.a(qx5Var), j5e.a(qo6.a)};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        nia niaVar = (nia) obj;
        niaVar.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        a2.h(lhaVar, 0, qn0.a, niaVar.a);
        a2.h(lhaVar, 1, ss3.a, niaVar.b);
        qx5 qx5Var = qx5.a;
        a2.h(lhaVar, 2, qx5Var, niaVar.c);
        a2.h(lhaVar, 3, qx5Var, niaVar.d);
        a2.h(lhaVar, 4, qo6.a, niaVar.e);
        a2.l(lhaVar);
    }

    @Override
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(lhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(lhaVar, 4, qo6.a, l);
                                    i |= 16;
                                } else {
                                    throw new i36(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(lhaVar, 3, qx5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(lhaVar, 2, qx5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(lhaVar, 1, ss3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(lhaVar, 0, qn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(lhaVar);
        return new nia(i, bool, d, num, num2, l);
    }

    @Override
    public final lha d() {
        return descriptor;
    }
}
