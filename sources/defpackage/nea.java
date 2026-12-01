package defpackage;
public final class nea implements zw4 {
    public static final nea a;
    private static final lda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.SessionDetails", obj, 4);
        jl8Var.j("sessionId", false);
        jl8Var.j("firstSessionId", false);
        jl8Var.j("sessionIndex", false);
        jl8Var.j("sessionStartTimestampUs", false);
        descriptor = jl8Var;
    }

    @Override
    public final j06[] a() {
        dib dibVar = dib.a;
        return new j06[]{dibVar, dibVar, ku5.a, fl6.a};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        pea peaVar = (pea) obj;
        peaVar.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        String str = peaVar.a;
        str.getClass();
        a2.c(ldaVar, 0);
        a2.k(str);
        String str2 = peaVar.b;
        str2.getClass();
        a2.c(ldaVar, 1);
        a2.k(str2);
        int i = peaVar.c;
        a2.c(ldaVar, 2);
        a2.d(i);
        a2.f(ldaVar, 3, peaVar.d);
        a2.l(ldaVar);
    }

    @Override
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean z = true;
        while (z) {
            int b = a2.b(ldaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b == 3) {
                                j = a2.h(ldaVar, 3);
                                i |= 8;
                            } else {
                                throw new a06(b);
                            }
                        } else {
                            i2 = a2.f(ldaVar, 2);
                            i |= 4;
                        }
                    } else {
                        str2 = a2.n(ldaVar, 1);
                        i |= 2;
                    }
                } else {
                    str = a2.n(ldaVar, 0);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ldaVar);
        return new pea(i, str, str2, i2, j);
    }

    @Override
    public final lda d() {
        return descriptor;
    }
}
