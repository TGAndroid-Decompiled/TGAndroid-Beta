package defpackage;

import java.util.Map;
public final class mha implements my4 {
    public static final mha a;
    private static final oga descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        vo8 vo8Var = new vo8("com.google.firebase.sessions.SessionData", obj, 3);
        vo8Var.j("sessionDetails", false);
        vo8Var.j("backgroundTime", true);
        vo8Var.j("processDataMap", true);
        descriptor = vo8Var;
    }

    @Override
    public final x26[] a() {
        return new x26[]{qha.a, y3e.a(a0c.a), y3e.a((x26) oha.d[2].getValue())};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        oha ohaVar = (oha) obj;
        ohaVar.getClass();
        oga ogaVar = descriptor;
        k40 a2 = k40Var.a(ogaVar);
        a86[] a86VarArr = oha.d;
        qha qhaVar = qha.a;
        sha shaVar = ohaVar.a;
        Map map = ohaVar.c;
        c0c c0cVar = ohaVar.b;
        a2.i(ogaVar, 0, qhaVar, shaVar);
        if (a2.p(ogaVar) || c0cVar != null) {
            a2.h(ogaVar, 1, a0c.a, c0cVar);
        }
        if (a2.p(ogaVar) || map != null) {
            a2.h(ogaVar, 2, (x26) a86VarArr[2].getValue(), map);
        }
        a2.l(ogaVar);
    }

    @Override
    public final Object c(duf dufVar) {
        oga ogaVar = descriptor;
        duf b = dufVar.b(ogaVar);
        a86[] a86VarArr = oha.d;
        sha shaVar = null;
        boolean z = true;
        int i = 0;
        c0c c0cVar = null;
        Map map = null;
        while (z) {
            int c = b.c(ogaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(ogaVar, 2, (x26) a86VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new o26(c);
                        }
                    } else {
                        c0cVar = (c0c) b.j(ogaVar, 1, a0c.a, c0cVar);
                        i |= 2;
                    }
                } else {
                    shaVar = (sha) b.k(ogaVar, 0, qha.a, shaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(ogaVar);
        return new oha(i, shaVar, c0cVar, map);
    }

    @Override
    public final oga d() {
        return descriptor;
    }
}
