package defpackage;
public final class vea implements sx4 {
    public static final vea a;
    private static final aea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        zl8Var.j("sessionsEnabled", false);
        zl8Var.j("sessionSamplingRate", false);
        zl8Var.j("sessionTimeoutSeconds", false);
        zl8Var.j("cacheDurationSeconds", false);
        zl8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = zl8Var;
    }

    @Override
    public final c16[] a() {
        c16 a2 = k1e.a(en0.a);
        c16 a3 = k1e.a(wr3.a);
        dv5 dv5Var = dv5.a;
        return new c16[]{a2, a3, k1e.a(dv5Var), k1e.a(dv5Var), k1e.a(yl6.a)};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        xea xeaVar = (xea) obj;
        xeaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        a2.h(aeaVar, 0, en0.a, xeaVar.a);
        a2.h(aeaVar, 1, wr3.a, xeaVar.b);
        dv5 dv5Var = dv5.a;
        a2.h(aeaVar, 2, dv5Var, xeaVar.c);
        a2.h(aeaVar, 3, dv5Var, xeaVar.d);
        a2.h(aeaVar, 4, yl6.a, xeaVar.e);
        a2.l(aeaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(aeaVar, 4, yl6.a, l);
                                    i |= 16;
                                } else {
                                    throw new t06(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(aeaVar, 3, dv5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(aeaVar, 2, dv5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(aeaVar, 1, wr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(aeaVar, 0, en0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(aeaVar);
        return new xea(i, bool, d, num, num2, l);
    }

    @Override
    public final aea d() {
        return descriptor;
    }
}
