package defpackage;
public final class ot8 implements tx4 {
    public static final ot8 a;
    private static final bea descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        am8 am8Var = new am8("com.google.firebase.sessions.ProcessData", obj, 2);
        am8Var.j("pid", false);
        am8Var.j("uuid", false);
        descriptor = am8Var;
    }

    @Override
    public final d16[] a() {
        return new d16[]{ev5.a, xib.a};
    }

    @Override
    public final void b(z30 z30Var, Object obj) {
        qt8 qt8Var = (qt8) obj;
        qt8Var.getClass();
        bea beaVar = descriptor;
        z30 a2 = z30Var.a(beaVar);
        int i = qt8Var.a;
        a2.c(beaVar, 0);
        a2.d(i);
        String str = qt8Var.b;
        str.getClass();
        a2.c(beaVar, 1);
        a2.k(str);
        a2.l(beaVar);
    }

    @Override
    public final Object c(qrf qrfVar) {
        bea beaVar = descriptor;
        qrf a2 = qrfVar.a(beaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(beaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(beaVar, 1);
                        i |= 2;
                    } else {
                        throw new u06(b);
                    }
                } else {
                    i2 = a2.f(beaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(beaVar);
        return new qt8(i, i2, str);
    }

    @Override
    public final bea d() {
        return descriptor;
    }
}
