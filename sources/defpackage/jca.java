package defpackage;
public final class jca implements cw4 {
    public static final jca a;
    private static final hba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.SessionDetails", obj, 4);
        gj8Var.j("sessionId", false);
        gj8Var.j("firstSessionId", false);
        gj8Var.j("sessionIndex", false);
        gj8Var.j("sessionStartTimestampUs", false);
        descriptor = gj8Var;
    }

    @Override
    public final dz5[] a() {
        bgb bgbVar = bgb.a;
        return new dz5[]{bgbVar, bgbVar, et5.a, yj6.a};
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        lca lcaVar = (lca) obj;
        lcaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        String str = lcaVar.a;
        str.getClass();
        a2.c(hbaVar, 0);
        a2.k(str);
        String str2 = lcaVar.b;
        str2.getClass();
        a2.c(hbaVar, 1);
        a2.k(str2);
        int i = lcaVar.c;
        a2.c(hbaVar, 2);
        a2.d(i);
        a2.f(hbaVar, 3, lcaVar.d);
        a2.l(hbaVar);
    }

    @Override
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(hbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(hbaVar, 3);
                                i |= 8;
                            } else {
                                throw new uy5(b);
                            }
                        } else {
                            i2 = a2.e(hbaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(hbaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(hbaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hbaVar);
        return new lca(i, str, str2, i2, j);
    }

    @Override
    public final hba d() {
        return descriptor;
    }
}
