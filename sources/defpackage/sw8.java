package defpackage;
public final class sw8 implements c05 {
    public static final sw8 a;
    private static final uga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.ProcessData", obj, 2);
        gp8Var.j("pid", false);
        gp8Var.j("uuid", false);
        descriptor = gp8Var;
    }

    @Override
    public final d46[] a() {
        return new d46[]{jy5.a, flb.a};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        uw8 uw8Var = (uw8) obj;
        uw8Var.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        int i = uw8Var.a;
        a2.c(ugaVar, 0);
        a2.d(i);
        String str = uw8Var.b;
        str.getClass();
        a2.c(ugaVar, 1);
        a2.k(str);
        a2.l(ugaVar);
    }

    @Override
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = a2.c(ugaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = a2.n(ugaVar, 1);
                        i |= 2;
                    } else {
                        throw new u36(c);
                    }
                } else {
                    i2 = a2.e(ugaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ugaVar);
        return new uw8(i, i2, str);
    }

    @Override
    public final uga d() {
        return descriptor;
    }
}
