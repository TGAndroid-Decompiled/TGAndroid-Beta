package defpackage;
public final class g59 implements d45 {
    public static final g59 a;
    private static final xqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.ProcessData", obj, 2);
        qx8Var.j("pid", false);
        qx8Var.j("uuid", false);
        descriptor = qx8Var;
    }

    @Override
    public final aa6[] a() {
        return new aa6[]{x36.a, twb.a};
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        i59 i59Var = (i59) obj;
        i59Var.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        int i = i59Var.a;
        a2.c(xqaVar, 0);
        a2.d(i);
        String str = i59Var.b;
        str.getClass();
        a2.c(xqaVar, 1);
        a2.k(str);
        a2.l(xqaVar);
    }

    @Override
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(xqaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(xqaVar, 1);
                        i |= 2;
                    } else {
                        throw new r96(c);
                    }
                } else {
                    i2 = b.e(xqaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(xqaVar);
        return new i59(i, i2, str);
    }

    @Override
    public final xqa d() {
        return descriptor;
    }
}
