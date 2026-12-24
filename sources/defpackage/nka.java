package defpackage;
public final class nka implements hz4 {
    public static final nka a;
    private static final nja descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        hr8Var.j("sessionsEnabled", false);
        hr8Var.j("sessionSamplingRate", false);
        hr8Var.j("sessionTimeoutSeconds", false);
        hr8Var.j("cacheDurationSeconds", false);
        hr8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = hr8Var;
    }

    @Override
    public final h46[] a() {
        h46 a2 = z8e.a(on0.a);
        h46 a3 = z8e.a(ys3.a);
        gy5 gy5Var = gy5.a;
        return new h46[]{a2, a3, z8e.a(gy5Var), z8e.a(gy5Var), z8e.a(jp6.a)};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        pka pkaVar = (pka) obj;
        pkaVar.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        a2.h(njaVar, 0, on0.a, pkaVar.a);
        a2.h(njaVar, 1, ys3.a, pkaVar.b);
        gy5 gy5Var = gy5.a;
        a2.h(njaVar, 2, gy5Var, pkaVar.c);
        a2.h(njaVar, 3, gy5Var, pkaVar.d);
        a2.h(njaVar, 4, jp6.a, pkaVar.e);
        a2.l(njaVar);
    }

    @Override
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(njaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    l = (Long) b.j(njaVar, 4, jp6.a, l);
                                    i |= 16;
                                } else {
                                    throw new y36(c);
                                }
                            } else {
                                num2 = (Integer) b.j(njaVar, 3, gy5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) b.j(njaVar, 2, gy5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) b.j(njaVar, 1, ys3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) b.j(njaVar, 0, on0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(njaVar);
        return new pka(i, bool, d, num, num2, l);
    }

    @Override
    public final nja d() {
        return descriptor;
    }
}
