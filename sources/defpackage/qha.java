package defpackage;
public final class qha implements my4 {
    public static final qha a;
    private static final oga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.SessionDetails", obj, 4);
        vo8Var.j("sessionId", false);
        vo8Var.j("firstSessionId", false);
        vo8Var.j("sessionIndex", false);
        vo8Var.j("sessionStartTimestampUs", false);
        descriptor = vo8Var;
    }

    @Override
    public final x26[] a() {
        olb olbVar = olb.a;
        return new x26[]{olbVar, olbVar, ww5.a, vn6.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        sha shaVar = (sha) obj;
        shaVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        String str = shaVar.a;
        str.getClass();
        a2.c(ogaVar, 0);
        a2.k(str);
        String str2 = shaVar.b;
        str2.getClass();
        a2.c(ogaVar, 1);
        a2.k(str2);
        int i = shaVar.c;
        a2.c(ogaVar, 2);
        a2.d(i);
        a2.f(ogaVar, 3, shaVar.d);
        a2.l(ogaVar);
    }

    @Override
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ogaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = b.g(ogaVar, 3);
                                i |= 8;
                            } else {
                                throw new o26(c);
                            }
                        } else {
                            i2 = b.e(ogaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = b.n(ogaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = b.n(ogaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ogaVar);
        return new sha(i, str, str2, i2, j);
    }

    @Override
    public final oga d() {
        return descriptor;
    }
}
