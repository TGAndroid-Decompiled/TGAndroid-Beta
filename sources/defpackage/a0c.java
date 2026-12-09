package defpackage;
public final class a0c implements my4 {
    public static final a0c a;
    private static final oga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.Time", obj, 3);
        vo8Var.j("ms", false);
        vo8Var.j("us", true);
        vo8Var.j("seconds", true);
        descriptor = vo8Var;
    }

    @Override
    public final x26[] a() {
        vn6 vn6Var = vn6.a;
        return new x26[]{vn6Var, vn6Var, vn6Var};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        c0c c0cVar = (c0c) obj;
        c0cVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        long j = c0cVar.a;
        long j2 = c0cVar.c;
        long j3 = c0cVar.b;
        a2.f(ogaVar, 0, j);
        if (a2.p(ogaVar) || j3 != j * 1000) {
            a2.f(ogaVar, 1, j3);
        }
        if (a2.p(ogaVar) || j2 != j / 1000) {
            a2.f(ogaVar, 2, j2);
        }
        a2.l(ogaVar);
    }

    @Override
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(ogaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = b.g(ogaVar, 2);
                            i |= 4;
                        } else {
                            throw new o26(c);
                        }
                    } else {
                        j2 = b.g(ogaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = b.g(ogaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ogaVar);
        return new c0c(i, j, j2, j3);
    }

    @Override
    public final oga d() {
        return descriptor;
    }
}
