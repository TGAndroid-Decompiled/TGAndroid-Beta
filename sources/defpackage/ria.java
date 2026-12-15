package defpackage;
public final class ria implements dz4 {
    public static final ria a;
    private static final rha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        rp8Var.j("sessionsEnabled", false);
        rp8Var.j("sessionSamplingRate", false);
        rp8Var.j("sessionTimeoutSeconds", false);
        rp8Var.j("cacheDurationSeconds", false);
        rp8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = rp8Var;
    }

    @Override
    public final w36[] a() {
        w36 a2 = x5e.a(qn0.a);
        w36 a3 = x5e.a(vs3.a);
        vx5 vx5Var = vx5.a;
        return new w36[]{a2, a3, x5e.a(vx5Var), x5e.a(vx5Var), x5e.a(vo6.a)};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        tia tiaVar = (tia) obj;
        tiaVar.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        a2.h(rhaVar, 0, qn0.a, tiaVar.a);
        a2.h(rhaVar, 1, vs3.a, tiaVar.b);
        vx5 vx5Var = vx5.a;
        a2.h(rhaVar, 2, vx5Var, tiaVar.c);
        a2.h(rhaVar, 3, vx5Var, tiaVar.d);
        a2.h(rhaVar, 4, vo6.a, tiaVar.e);
        a2.l(rhaVar);
    }

    @Override
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(rhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(rhaVar, 4, vo6.a, l);
                                    i |= 16;
                                } else {
                                    throw new n36(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(rhaVar, 3, vx5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(rhaVar, 2, vx5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(rhaVar, 1, vs3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(rhaVar, 0, qn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(rhaVar);
        return new tia(i, bool, d, num, num2, l);
    }

    @Override
    public final rha d() {
        return descriptor;
    }
}
