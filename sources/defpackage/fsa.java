package defpackage;
public final class fsa implements i45 {
    public static final fsa a;
    private static final fra descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        vx8Var.j("sessionsEnabled", false);
        vx8Var.j("sessionSamplingRate", false);
        vx8Var.j("sessionTimeoutSeconds", false);
        vx8Var.j("cacheDurationSeconds", false);
        vx8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = vx8Var;
    }

    @Override
    public final ia6[] a() {
        ia6 a2 = cje.a(hp0.a);
        ia6 a3 = cje.a(sw3.a);
        f46 f46Var = f46.a;
        return new ia6[]{a2, a3, cje.a(f46Var), cje.a(f46Var), cje.a(lv6.a)};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        hsa hsaVar = (hsa) obj;
        hsaVar.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        a2.h(fraVar, 0, hp0.a, hsaVar.a);
        a2.h(fraVar, 1, sw3.a, hsaVar.b);
        f46 f46Var = f46.a;
        a2.h(fraVar, 2, f46Var, hsaVar.c);
        a2.h(fraVar, 3, f46Var, hsaVar.d);
        a2.h(fraVar, 4, lv6.a, hsaVar.e);
        a2.l(fraVar);
    }

    @Override
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(fraVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(fraVar, 4, lv6.a, l);
                                    i |= 16;
                                } else {
                                    throw new z96(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(fraVar, 3, f46.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(fraVar, 2, f46.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(fraVar, 1, sw3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(fraVar, 0, hp0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fraVar);
        return new hsa(i, bool, d, num, num2, l);
    }

    @Override
    public final fra d() {
        return descriptor;
    }
}
