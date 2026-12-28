package defpackage;
public final class nme implements c05 {
    public static final nme a;
    private static final uga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.Time", obj, 3);
        gp8Var.j("ms", false);
        gp8Var.j("us", true);
        gp8Var.j("seconds", true);
        descriptor = gp8Var;
    }

    @Override
    public final d46[] a() {
        wo6 wo6Var = wo6.a;
        return new d46[]{wo6Var, wo6Var, wo6Var};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        pme pmeVar = (pme) obj;
        pmeVar.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        long j = pmeVar.a;
        long j2 = pmeVar.c;
        long j3 = pmeVar.b;
        a2.f(ugaVar, 0, j);
        if (a2.p(ugaVar) || j3 != j * 1000) {
            a2.f(ugaVar, 1, j3);
        }
        if (a2.p(ugaVar) || j2 != j / 1000) {
            a2.f(ugaVar, 2, j2);
        }
        a2.l(ugaVar);
    }

    @Override
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(ugaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = a2.h(ugaVar, 2);
                            i |= 4;
                        } else {
                            throw new u36(c);
                        }
                    } else {
                        j2 = a2.h(ugaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(ugaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ugaVar);
        return new pme(i, j, j2, j3);
    }

    @Override
    public final uga d() {
        return descriptor;
    }
}
