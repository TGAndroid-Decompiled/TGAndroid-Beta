package defpackage;
public final class v1c implements bz4 {
    public static final v1c a;
    private static final pha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.Time", obj, 3);
        pp8Var.j("ms", false);
        pp8Var.j("us", true);
        pp8Var.j("seconds", true);
        descriptor = pp8Var;
    }

    @Override
    public final u36[] a() {
        to6 to6Var = to6.a;
        return new u36[]{to6Var, to6Var, to6Var};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        x1c x1cVar = (x1c) obj;
        x1cVar.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        long j = x1cVar.a;
        long j2 = x1cVar.c;
        long j3 = x1cVar.b;
        a2.f(phaVar, 0, j);
        if (a2.p(phaVar) || j3 != j * 1000) {
            a2.f(phaVar, 1, j3);
        }
        if (a2.p(phaVar) || j2 != j / 1000) {
            a2.f(phaVar, 2, j2);
        }
        a2.l(phaVar);
    }

    @Override
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(phaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(phaVar, 2);
                            i |= 4;
                        } else {
                            throw new l36(b);
                        }
                    } else {
                        j2 = a2.h(phaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(phaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(phaVar);
        return new x1c(i, j, j2, j3);
    }

    @Override
    public final pha d() {
        return descriptor;
    }
}
