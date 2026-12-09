package defpackage;
public final class iw8 implements my4 {
    public static final iw8 a;
    private static final oga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.ProcessData", obj, 2);
        vo8Var.j("pid", false);
        vo8Var.j("uuid", false);
        descriptor = vo8Var;
    }

    @Override
    public final x26[] a() {
        return new x26[]{ww5.a, olb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        kw8 kw8Var = (kw8) obj;
        kw8Var.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        int i = kw8Var.a;
        a2.c(ogaVar, 0);
        a2.d(i);
        String str = kw8Var.b;
        str.getClass();
        a2.c(ogaVar, 1);
        a2.k(str);
        a2.l(ogaVar);
    }

    @Override
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(ogaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(ogaVar, 1);
                        i |= 2;
                    } else {
                        throw new o26(c);
                    }
                } else {
                    i2 = b.e(ogaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ogaVar);
        return new kw8(i, i2, str);
    }

    @Override
    public final oga d() {
        return descriptor;
    }
}
