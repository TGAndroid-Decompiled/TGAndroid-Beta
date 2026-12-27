package defpackage;
public final class esa implements d45 {
    public static final esa a;
    private static final xqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.SessionDetails", obj, 4);
        qx8Var.j("sessionId", false);
        qx8Var.j("firstSessionId", false);
        qx8Var.j("sessionIndex", false);
        qx8Var.j("sessionStartTimestampUs", false);
        descriptor = qx8Var;
    }

    @Override
    public final aa6[] a() {
        twb twbVar = twb.a;
        return new aa6[]{twbVar, twbVar, x36.a, ev6.a};
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        gsa gsaVar = (gsa) obj;
        gsaVar.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        String str = gsaVar.a;
        str.getClass();
        a2.c(xqaVar, 0);
        a2.k(str);
        String str2 = gsaVar.b;
        str2.getClass();
        a2.c(xqaVar, 1);
        a2.k(str2);
        int i = gsaVar.c;
        a2.c(xqaVar, 2);
        a2.d(i);
        a2.f(xqaVar, 3, gsaVar.d);
        a2.l(xqaVar);
    }

    @Override
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = b.c(xqaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = b.h(xqaVar, 3);
                                i |= 8;
                            } else {
                                throw new r96(c);
                            }
                        } else {
                            i2 = b.e(xqaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = b.n(xqaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = b.n(xqaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(xqaVar);
        return new gsa(i, str, str2, i2, j);
    }

    @Override
    public final xqa d() {
        return descriptor;
    }
}
