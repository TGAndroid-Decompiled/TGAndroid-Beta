package defpackage;
public final class cx8 implements bz4 {
    public static final cx8 a;
    private static final pha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.ProcessData", obj, 2);
        pp8Var.j("pid", false);
        pp8Var.j("uuid", false);
        descriptor = pp8Var;
    }

    @Override
    public final u36[] a() {
        return new u36[]{tx5.a, fnb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        ex8 ex8Var = (ex8) obj;
        ex8Var.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        int i = ex8Var.a;
        a2.c(phaVar, 0);
        a2.d(i);
        String str = ex8Var.b;
        str.getClass();
        a2.c(phaVar, 1);
        a2.k(str);
        a2.l(phaVar);
    }

    @Override
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(phaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(phaVar, 1);
                        i |= 2;
                    } else {
                        throw new l36(b);
                    }
                } else {
                    i2 = a2.f(phaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(phaVar);
        return new ex8(i, i2, str);
    }

    @Override
    public final pha d() {
        return descriptor;
    }
}
