package defpackage;
public final class jha implements my4 {
    public static final jha a;
    private static final oga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        vo8Var.j("sessionsEnabled", false);
        vo8Var.j("sessionSamplingRate", false);
        vo8Var.j("sessionTimeoutSeconds", false);
        vo8Var.j("cacheDurationSeconds", false);
        vo8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = vo8Var;
    }

    @Override
    public final x26[] a() {
        x26 a2 = y3e.a(pn0.a);
        x26 a3 = y3e.a(gs3.a);
        ww5 ww5Var = ww5.a;
        return new x26[]{a2, a3, y3e.a(ww5Var), y3e.a(ww5Var), y3e.a(vn6.a)};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        lha lhaVar = (lha) obj;
        lhaVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        a2.h(ogaVar, 0, pn0.a, lhaVar.a);
        a2.h(ogaVar, 1, gs3.a, lhaVar.b);
        ww5 ww5Var = ww5.a;
        a2.h(ogaVar, 2, ww5Var, lhaVar.c);
        a2.h(ogaVar, 3, ww5Var, lhaVar.d);
        a2.h(ogaVar, 4, vn6.a, lhaVar.e);
        a2.l(ogaVar);
    }

    @Override
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(ogaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    l = (Long) b.j(ogaVar, 4, vn6.a, l);
                                    i |= 16;
                                } else {
                                    throw new o26(c);
                                }
                            } else {
                                num2 = (Integer) b.j(ogaVar, 3, ww5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) b.j(ogaVar, 2, ww5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) b.j(ogaVar, 1, gs3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) b.j(ogaVar, 0, pn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ogaVar);
        return new lha(i, bool, d, num, num2, l);
    }

    @Override
    public final oga d() {
        return descriptor;
    }
}
