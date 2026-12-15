package defpackage;
public final class sia implements yy4 {
    public static final sia a;
    private static final lha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lp8 lp8Var = new lp8("com.google.firebase.sessions.SessionDetails", obj, 4);
        lp8Var.j("sessionId", false);
        lp8Var.j("firstSessionId", false);
        lp8Var.j("sessionIndex", false);
        lp8Var.j("sessionStartTimestampUs", false);
        descriptor = lp8Var;
    }

    @Override
    public final r36[] a() {
        vmb vmbVar = vmb.a;
        return new r36[]{vmbVar, vmbVar, qx5.a, qo6.a};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        uia uiaVar = (uia) obj;
        uiaVar.getClass();
        lha lhaVar = descriptor;
        k40 a2 = k40Var.a(lhaVar);
        String str = uiaVar.a;
        str.getClass();
        a2.c(lhaVar, 0);
        a2.k(str);
        String str2 = uiaVar.b;
        str2.getClass();
        a2.c(lhaVar, 1);
        a2.k(str2);
        int i = uiaVar.c;
        a2.c(lhaVar, 2);
        a2.d(i);
        a2.f(lhaVar, 3, uiaVar.d);
        a2.l(lhaVar);
    }

    @Override
    public final Object c(ovf ovfVar) {
        lha lhaVar = descriptor;
        ovf a2 = ovfVar.a(lhaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(lhaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(lhaVar, 3);
                                i |= 8;
                            } else {
                                throw new i36(b);
                            }
                        } else {
                            i2 = a2.f(lhaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(lhaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(lhaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(lhaVar);
        return new uia(i, str, str2, i2, j);
    }

    @Override
    public final lha d() {
        return descriptor;
    }
}
