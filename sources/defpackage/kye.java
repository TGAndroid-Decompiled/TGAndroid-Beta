package defpackage;
public final class kye implements nx4 {
    public static final kye a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        em8 em8Var = new em8("com.google.firebase.sessions.Time", obj, 3);
        em8Var.j("ms", false);
        em8Var.j("us", true);
        em8Var.j("seconds", true);
        descriptor = em8Var;
    }

    @Override
    public final t06[] a() {
        am6 am6Var = am6.a;
        return new t06[]{am6Var, am6Var, am6Var};
    }

    @Override
    public final void b(y40 y40Var, Object obj) {
        mye myeVar = (mye) obj;
        myeVar.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        long j = myeVar.a;
        long j2 = myeVar.c;
        long j3 = myeVar.b;
        a2.f(hcaVar, 0, j);
        if (a2.p(hcaVar) || j3 != j * 1000) {
            a2.f(hcaVar, 1, j3);
        }
        if (a2.p(hcaVar) || j2 != j / 1000) {
            a2.f(hcaVar, 2, j2);
        }
        a2.l(hcaVar);
    }

    @Override
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(hcaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = b.h(hcaVar, 2);
                            i |= 4;
                        } else {
                            throw new k06(c);
                        }
                    } else {
                        j2 = b.h(hcaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = b.h(hcaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(hcaVar);
        return new mye(i, j, j2, j3);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
