package defpackage;
public final class qja implements d05 {
    public static final qja a;
    private static final oia descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        yq8 yq8Var = new yq8("com.google.firebase.sessions.SessionDetails", obj, 4);
        yq8Var.j("sessionId", false);
        yq8Var.j("firstSessionId", false);
        yq8Var.j("sessionIndex", false);
        yq8Var.j("sessionStartTimestampUs", false);
        descriptor = yq8Var;
    }

    @Override
    public final e46[] a() {
        fnb fnbVar = fnb.a;
        return new e46[]{fnbVar, fnbVar, ky5.a, rp6.a};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        sja sjaVar = (sja) obj;
        sjaVar.getClass();
        oia oiaVar = descriptor;
        d50 a2 = d50Var.a(oiaVar);
        String str = sjaVar.a;
        str.getClass();
        a2.c(oiaVar, 0);
        a2.k(str);
        String str2 = sjaVar.b;
        str2.getClass();
        a2.c(oiaVar, 1);
        a2.k(str2);
        int i = sjaVar.c;
        a2.c(oiaVar, 2);
        a2.d(i);
        a2.f(oiaVar, 3, sjaVar.d);
        a2.l(oiaVar);
    }

    @Override
    public final Object c(cmi cmiVar) {
        oia oiaVar = descriptor;
        cmi a2 = cmiVar.a(oiaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int c = a2.c(oiaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                j = a2.h(oiaVar, 3);
                                i |= 8;
                            } else {
                                throw new v36(c);
                            }
                        } else {
                            i2 = a2.e(oiaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(oiaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(oiaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(oiaVar);
        return new sja(i, str, str2, i2, j);
    }

    @Override
    public final oia d() {
        return descriptor;
    }
}
