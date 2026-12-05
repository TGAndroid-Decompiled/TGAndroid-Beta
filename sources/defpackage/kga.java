package defpackage;
public final class kga implements cy4 {
    public static final kga a;
    private static final ifa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.SessionDetails", obj, 4);
        hn8Var.j("sessionId", false);
        hn8Var.j("firstSessionId", false);
        hn8Var.j("sessionIndex", false);
        hn8Var.j("sessionStartTimestampUs", false);
        descriptor = hn8Var;
    }

    @Override
    public final n16[] a() {
        kkb kkbVar = kkb.a;
        return new n16[]{kkbVar, kkbVar, nv5.a, km6.a};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        mga mgaVar = (mga) obj;
        mgaVar.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        String str = mgaVar.a;
        str.getClass();
        a2.c(ifaVar, 0);
        a2.k(str);
        String str2 = mgaVar.b;
        str2.getClass();
        a2.c(ifaVar, 1);
        a2.k(str2);
        int i = mgaVar.c;
        a2.c(ifaVar, 2);
        a2.d(i);
        a2.f(ifaVar, 3, mgaVar.d);
        a2.l(ifaVar);
    }

    @Override
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ifaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(ifaVar, 3);
                                i |= 8;
                            } else {
                                throw new e16(b);
                            }
                        } else {
                            i2 = a2.f(ifaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(ifaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(ifaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ifaVar);
        return new mga(i, str, str2, i2, j);
    }

    @Override
    public final ifa d() {
        return descriptor;
    }
}
