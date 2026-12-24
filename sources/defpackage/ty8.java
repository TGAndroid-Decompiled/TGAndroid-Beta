package defpackage;
public final class ty8 implements hz4 {
    public static final ty8 a;
    private static final nja descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.ProcessData", obj, 2);
        hr8Var.j("pid", false);
        hr8Var.j("uuid", false);
        descriptor = hr8Var;
    }

    @Override
    public final h46[] a() {
        return new h46[]{gy5.a, gpb.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        vy8 vy8Var = (vy8) obj;
        vy8Var.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        int i = vy8Var.a;
        a2.c(njaVar, 0);
        a2.d(i);
        String str = vy8Var.b;
        str.getClass();
        a2.c(njaVar, 1);
        a2.k(str);
        a2.l(njaVar);
    }

    @Override
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(njaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(njaVar, 1);
                        i |= 2;
                    } else {
                        throw new y36(c);
                    }
                } else {
                    i2 = b.f(njaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(njaVar);
        return new vy8(i, i2, str);
    }

    @Override
    public final nja d() {
        return descriptor;
    }
}
