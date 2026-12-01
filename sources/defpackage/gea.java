package defpackage;
public final class gea implements zw4 {
    public static final gea a;
    private static final lda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        jl8Var.j("sessionsEnabled", false);
        jl8Var.j("sessionSamplingRate", false);
        jl8Var.j("sessionTimeoutSeconds", false);
        jl8Var.j("cacheDurationSeconds", false);
        jl8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = jl8Var;
    }

    @Override
    public final j06[] a() {
        j06 a2 = k0e.a(sm0.a);
        j06 a3 = k0e.a(dr3.a);
        ku5 ku5Var = ku5.a;
        return new j06[]{a2, a3, k0e.a(ku5Var), k0e.a(ku5Var), k0e.a(fl6.a)};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        iea ieaVar = (iea) obj;
        ieaVar.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        a2.h(ldaVar, 0, sm0.a, ieaVar.a);
        a2.h(ldaVar, 1, dr3.a, ieaVar.b);
        ku5 ku5Var = ku5.a;
        a2.h(ldaVar, 2, ku5Var, ieaVar.c);
        a2.h(ldaVar, 3, ku5Var, ieaVar.d);
        a2.h(ldaVar, 4, fl6.a, ieaVar.e);
        a2.l(ldaVar);
    }

    @Override
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(ldaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(ldaVar, 4, fl6.a, l);
                                    i |= 16;
                                } else {
                                    throw new a06(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(ldaVar, 3, ku5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(ldaVar, 2, ku5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(ldaVar, 1, dr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(ldaVar, 0, sm0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ldaVar);
        return new iea(i, bool, d, num, num2, l);
    }

    @Override
    public final lda d() {
        return descriptor;
    }
}
