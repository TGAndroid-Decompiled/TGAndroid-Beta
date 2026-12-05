package defpackage;

import java.util.Map;
public final class gga implements cy4 {
    public static final gga a;
    private static final ifa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hn8 hn8Var = new hn8("com.google.firebase.sessions.SessionData", obj, 3);
        hn8Var.j("sessionDetails", false);
        hn8Var.j("backgroundTime", true);
        hn8Var.j("processDataMap", true);
        descriptor = hn8Var;
    }

    @Override
    public final n16[] a() {
        return new n16[]{kga.a, a3e.a(zyb.a), a3e.a((n16) iga.d[2].getValue())};
    }

    @Override
    public final void b(a40 a40Var, Object obj) {
        iga igaVar = (iga) obj;
        igaVar.getClass();
        ifa ifaVar = descriptor;
        a40 a2 = a40Var.a(ifaVar);
        o66[] o66VarArr = iga.d;
        kga kgaVar = kga.a;
        mga mgaVar = igaVar.a;
        Map map = igaVar.c;
        bzb bzbVar = igaVar.b;
        a2.i(ifaVar, 0, kgaVar, mgaVar);
        if (a2.p(ifaVar) || bzbVar != null) {
            a2.h(ifaVar, 1, zyb.a, bzbVar);
        }
        if (a2.p(ifaVar) || map != null) {
            a2.h(ifaVar, 2, (n16) o66VarArr[2].getValue(), map);
        }
        a2.l(ifaVar);
    }

    @Override
    public final Object c(etf etfVar) {
        ifa ifaVar = descriptor;
        etf a2 = etfVar.a(ifaVar);
        o66[] o66VarArr = iga.d;
        mga mgaVar = null;
        boolean z = true;
        int i = 0;
        bzb bzbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(ifaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(ifaVar, 2, (n16) o66VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new e16(b);
                        }
                    } else {
                        bzbVar = (bzb) a2.j(ifaVar, 1, zyb.a, bzbVar);
                        i |= 2;
                    }
                } else {
                    mgaVar = (mga) a2.k(ifaVar, 0, kga.a, mgaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(ifaVar);
        return new iga(i, mgaVar, bzbVar, map);
    }

    @Override
    public final ifa d() {
        return descriptor;
    }
}
