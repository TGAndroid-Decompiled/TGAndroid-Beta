package defpackage;
public final class ixb implements sx4 {
    public static final ixb a;
    private static final aea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.Time", obj, 3);
        zl8Var.j("ms", false);
        zl8Var.j("us", true);
        zl8Var.j("seconds", true);
        descriptor = zl8Var;
    }

    @Override
    public final c16[] a() {
        yl6 yl6Var = yl6.a;
        return new c16[]{yl6Var, yl6Var, yl6Var};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        kxb kxbVar = (kxb) obj;
        kxbVar.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        long j = kxbVar.a;
        long j2 = kxbVar.c;
        long j3 = kxbVar.b;
        a2.f(aeaVar, 0, j);
        if (a2.p(aeaVar) || j3 != j * 1000) {
            a2.f(aeaVar, 1, j3);
        }
        if (a2.p(aeaVar) || j2 != j / 1000) {
            a2.f(aeaVar, 2, j2);
        }
        a2.l(aeaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(aeaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(aeaVar, 2);
                            i |= 4;
                        } else {
                            throw new t06(b);
                        }
                    } else {
                        j2 = a2.h(aeaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(aeaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(aeaVar);
        return new kxb(i, j, j2, j3);
    }

    @Override
    public final aea d() {
        return descriptor;
    }
}
