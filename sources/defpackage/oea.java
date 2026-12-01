package defpackage;
public final class oea implements yw4 {
    public static final oea a;
    private static final mda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.SessionDetails", obj, 4);
        kl8Var.j("sessionId", false);
        kl8Var.j("firstSessionId", false);
        kl8Var.j("sessionIndex", false);
        kl8Var.j("sessionStartTimestampUs", false);
        descriptor = kl8Var;
    }

    @Override
    public final i06[] a() {
        eib eibVar = eib.a;
        return new i06[]{eibVar, eibVar, ju5.a, el6.a};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        qea qeaVar = (qea) obj;
        qeaVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        String str = qeaVar.a;
        str.getClass();
        a2.c(mdaVar, 0);
        a2.k(str);
        String str2 = qeaVar.b;
        str2.getClass();
        a2.c(mdaVar, 1);
        a2.k(str2);
        int i = qeaVar.c;
        a2.c(mdaVar, 2);
        a2.d(i);
        a2.f(mdaVar, 3, qeaVar.d);
        a2.l(mdaVar);
    }

    @Override
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(mdaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(mdaVar, 3);
                                i |= 8;
                            } else {
                                throw new zz5(b);
                            }
                        } else {
                            i2 = a2.f(mdaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(mdaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(mdaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(mdaVar);
        return new qea(i, str, str2, i2, j);
    }

    @Override
    public final mda d() {
        return descriptor;
    }
}
