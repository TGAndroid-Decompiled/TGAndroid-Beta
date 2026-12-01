package defpackage;
public final class dea implements yw4 {
    public static final dea a;
    private static final ida descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gl8 gl8Var = new gl8("com.google.firebase.sessions.settings.SessionConfigs", obj, 5);
        gl8Var.j("sessionsEnabled", false);
        gl8Var.j("sessionSamplingRate", false);
        gl8Var.j("sessionTimeoutSeconds", false);
        gl8Var.j("cacheDurationSeconds", false);
        gl8Var.j("cacheUpdatedTimeSeconds", false);
        descriptor = gl8Var;
    }

    @Override
    public final i06[] a() {
        i06 a2 = h0e.a(sm0.a);
        i06 a3 = h0e.a(cr3.a);
        ju5 ju5Var = ju5.a;
        return new i06[]{a2, a3, h0e.a(ju5Var), h0e.a(ju5Var), h0e.a(el6.a)};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        fea feaVar = (fea) obj;
        feaVar.getClass();
        ida idaVar = descriptor;
        m30 a2 = m30Var.a(idaVar);
        a2.h(idaVar, 0, sm0.a, feaVar.a);
        a2.h(idaVar, 1, cr3.a, feaVar.b);
        ju5 ju5Var = ju5.a;
        a2.h(idaVar, 2, ju5Var, feaVar.c);
        a2.h(idaVar, 3, ju5Var, feaVar.d);
        a2.h(idaVar, 4, el6.a, feaVar.e);
        a2.l(idaVar);
    }

    @Override
    public final Object c(mqf mqfVar) {
        ida idaVar = descriptor;
        mqf a2 = mqfVar.a(idaVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean z = true;
        while (z) {
            int b = a2.b(idaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b == 4) {
                                    l = (Long) a2.j(idaVar, 4, el6.a, l);
                                    i |= 16;
                                } else {
                                    throw new zz5(b);
                                }
                            } else {
                                num2 = (Integer) a2.j(idaVar, 3, ju5.a, num2);
                                i |= 8;
                            }
                        } else {
                            num = (Integer) a2.j(idaVar, 2, ju5.a, num);
                            i |= 4;
                        }
                    } else {
                        d = (Double) a2.j(idaVar, 1, cr3.a, d);
                        i |= 2;
                    }
                } else {
                    bool = (Boolean) a2.j(idaVar, 0, sm0.a, bool);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(idaVar);
        return new fea(i, bool, d, num, num2, l);
    }

    @Override
    public final ida d() {
        return descriptor;
    }
}
