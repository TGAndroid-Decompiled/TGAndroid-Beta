package defpackage;
public final class bx8 implements az4 {
    public static final bx8 a;
    private static final oha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        op8 op8Var = new op8("com.google.firebase.sessions.ProcessData", obj, 2);
        op8Var.j("pid", false);
        op8Var.j("uuid", false);
        descriptor = op8Var;
    }

    @Override
    public final t36[] a() {
        return new t36[]{sx5.a, cnb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        dx8 dx8Var = (dx8) obj;
        dx8Var.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        int i = dx8Var.a;
        a2.c(ohaVar, 0);
        a2.d(i);
        String str = dx8Var.b;
        str.getClass();
        a2.c(ohaVar, 1);
        a2.k(str);
        a2.l(ohaVar);
    }

    @Override
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(ohaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(ohaVar, 1);
                        i |= 2;
                    } else {
                        throw new k36(b);
                    }
                } else {
                    i2 = a2.f(ohaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ohaVar);
        return new dx8(i, i2, str);
    }

    @Override
    public final oha d() {
        return descriptor;
    }
}
