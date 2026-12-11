package defpackage;

import java.util.Map;
public final class eha implements ky4 {
    public static final eha a;
    private static final gga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        lo8 lo8Var = new lo8("com.google.firebase.sessions.SessionData", obj, 3);
        lo8Var.j("sessionDetails", false);
        lo8Var.j("backgroundTime", true);
        lo8Var.j("processDataMap", true);
        descriptor = lo8Var;
    }

    @Override
    public final v26[] a() {
        return new v26[]{iha.a, r3e.a(vzb.a), r3e.a((v26) gha.d[2].getValue())};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        gha ghaVar = (gha) obj;
        ghaVar.getClass();
        gga ggaVar = descriptor;
        k40 a2 = k40Var.a(ggaVar);
        y76[] y76VarArr = gha.d;
        iha ihaVar = iha.a;
        kha khaVar = ghaVar.a;
        Map map = ghaVar.c;
        xzb xzbVar = ghaVar.b;
        a2.i(ggaVar, 0, ihaVar, khaVar);
        if (a2.p(ggaVar) || xzbVar != null) {
            a2.h(ggaVar, 1, vzb.a, xzbVar);
        }
        if (a2.p(ggaVar) || map != null) {
            a2.h(ggaVar, 2, (v26) y76VarArr[2].getValue(), map);
        }
        a2.l(ggaVar);
    }

    @Override
    public final Object c(vtf vtfVar) {
        gga ggaVar = descriptor;
        vtf b = vtfVar.b(ggaVar);
        y76[] y76VarArr = gha.d;
        kha khaVar = null;
        boolean z = true;
        int i = 0;
        xzb xzbVar = null;
        Map map = null;
        while (z) {
            int c = b.c(ggaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(ggaVar, 2, (v26) y76VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new m26(c);
                        }
                    } else {
                        xzbVar = (xzb) b.j(ggaVar, 1, vzb.a, xzbVar);
                        i |= 2;
                    }
                } else {
                    khaVar = (kha) b.k(ggaVar, 0, iha.a, khaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ggaVar);
        return new gha(i, khaVar, xzbVar, map);
    }

    @Override
    public final gga d() {
        return descriptor;
    }
}
