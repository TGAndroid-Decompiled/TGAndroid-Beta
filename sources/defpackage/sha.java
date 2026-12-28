package defpackage;

import java.util.Map;
public final class sha implements c05 {
    public static final sha a;
    private static final uga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gp8 gp8Var = new gp8("com.google.firebase.sessions.SessionData", obj, 3);
        gp8Var.j("sessionDetails", false);
        gp8Var.j("backgroundTime", true);
        gp8Var.j("processDataMap", true);
        descriptor = gp8Var;
    }

    @Override
    public final d46[] a() {
        return new d46[]{wha.a, gtg.a(nme.a), gtg.a((d46) uha.d[2].getValue())};
    }

    @Override
    public final void b(d50 d50Var, Object obj) {
        uha uhaVar = (uha) obj;
        uhaVar.getClass();
        uga ugaVar = descriptor;
        d50 a2 = d50Var.a(ugaVar);
        c96[] c96VarArr = uha.d;
        wha whaVar = wha.a;
        yha yhaVar = uhaVar.a;
        Map map = uhaVar.c;
        pme pmeVar = uhaVar.b;
        a2.i(ugaVar, 0, whaVar, yhaVar);
        if (a2.p(ugaVar) || pmeVar != null) {
            a2.h(ugaVar, 1, nme.a, pmeVar);
        }
        if (a2.p(ugaVar) || map != null) {
            a2.h(ugaVar, 2, (d46) c96VarArr[2].getValue(), map);
        }
        a2.l(ugaVar);
    }

    @Override
    public final Object c(iii iiiVar) {
        uga ugaVar = descriptor;
        iii a2 = iiiVar.a(ugaVar);
        c96[] c96VarArr = uha.d;
        yha yhaVar = null;
        boolean z = true;
        int i = 0;
        pme pmeVar = null;
        Map map = null;
        while (z) {
            int c = a2.c(ugaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) a2.j(ugaVar, 2, (d46) c96VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new u36(c);
                        }
                    } else {
                        pmeVar = (pme) a2.j(ugaVar, 1, nme.a, pmeVar);
                        i |= 2;
                    }
                } else {
                    yhaVar = (yha) a2.k(ugaVar, 0, wha.a, yhaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ugaVar);
        return new uha(i, yhaVar, pmeVar, map);
    }

    @Override
    public final uga d() {
        return descriptor;
    }
}
