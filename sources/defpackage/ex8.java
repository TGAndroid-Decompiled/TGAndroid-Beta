package defpackage;
public final class ex8 implements dz4 {
    public static final ex8 a;
    private static final rha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        rp8 rp8Var = new rp8("com.google.firebase.sessions.ProcessData", obj, 2);
        rp8Var.j("pid", false);
        rp8Var.j("uuid", false);
        descriptor = rp8Var;
    }

    @Override
    public final w36[] a() {
        return new w36[]{vx5.a, hnb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        gx8 gx8Var = (gx8) obj;
        gx8Var.getClass();
        rha rhaVar = descriptor;
        k40 a2 = k40Var.a(rhaVar);
        int i = gx8Var.a;
        a2.c(rhaVar, 0);
        a2.d(i);
        String str = gx8Var.b;
        str.getClass();
        a2.c(rhaVar, 1);
        a2.k(str);
        a2.l(rhaVar);
    }

    @Override
    public final Object c(cwf cwfVar) {
        rha rhaVar = descriptor;
        cwf a2 = cwfVar.a(rhaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(rhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(rhaVar, 1);
                        i |= 2;
                    } else {
                        throw new n36(b);
                    }
                } else {
                    i2 = a2.f(rhaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(rhaVar);
        return new gx8(i, i2, str);
    }

    @Override
    public final rha d() {
        return descriptor;
    }
}
