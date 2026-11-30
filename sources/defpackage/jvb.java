package defpackage;
public final class jvb implements cw4 {
    public static final jvb a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.Time", obj, 3);
        ek8Var.j("ms", false);
        ek8Var.j("us", true);
        ek8Var.j("seconds", true);
        descriptor = ek8Var;
    }

    @Override
    public final lz5[] a() {
        hk6 hk6Var = hk6.a;
        return new lz5[]{hk6Var, hk6Var, hk6Var};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        lvb lvbVar = (lvb) obj;
        lvbVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        long j = lvbVar.a;
        long j2 = lvbVar.c;
        long j3 = lvbVar.b;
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
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hcaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(hcaVar, 2);
                            i |= 4;
                        } else {
                            throw new cz5(b);
                        }
                    } else {
                        j2 = a2.h(hcaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(hcaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hcaVar);
        return new lvb(i, j, j2, j3);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
