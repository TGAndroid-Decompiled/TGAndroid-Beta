package defpackage;
public final class ope implements d05 {
    public static final ope a;
    private static final oia descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.Time", obj, 3);
        yq8Var.j("ms", false);
        yq8Var.j("us", true);
        yq8Var.j("seconds", true);
        descriptor = yq8Var;
    }

    @Override
    public final e46[] a() {
        rp6 rp6Var = rp6.a;
        return new e46[]{rp6Var, rp6Var, rp6Var};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        qpe qpeVar = (qpe) obj;
        qpeVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        long j = qpeVar.a;
        long j2 = qpeVar.c;
        long j3 = qpeVar.b;
        a2.f(oiaVar, 0, j);
        if (a2.p(oiaVar) || j3 != j * 1000) {
            a2.f(oiaVar, 1, j3);
        }
        if (a2.p(oiaVar) || j2 != j / 1000) {
            a2.f(oiaVar, 2, j2);
        }
        a2.l(oiaVar);
    }

    @Override
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(oiaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            j3 = a2.h(oiaVar, 2);
                            i |= 4;
                        } else {
                            throw new v36(c);
                        }
                    } else {
                        j2 = a2.h(oiaVar, 1);
                        i |= 2;
                    }
                } else {
                    j = a2.h(oiaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(oiaVar);
        return new qpe(i, j, j2, j3);
    }

    @Override
    public final oia d() {
        return descriptor;
    }
}
