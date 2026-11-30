package defpackage;
public final class dca implements hv4 {
    public static final dca a;
    private static final bba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.SessionDetails", obj, 4);
        wi8Var.j("sessionId", false);
        wi8Var.j("firstSessionId", false);
        wi8Var.j("sessionIndex", false);
        wi8Var.j("sessionStartTimestampUs", false);
        descriptor = wi8Var;
    }

    @Override
    public final iy5[] a() {
        rfb rfbVar = rfb.a;
        return new iy5[]{rfbVar, rfbVar, js5.a, dj6.a};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        fca fcaVar = (fca) obj;
        fcaVar.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        String str = fcaVar.a;
        str.getClass();
        a2.c(bbaVar, 0);
        a2.k(str);
        String str2 = fcaVar.b;
        str2.getClass();
        a2.c(bbaVar, 1);
        a2.k(str2);
        int i = fcaVar.c;
        a2.c(bbaVar, 2);
        a2.d(i);
        a2.f(bbaVar, 3, fcaVar.d);
        a2.l(bbaVar);
    }

    @Override
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(bbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(bbaVar, 3);
                                i |= 8;
                            } else {
                                throw new zx5(b);
                            }
                        } else {
                            i2 = a2.e(bbaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(bbaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(bbaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(bbaVar);
        return new fca(i, str, str2, i2, j);
    }

    @Override
    public final bba d() {
        return descriptor;
    }
}
