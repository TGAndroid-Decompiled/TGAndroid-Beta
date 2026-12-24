package defpackage;

import java.util.Map;
public final class isa implements i45 {
    public static final isa a;
    private static final fra descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vx8 vx8Var = new vx8("com.google.firebase.sessions.SessionData", obj, 3);
        vx8Var.j("sessionDetails", false);
        vx8Var.j("backgroundTime", true);
        vx8Var.j("processDataMap", true);
        descriptor = vx8Var;
    }

    @Override
    public final ia6[] a() {
        return new ia6[]{msa.a, cje.a(hcc.a), cje.a((ia6) ksa.d[2].getValue())};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        ksa ksaVar = (ksa) obj;
        ksaVar.getClass();
        fra fraVar = descriptor;
        u50 a2 = u50Var.a(fraVar);
        mf6[] mf6VarArr = ksa.d;
        msa msaVar = msa.a;
        osa osaVar = ksaVar.a;
        Map map = ksaVar.c;
        jcc jccVar = ksaVar.b;
        a2.i(fraVar, 0, msaVar, osaVar);
        if (a2.p(fraVar) || jccVar != null) {
            a2.h(fraVar, 1, hcc.a, jccVar);
        }
        if (a2.p(fraVar) || map != null) {
            a2.h(fraVar, 2, (ia6) mf6VarArr[2].getValue(), map);
        }
        a2.l(fraVar);
    }

    @Override
    public final Object c(u8g u8gVar) {
        fra fraVar = descriptor;
        u8g a2 = u8gVar.a(fraVar);
        mf6[] mf6VarArr = ksa.d;
        osa osaVar = null;
        boolean z = true;
        int i = 0;
        jcc jccVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(fraVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(fraVar, 2, (ia6) mf6VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new z96(b);
                        }
                    } else {
                        jccVar = (jcc) a2.j(fraVar, 1, hcc.a, jccVar);
                        i |= 2;
                    }
                } else {
                    osaVar = (osa) a2.k(fraVar, 0, msa.a, osaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fraVar);
        return new ksa(i, osaVar, jccVar, map);
    }

    @Override
    public final fra d() {
        return descriptor;
    }
}
