package defpackage;
public final class via implements az4 {
    public static final via a;
    private static final oha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        op8 op8Var = new op8("com.google.firebase.sessions.SessionDetails", obj, 4);
        op8Var.j("sessionId", false);
        op8Var.j("firstSessionId", false);
        op8Var.j("sessionIndex", false);
        op8Var.j("sessionStartTimestampUs", false);
        descriptor = op8Var;
    }

    @Override
    public final t36[] a() {
        cnb cnbVar = cnb.a;
        return new t36[]{cnbVar, cnbVar, sx5.a, so6.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        xia xiaVar = (xia) obj;
        xiaVar.getClass();
        oha ohaVar = descriptor;
        k40 a2 = k40Var.a(ohaVar);
        String str = xiaVar.a;
        str.getClass();
        a2.c(ohaVar, 0);
        a2.k(str);
        String str2 = xiaVar.b;
        str2.getClass();
        a2.c(ohaVar, 1);
        a2.k(str2);
        int i = xiaVar.c;
        a2.c(ohaVar, 2);
        a2.d(i);
        a2.f(ohaVar, 3, xiaVar.d);
        a2.l(ohaVar);
    }

    @Override
    public final Object c(yvf yvfVar) {
        oha ohaVar = descriptor;
        yvf a2 = yvfVar.a(ohaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ohaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(ohaVar, 3);
                                i |= 8;
                            } else {
                                throw new k36(b);
                            }
                        } else {
                            i2 = a2.f(ohaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(ohaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(ohaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ohaVar);
        return new xia(i, str, str2, i2, j);
    }

    @Override
    public final oha d() {
        return descriptor;
    }
}
