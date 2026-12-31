package defpackage;
public final class jt8 implements nx4 {
    public static final jt8 a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        em8 em8Var = new em8("com.google.firebase.sessions.ProcessData", obj, 2);
        em8Var.j("pid", false);
        em8Var.j("uuid", false);
        descriptor = em8Var;
    }

    @Override
    public final t06[] a() {
        return new t06[]{av5.a, wfb.a};
    }

    @Override
    public final void b(y40 y40Var, Object obj) {
        lt8 lt8Var = (lt8) obj;
        lt8Var.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        int i = lt8Var.a;
        a2.c(hcaVar, 0);
        a2.d(i);
        String str = lt8Var.b;
        str.getClass();
        a2.c(hcaVar, 1);
        a2.k(str);
        a2.l(hcaVar);
    }

    @Override
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(hcaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(hcaVar, 1);
                        i |= 2;
                    } else {
                        throw new k06(c);
                    }
                } else {
                    i2 = b.e(hcaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(hcaVar);
        return new lt8(i, i2, str);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
