package defpackage;

import java.util.Map;
public final class jea implements zw4 {
    public static final jea a;
    private static final lda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        jl8 jl8Var = new jl8("com.google.firebase.sessions.SessionData", obj, 3);
        jl8Var.j("sessionDetails", false);
        jl8Var.j("backgroundTime", true);
        jl8Var.j("processDataMap", true);
        descriptor = jl8Var;
    }

    @Override
    public final j06[] a() {
        return new j06[]{nea.a, k0e.a(owb.a), k0e.a((j06) lea.d[2].getValue())};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        lea leaVar = (lea) obj;
        leaVar.getClass();
        lda ldaVar = descriptor;
        m30 a2 = m30Var.a(ldaVar);
        k56[] k56VarArr = lea.d;
        nea neaVar = nea.a;
        pea peaVar = leaVar.a;
        Map map = leaVar.c;
        qwb qwbVar = leaVar.b;
        a2.i(ldaVar, 0, neaVar, peaVar);
        if (a2.p(ldaVar) || qwbVar != null) {
            a2.h(ldaVar, 1, owb.a, qwbVar);
        }
        if (a2.p(ldaVar) || map != null) {
            a2.h(ldaVar, 2, (j06) k56VarArr[2].getValue(), map);
        }
        a2.l(ldaVar);
    }

    @Override
    public final Object c(pqf pqfVar) {
        lda ldaVar = descriptor;
        pqf a2 = pqfVar.a(ldaVar);
        k56[] k56VarArr = lea.d;
        pea peaVar = null;
        boolean z = true;
        int i = 0;
        qwb qwbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(ldaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(ldaVar, 2, (j06) k56VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new a06(b);
                        }
                    } else {
                        qwbVar = (qwb) a2.j(ldaVar, 1, owb.a, qwbVar);
                        i |= 2;
                    }
                } else {
                    peaVar = (pea) a2.k(ldaVar, 0, nea.a, peaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ldaVar);
        return new lea(i, peaVar, qwbVar, map);
    }

    @Override
    public final lda d() {
        return descriptor;
    }
}
