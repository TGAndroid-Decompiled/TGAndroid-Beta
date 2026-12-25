package defpackage;
public final class m49 implements g45 {
    public static final m49 a;
    private static final fqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vw8 vw8Var = new vw8("com.google.firebase.sessions.ProcessData", obj, 2);
        vw8Var.j("pid", false);
        vw8Var.j("uuid", false);
        descriptor = vw8Var;
    }

    @Override
    public final fa6[] a() {
        return new fa6[]{c46.a, cwb.a};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        o49 o49Var = (o49) obj;
        o49Var.getClass();
        fqa fqaVar = descriptor;
        u50 a2 = u50Var.a(fqaVar);
        int i = o49Var.a;
        a2.c(fqaVar, 0);
        a2.d(i);
        String str = o49Var.b;
        str.getClass();
        a2.c(fqaVar, 1);
        a2.k(str);
        a2.l(fqaVar);
    }

    @Override
    public final Object c(l7g l7gVar) {
        fqa fqaVar = descriptor;
        l7g a2 = l7gVar.a(fqaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(fqaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(fqaVar, 1);
                        i |= 2;
                    } else {
                        throw new w96(b);
                    }
                } else {
                    i2 = a2.f(fqaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fqaVar);
        return new o49(i, i2, str);
    }

    @Override
    public final fqa d() {
        return descriptor;
    }
}
