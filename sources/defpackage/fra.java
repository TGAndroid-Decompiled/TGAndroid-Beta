package defpackage;
public final class fra implements g45 {
    public static final fra a;
    private static final fqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vw8 vw8Var = new vw8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        vw8Var.j("sessionsEnabled", false);
        vw8Var.j("sessionSamplingRate", false);
        vw8Var.j("sessionTimeoutSeconds", false);
        vw8Var.j("cacheDurationSeconds", false);
        vw8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = vw8Var;
    }

    @Override
    public final fa6[] a() {
        fa6 a2 = zhe.a(gp0.a);
        fa6 a3 = zhe.a(qw3.a);
        c46 c46Var = c46.a;
        return new fa6[]{a2, a3, zhe.a(c46Var), zhe.a(c46Var), zhe.a(iv6.a)};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        hra hraVar = (hra) obj;
        hraVar.getClass();
        fqa fqaVar = descriptor;
        u50 a2 = u50Var.a(fqaVar);
        a2.h(fqaVar, 0, gp0.a, hraVar.a);
        a2.h(fqaVar, 1, qw3.a, hraVar.b);
        c46 c46Var = c46.a;
        a2.h(fqaVar, 2, c46Var, hraVar.c);
        a2.h(fqaVar, 3, c46Var, hraVar.d);
        a2.h(fqaVar, 4, iv6.a, hraVar.e);
        a2.l(fqaVar);
    }

    @Override
    public final Object c(l7g l7gVar) {
        fqa fqaVar = descriptor;
        l7g a2 = l7gVar.a(fqaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(fqaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(fqaVar, 4, iv6.a, l);
                                    i |= 16;
                                } else {
                                    throw new w96(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(fqaVar, 3, c46.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(fqaVar, 2, c46.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(fqaVar, 1, qw3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(fqaVar, 0, gp0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fqaVar);
        return new hra(i, bool, d, num, num2, l);
    }

    @Override
    public final fqa d() {
        return descriptor;
    }
}
