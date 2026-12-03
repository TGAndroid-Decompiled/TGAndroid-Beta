package defpackage;
public final class dfa implements ux4 {
    public static final dfa a;
    private static final bea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        am8 am8Var = new am8("com.google.firebase.sessions.SessionDetails", obj, 4);
        am8Var.j("sessionId", false);
        am8Var.j("firstSessionId", false);
        am8Var.j("sessionIndex", false);
        am8Var.j("sessionStartTimestampUs", false);
        descriptor = am8Var;
    }

    @Override
    public final e16[] a() {
        xib xibVar = xib.a;
        return new e16[]{xibVar, xibVar, fv5.a, am6.a};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        ffa ffaVar = (ffa) obj;
        ffaVar.getClass();
        bea beaVar = descriptor;
        a40 a2 = a40Var.a(beaVar);
        String str = ffaVar.a;
        str.getClass();
        a2.c(beaVar, 0);
        a2.k(str);
        String str2 = ffaVar.b;
        str2.getClass();
        a2.c(beaVar, 1);
        a2.k(str2);
        int i = ffaVar.c;
        a2.c(beaVar, 2);
        a2.d(i);
        a2.f(beaVar, 3, ffaVar.d);
        a2.l(beaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        bea beaVar = descriptor;
        prf a2 = prfVar.a(beaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(beaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(beaVar, 3);
                                i |= 8;
                            } else {
                                throw new v06(b);
                            }
                        } else {
                            i2 = a2.f(beaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(beaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(beaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(beaVar);
        return new ffa(i, str, str2, i2, j);
    }

    @Override
    public final bea d() {
        return descriptor;
    }
}
