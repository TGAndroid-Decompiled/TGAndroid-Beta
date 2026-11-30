package defpackage;
public final class cub implements hv4 {
    public static final cub a;
    private static final bba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        wi8 wi8Var = new wi8("com.google.firebase.sessions.Time", obj, 3);
        wi8Var.j("ms", false);
        wi8Var.j("us", true);
        wi8Var.j("seconds", true);
        descriptor = wi8Var;
    }

    @Override
    public final iy5[] a() {
        dj6 dj6Var = dj6.a;
        return new iy5[]{dj6Var, dj6Var, dj6Var};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        eub eubVar = (eub) obj;
        eubVar.getClass();
        bba bbaVar = descriptor;
        c30 a2 = c30Var.a(bbaVar);
        long j = eubVar.a;
        long j2 = eubVar.c;
        long j3 = eubVar.b;
        a2.f(bbaVar, 0, j);
        if (a2.p(bbaVar) || j3 != j * 1000) {
            a2.f(bbaVar, 1, j3);
        }
        if (a2.p(bbaVar) || j2 != j / 1000) {
            a2.f(bbaVar, 2, j2);
        }
        a2.l(bbaVar);
    }

    @Override
    public final Object c(vnf vnfVar) {
        bba bbaVar = descriptor;
        vnf a2 = vnfVar.a(bbaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(bbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(bbaVar, 2);
                            i |= 4;
                        } else {
                            throw new zx5(b);
                        }
                    } else {
                        j2 = a2.h(bbaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(bbaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(bbaVar);
        return new eub(i, j, j2, j3);
    }

    @Override
    public final bba d() {
        return descriptor;
    }
}
