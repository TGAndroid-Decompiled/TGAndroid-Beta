package defpackage;
public final class jy8 implements d05 {
    public static final jy8 a;
    private static final oia descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.ProcessData", obj, 2);
        yq8Var.j("pid", false);
        yq8Var.j("uuid", false);
        descriptor = yq8Var;
    }

    @Override
    public final e46[] a() {
        return new e46[]{ky5.a, fnb.a};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        ly8 ly8Var = (ly8) obj;
        ly8Var.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        int i = ly8Var.a;
        a2.c(oiaVar, 0);
        a2.d(i);
        String str = ly8Var.b;
        str.getClass();
        a2.c(oiaVar, 1);
        a2.k(str);
        a2.l(oiaVar);
    }

    @Override
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        String str = null;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        while (z) {
            int c = a2.c(oiaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c == 1) {
                        str = a2.n(oiaVar, 1);
                        i |= 2;
                    } else {
                        throw new v36(c);
                    }
                } else {
                    i2 = a2.e(oiaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(oiaVar);
        return new ly8(i, i2, str);
    }

    @Override
    public final oia d() {
        return descriptor;
    }
}
