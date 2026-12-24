package defpackage;
public final class l59 implements i45 {
    public static final l59 a;
    private static final fra descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.ProcessData", obj, 2);
        vx8Var.j("pid", false);
        vx8Var.j("uuid", false);
        descriptor = vx8Var;
    }

    @Override
    public final ia6[] a() {
        return new ia6[]{f46.a, axb.a};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        n59 n59Var = (n59) obj;
        n59Var.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        int i = n59Var.a;
        a2.c(fraVar, 0);
        a2.d(i);
        String str = n59Var.b;
        str.getClass();
        a2.c(fraVar, 1);
        a2.k(str);
        a2.l(fraVar);
    }

    @Override
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(fraVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(fraVar, 1);
                        i |= 2;
                    } else {
                        throw new z96(b);
                    }
                } else {
                    i2 = a2.f(fraVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fraVar);
        return new n59(i, i2, str);
    }

    @Override
    public final fra d() {
        return descriptor;
    }
}
