package defpackage;
public final class oga implements iy4 {
    public static final oga a;
    private static final tfa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        on8 on8Var = new on8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        on8Var.j("sessionsEnabled", false);
        on8Var.j("sessionSamplingRate", false);
        on8Var.j("sessionTimeoutSeconds", false);
        on8Var.j("cacheDurationSeconds", false);
        on8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = on8Var;
    }

    @Override
    public final s16[] a() {
        s16 a2 = f3e.a(kn0.a);
        s16 a3 = f3e.a(cs3.a);
        sv5 sv5Var = sv5.a;
        return new s16[]{a2, a3, f3e.a(sv5Var), f3e.a(sv5Var), f3e.a(pm6.a)};
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        qga qgaVar = (qga) obj;
        qgaVar.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        a2.h(tfaVar, 0, kn0.a, qgaVar.a);
        a2.h(tfaVar, 1, cs3.a, qgaVar.b);
        sv5 sv5Var = sv5.a;
        a2.h(tfaVar, 2, sv5Var, qgaVar.c);
        a2.h(tfaVar, 3, sv5Var, qgaVar.d);
        a2.h(tfaVar, 4, pm6.a, qgaVar.e);
        a2.l(tfaVar);
    }

    @Override
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int c = b.c(tfaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    l = (Long) b.j(tfaVar, 4, pm6.a, l);
                                    i |= 16;
                                } else {
                                    throw new j16(c);
                                }
                            } else {
                                num2 = (Integer) b.j(tfaVar, 3, sv5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) b.j(tfaVar, 2, sv5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) b.j(tfaVar, 1, cs3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) b.j(tfaVar, 0, kn0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(tfaVar);
        return new qga(i, bool, d, num, num2, l);
    }

    @Override
    public final tfa d() {
        return descriptor;
    }
}
