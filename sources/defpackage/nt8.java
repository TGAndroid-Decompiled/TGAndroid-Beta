package defpackage;
public final class nt8 implements sx4 {
    public static final nt8 a;
    private static final aea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        zl8 zl8Var = new zl8("com.google.firebase.sessions.ProcessData", obj, 2);
        zl8Var.j("pid", false);
        zl8Var.j("uuid", false);
        descriptor = zl8Var;
    }

    @Override
    public final c16[] a() {
        return new c16[]{dv5.a, wib.a};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        pt8 pt8Var = (pt8) obj;
        pt8Var.getClass();
        aea aeaVar = descriptor;
        z30 a2 = z30Var.a(aeaVar);
        int i = pt8Var.a;
        a2.c(aeaVar, 0);
        a2.d(i);
        String str = pt8Var.b;
        str.getClass();
        a2.c(aeaVar, 1);
        a2.k(str);
        a2.l(aeaVar);
    }

    @Override
    public final Object c(prf prfVar) {
        aea aeaVar = descriptor;
        prf a2 = prfVar.a(aeaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(aeaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(aeaVar, 1);
                        i |= 2;
                    } else {
                        throw new t06(b);
                    }
                } else {
                    i2 = a2.f(aeaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(aeaVar);
        return new pt8(i, i2, str);
    }

    @Override
    public final aea d() {
        return descriptor;
    }
}
