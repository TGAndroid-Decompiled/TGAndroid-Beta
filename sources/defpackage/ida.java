package defpackage;
public final class ida implements nx4 {
    public static final ida a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        em8 em8Var = new em8("com.google.firebase.sessions.SessionDetails", obj, 4);
        em8Var.j("sessionId", false);
        em8Var.j("firstSessionId", false);
        em8Var.j("sessionIndex", false);
        em8Var.j("sessionStartTimestampUs", false);
        descriptor = em8Var;
    }

    @Override
    public final t06[] a() {
        wfb wfbVar = wfb.a;
        return new t06[]{wfbVar, wfbVar, av5.a, am6.a};
    }

    @Override
    public final void b(y40 y40Var, Object obj) {
        kda kdaVar = (kda) obj;
        kdaVar.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        String str = kdaVar.a;
        str.getClass();
        a2.c(hcaVar, 0);
        a2.k(str);
        String str2 = kdaVar.b;
        str2.getClass();
        a2.c(hcaVar, 1);
        a2.k(str2);
        int i = kdaVar.c;
        a2.c(hcaVar, 2);
        a2.d(i);
        a2.f(hcaVar, 3, kdaVar.d);
        a2.l(hcaVar);
    }

    @Override
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(hcaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = b.h(hcaVar, 3);
                                i |= 8;
                            } else {
                                throw new k06(c);
                            }
                        } else {
                            i2 = b.e(hcaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = b.n(hcaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = b.n(hcaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(hcaVar);
        return new kda(i, str, str2, i2, j);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
