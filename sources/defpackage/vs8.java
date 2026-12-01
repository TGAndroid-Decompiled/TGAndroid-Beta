package defpackage;
public final class vs8 implements yw4 {
    public static final vs8 a;
    private static final ida descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gl8 gl8Var = new gl8("com.google.firebase.sessions.ProcessData", obj, 2);
        gl8Var.j("pid", false);
        gl8Var.j("uuid", false);
        descriptor = gl8Var;
    }

    @Override
    public final i06[] a() {
        return new i06[]{ju5.a, aib.a};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        xs8 xs8Var = (xs8) obj;
        xs8Var.getClass();
        ida idaVar = descriptor;
        m30 a2 = m30Var.a(idaVar);
        int i = xs8Var.a;
        a2.c(idaVar, 0);
        a2.d(i);
        String str = xs8Var.b;
        str.getClass();
        a2.c(idaVar, 1);
        a2.k(str);
        a2.l(idaVar);
    }

    @Override
    public final Object c(mqf mqfVar) {
        ida idaVar = descriptor;
        mqf a2 = mqfVar.a(idaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int b = a2.b(idaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b == 1) {
                        str = a2.n(idaVar, 1);
                        i |= 2;
                    } else {
                        throw new zz5(b);
                    }
                } else {
                    i2 = a2.f(idaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(idaVar);
        return new xs8(i, i2, str);
    }

    @Override
    public final ida d() {
        return descriptor;
    }
}
