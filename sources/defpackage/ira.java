package defpackage;

import java.util.Map;
public final class ira implements g45 {
    public static final ira a;
    private static final fqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vw8 vw8Var = new vw8("com.google.firebase.sessions.SessionData", obj, 3);
        vw8Var.j("sessionDetails", false);
        vw8Var.j("backgroundTime", true);
        vw8Var.j("processDataMap", true);
        descriptor = vw8Var;
    }

    @Override
    public final fa6[] a() {
        return new fa6[]{mra.a, zhe.a(wac.a), zhe.a((fa6) kra.d[2].getValue())};
    }

    @Override
    public final void b(u50 u50Var, Object obj) {
        kra kraVar = (kra) obj;
        kraVar.getClass();
        fqa fqaVar = descriptor;
        u50 a2 = u50Var.a(fqaVar);
        jf6[] jf6VarArr = kra.d;
        mra mraVar = mra.a;
        ora oraVar = kraVar.a;
        Map map = kraVar.c;
        yac yacVar = kraVar.b;
        a2.i(fqaVar, 0, mraVar, oraVar);
        if (a2.p(fqaVar) || yacVar != null) {
            a2.h(fqaVar, 1, wac.a, yacVar);
        }
        if (a2.p(fqaVar) || map != null) {
            a2.h(fqaVar, 2, (fa6) jf6VarArr[2].getValue(), map);
        }
        a2.l(fqaVar);
    }

    @Override
    public final Object c(l7g l7gVar) {
        fqa fqaVar = descriptor;
        l7g a2 = l7gVar.a(fqaVar);
        jf6[] jf6VarArr = kra.d;
        ora oraVar = null;
        boolean z = true;
        int i = 0;
        yac yacVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(fqaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(fqaVar, 2, (fa6) jf6VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new w96(b);
                        }
                    } else {
                        yacVar = (yac) a2.j(fqaVar, 1, wac.a, yacVar);
                        i |= 2;
                    }
                } else {
                    oraVar = (ora) a2.k(fqaVar, 0, mra.a, oraVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(fqaVar);
        return new kra(i, oraVar, yacVar, map);
    }

    @Override
    public final fqa d() {
        return descriptor;
    }
}
