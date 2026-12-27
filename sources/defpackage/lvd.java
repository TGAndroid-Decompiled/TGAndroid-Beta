package defpackage;
public final class lvd implements d45 {
    public static final lvd a;
    private static final xqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.Time", obj, 3);
        qx8Var.j("ms", false);
        qx8Var.j("us", true);
        qx8Var.j("seconds", true);
        descriptor = qx8Var;
    }

    @Override
    public final aa6[] a() {
        ev6 ev6Var = ev6.a;
        return new aa6[]{ev6Var, ev6Var, ev6Var};
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        nvd nvdVar = (nvd) obj;
        nvdVar.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        long j = nvdVar.a;
        long j2 = nvdVar.c;
        long j3 = nvdVar.b;
        a2.f(xqaVar, 0, j);
        if (a2.p(xqaVar) || j3 != j * 1000) {
            a2.f(xqaVar, 1, j3);
        }
        if (a2.p(xqaVar) || j2 != j / 1000) {
            a2.f(xqaVar, 2, j2);
        }
        a2.l(xqaVar);
    }

    @Override
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = b.c(xqaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = b.h(xqaVar, 2);
                            i |= 4;
                        } else {
                            throw new r96(c);
                        }
                    } else {
                        j2 = b.h(xqaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = b.h(xqaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(xqaVar);
        return new nvd(i, j, j2, j3);
    }

    @Override
    public final xqa d() {
        return descriptor;
    }
}
