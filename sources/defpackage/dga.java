package defpackage;
public final class dga implements cy4 {
    public static final dga a;
    private static final ifa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        hn8Var.j("sessionsEnabled", false);
        hn8Var.j("sessionSamplingRate", false);
        hn8Var.j("sessionTimeoutSeconds", false);
        hn8Var.j("cacheDurationSeconds", false);
        hn8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = hn8Var;
    }

    @Override
    public final n16[] a() {
        n16 a2 = a3e.a(fn0.a);
        n16 a3 = a3e.a(yr3.a);
        nv5 nv5Var = nv5.a;
        return new n16[]{a2, a3, a3e.a(nv5Var), a3e.a(nv5Var), a3e.a(km6.a)};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        fga fgaVar = (fga) obj;
        fgaVar.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        a2.h(ifaVar, 0, fn0.a, fgaVar.a);
        a2.h(ifaVar, 1, yr3.a, fgaVar.b);
        nv5 nv5Var = nv5.a;
        a2.h(ifaVar, 2, nv5Var, fgaVar.c);
        a2.h(ifaVar, 3, nv5Var, fgaVar.d);
        a2.h(ifaVar, 4, km6.a, fgaVar.e);
        a2.l(ifaVar);
    }

    @Override
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(ifaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(ifaVar, 4, km6.a, l);
                                    i |= 16;
                                } else {
                                    throw new e16(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(ifaVar, 3, nv5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(ifaVar, 2, nv5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(ifaVar, 1, yr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(ifaVar, 0, fn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ifaVar);
        return new fga(i, bool, d, num, num2, l);
    }

    @Override
    public final ifa d() {
        return descriptor;
    }
}
