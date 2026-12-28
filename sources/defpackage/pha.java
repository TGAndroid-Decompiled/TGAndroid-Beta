package defpackage;
public final class pha implements c05 {
    public static final pha a;
    private static final uga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        gp8Var.j("sessionsEnabled", false);
        gp8Var.j("sessionSamplingRate", false);
        gp8Var.j("sessionTimeoutSeconds", false);
        gp8Var.j("cacheDurationSeconds", false);
        gp8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = gp8Var;
    }

    @Override
    public final d46[] a() {
        d46 a2 = gtg.a(ho0.a);
        d46 a3 = gtg.a(kt3.a);
        jy5 jy5Var = jy5.a;
        return new d46[]{a2, a3, gtg.a(jy5Var), gtg.a(jy5Var), gtg.a(wo6.a)};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        rha rhaVar = (rha) obj;
        rhaVar.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        a2.h(ugaVar, 0, ho0.a, rhaVar.a);
        a2.h(ugaVar, 1, kt3.a, rhaVar.b);
        jy5 jy5Var = jy5.a;
        a2.h(ugaVar, 2, jy5Var, rhaVar.c);
        a2.h(ugaVar, 3, jy5Var, rhaVar.d);
        a2.h(ugaVar, 4, wo6.a, rhaVar.e);
        a2.l(ugaVar);
    }

    @Override
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = a2.c(ugaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    l = (Long) a2.j(ugaVar, 4, wo6.a, l);
                                    i |= 16;
                                } else {
                                    throw new u36(c);
                                }
                            } else {
                                num2 = (Integer) a2.j(ugaVar, 3, jy5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(ugaVar, 2, jy5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(ugaVar, 1, kt3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(ugaVar, 0, ho0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ugaVar);
        return new rha(i, bool, d, num, num2, l);
    }

    @Override
    public final uga d() {
        return descriptor;
    }
}
