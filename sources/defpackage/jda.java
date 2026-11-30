package defpackage;
public final class jda implements cw4 {
    public static final jda a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.SessionDetails", obj, 4);
        ek8Var.j("sessionId", false);
        ek8Var.j("firstSessionId", false);
        ek8Var.j("sessionIndex", false);
        ek8Var.j("sessionStartTimestampUs", false);
        descriptor = ek8Var;
    }

    @Override
    public final lz5[] a() {
        ygb ygbVar = ygb.a;
        return new lz5[]{ygbVar, ygbVar, mt5.a, hk6.a};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        lda ldaVar = (lda) obj;
        ldaVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        String str = ldaVar.a;
        str.getClass();
        a2.c(hcaVar, 0);
        a2.k(str);
        String str2 = ldaVar.b;
        str2.getClass();
        a2.c(hcaVar, 1);
        a2.k(str2);
        int i = ldaVar.c;
        a2.c(hcaVar, 2);
        a2.d(i);
        a2.f(hcaVar, 3, ldaVar.d);
        a2.l(hcaVar);
    }

    @Override
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hcaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(hcaVar, 3);
                                i |= 8;
                            } else {
                                throw new cz5(b);
                            }
                        } else {
                            i2 = a2.f(hcaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(hcaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(hcaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hcaVar);
        return new lda(i, str, str2, i2, j);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
