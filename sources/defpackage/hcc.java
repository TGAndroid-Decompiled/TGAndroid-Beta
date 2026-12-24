package defpackage;
public final class hcc implements i45 {
    public static final hcc a;
    private static final fra descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.Time", obj, 3);
        vx8Var.j("ms", false);
        vx8Var.j("us", true);
        vx8Var.j("seconds", true);
        descriptor = vx8Var;
    }

    @Override
    public final ia6[] a() {
        lv6 lv6Var = lv6.a;
        return new ia6[]{lv6Var, lv6Var, lv6Var};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        jcc jccVar = (jcc) obj;
        jccVar.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        long j = jccVar.a;
        long j2 = jccVar.c;
        long j3 = jccVar.b;
        a2.f(fraVar, 0, j);
        if (a2.p(fraVar) || j3 != j * 1000) {
            a2.f(fraVar, 1, j3);
        }
        if (a2.p(fraVar) || j2 != j / 1000) {
            a2.f(fraVar, 2, j2);
        }
        a2.l(fraVar);
    }

    @Override
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(fraVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            j3 = a2.h(fraVar, 2);
                            i |= 4;
                        } else {
                            throw new z96(b);
                        }
                    } else {
                        j2 = a2.h(fraVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(fraVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fraVar);
        return new jcc(i, j, j2, j3);
    }

    @Override
    public final fra d() {
        return descriptor;
    }
}
