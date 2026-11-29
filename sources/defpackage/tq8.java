package defpackage;
public final class tq8 implements cw4 {
    public static final tq8 a;
    private static final hba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.ProcessData", obj, 2);
        gj8Var.j("pid", false);
        gj8Var.j("uuid", false);
        descriptor = gj8Var;
    }

    @Override
    public final dz5[] a() {
        return new dz5[]{et5.a, bgb.a};
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        vq8 vq8Var = (vq8) obj;
        vq8Var.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        int i = vq8Var.a;
        a2.c(hbaVar, 0);
        a2.d(i);
        String str = vq8Var.b;
        str.getClass();
        a2.c(hbaVar, 1);
        a2.k(str);
        a2.l(hbaVar);
    }

    @Override
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(hbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(hbaVar, 1);
                        i |= 2;
                    } else {
                        throw new uy5(b);
                    }
                } else {
                    i2 = a2.e(hbaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hbaVar);
        return new vq8(i, i2, str);
    }

    @Override
    public final hba d() {
        return descriptor;
    }
}
