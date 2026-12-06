package defpackage;
public final class dv8 implements iy4 {
    public static final dv8 a;
    private static final tfa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        on8 on8Var = new on8("com.google.firebase.sessions.ProcessData", obj, 2);
        on8Var.j("pid", false);
        on8Var.j("uuid", false);
        descriptor = on8Var;
    }

    @Override
    public final s16[] a() {
        return new s16[]{sv5.a, skb.a};
    }

    @Override
    public final void b(f40 f40Var, Object obj) {
        fv8 fv8Var = (fv8) obj;
        fv8Var.getClass();
        tfa tfaVar = descriptor;
        f40 a2 = f40Var.a(tfaVar);
        int i = fv8Var.a;
        a2.c(tfaVar, 0);
        a2.d(i);
        String str = fv8Var.b;
        str.getClass();
        a2.c(tfaVar, 1);
        a2.k(str);
        a2.l(tfaVar);
    }

    @Override
    public final Object c(ktf ktfVar) {
        tfa tfaVar = descriptor;
        ktf b = ktfVar.b(tfaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = b.c(tfaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = b.n(tfaVar, 1);
                        i |= 2;
                    } else {
                        throw new j16(c);
                    }
                } else {
                    i2 = b.e(tfaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(tfaVar);
        return new fv8(i, i2, str);
    }

    @Override
    public final tfa d() {
        return descriptor;
    }
}
