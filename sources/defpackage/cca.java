package defpackage;
public final class cca implements cw4 {
    public static final cca a;
    private static final hba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        gj8Var.j("sessionsEnabled", false);
        gj8Var.j("sessionSamplingRate", false);
        gj8Var.j("sessionTimeoutSeconds", false);
        gj8Var.j("cacheDurationSeconds", false);
        gj8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = gj8Var;
    }

    @Override
    public final dz5[] a() {
        dz5 a2 = wxd.a(hn0.a);
        dz5 a3 = wxd.a(cr3.a);
        et5 et5Var = et5.a;
        return new dz5[]{a2, a3, wxd.a(et5Var), wxd.a(et5Var), wxd.a(yj6.a)};
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        eca ecaVar = (eca) obj;
        ecaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        a2.h(hbaVar, 0, hn0.a, ecaVar.a);
        a2.h(hbaVar, 1, cr3.a, ecaVar.b);
        et5 et5Var = et5.a;
        a2.h(hbaVar, 2, et5Var, ecaVar.c);
        a2.h(hbaVar, 3, et5Var, ecaVar.d);
        a2.h(hbaVar, 4, yj6.a, ecaVar.e);
        a2.l(hbaVar);
    }

    @Override
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(hbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(hbaVar, 4, yj6.a, l);
                                    i |= 16;
                                } else {
                                    throw new uy5(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(hbaVar, 3, et5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(hbaVar, 2, et5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(hbaVar, 1, cr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(hbaVar, 0, hn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hbaVar);
        return new eca(i, bool, d, num, num2, l);
    }

    @Override
    public final hba d() {
        return descriptor;
    }
}
