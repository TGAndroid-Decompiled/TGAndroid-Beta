package defpackage;
public final class cfa implements sx4 {
    public static final cfa a;
    private static final aea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.SessionDetails", obj, 4);
        zl8Var.j("sessionId", false);
        zl8Var.j("firstSessionId", false);
        zl8Var.j("sessionIndex", false);
        zl8Var.j("sessionStartTimestampUs", false);
        descriptor = zl8Var;
    }

    @Override
    public final c16[] a() {
        wib wibVar = wib.a;
        return new c16[]{wibVar, wibVar, dv5.a, yl6.a};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        efa efaVar = (efa) obj;
        efaVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        String str = efaVar.a;
        str.getClass();
        a2.c(aeaVar, 0);
        a2.k(str);
        String str2 = efaVar.b;
        str2.getClass();
        a2.c(aeaVar, 1);
        a2.k(str2);
        int i = efaVar.c;
        a2.c(aeaVar, 2);
        a2.d(i);
        a2.f(aeaVar, 3, efaVar.d);
        a2.l(aeaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(aeaVar, 3);
                                i |= 8;
                            } else {
                                throw new t06(b);
                            }
                        } else {
                            i2 = a2.f(aeaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(aeaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(aeaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(aeaVar);
        return new efa(i, str, str2, i2, j);
    }

    @Override
    public final aea d() {
        return descriptor;
    }
}
