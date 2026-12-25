package defpackage;
public final class mra implements g45 {
    public static final mra a;
    private static final fqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vw8 vw8Var = new vw8("com.google.firebase.sessions.SessionDetails", obj, 4);
        vw8Var.j("sessionId", false);
        vw8Var.j("firstSessionId", false);
        vw8Var.j("sessionIndex", false);
        vw8Var.j("sessionStartTimestampUs", false);
        descriptor = vw8Var;
    }

    @Override
    public final fa6[] a() {
        cwb cwbVar = cwb.a;
        return new fa6[]{cwbVar, cwbVar, c46.a, iv6.a};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        ora oraVar = (ora) obj;
        oraVar.getClass();
        fqa fqaVar = descriptor;
        u50 a2 = u50Var.a(fqaVar);
        String str = oraVar.a;
        str.getClass();
        a2.c(fqaVar, 0);
        a2.k(str);
        String str2 = oraVar.b;
        str2.getClass();
        a2.c(fqaVar, 1);
        a2.k(str2);
        int i = oraVar.c;
        a2.c(fqaVar, 2);
        a2.d(i);
        a2.f(fqaVar, 3, oraVar.d);
        a2.l(fqaVar);
    }

    @Override
    public final Object c(l7g l7gVar) {
        fqa fqaVar = descriptor;
        l7g a2 = l7gVar.a(fqaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(fqaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(fqaVar, 3);
                                i |= 8;
                            } else {
                                throw new w96(b);
                            }
                        } else {
                            i2 = a2.f(fqaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(fqaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(fqaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fqaVar);
        return new ora(i, str, str2, i2, j);
    }

    @Override
    public final fqa d() {
        return descriptor;
    }
}
