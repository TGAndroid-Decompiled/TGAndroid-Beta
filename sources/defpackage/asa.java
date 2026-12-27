package defpackage;

import java.util.Map;
public final class asa implements d45 {
    public static final asa a;
    private static final xqa descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        qx8 qx8Var = new qx8("com.google.firebase.sessions.SessionData", obj, 3);
        qx8Var.j("sessionDetails", false);
        qx8Var.j("backgroundTime", true);
        qx8Var.j("processDataMap", true);
        descriptor = qx8Var;
    }

    @Override
    public final aa6[] a() {
        return new aa6[]{esa.a, o2g.a(lvd.a), o2g.a((aa6) csa.d[2].getValue())};
    }

    @Override
    public final void b(s50 s50Var, Object obj) {
        csa csaVar = (csa) obj;
        csaVar.getClass();
        xqa xqaVar = descriptor;
        s50 a2 = s50Var.a(xqaVar);
        ef6[] ef6VarArr = csa.d;
        esa esaVar = esa.a;
        gsa gsaVar = csaVar.a;
        Map map = csaVar.c;
        nvd nvdVar = csaVar.b;
        a2.i(xqaVar, 0, esaVar, gsaVar);
        if (a2.p(xqaVar) || nvdVar != null) {
            a2.h(xqaVar, 1, lvd.a, nvdVar);
        }
        if (a2.p(xqaVar) || map != null) {
            a2.h(xqaVar, 2, (aa6) ef6VarArr[2].getValue(), map);
        }
        a2.l(xqaVar);
    }

    @Override
    public final Object c(bsh bshVar) {
        xqa xqaVar = descriptor;
        bsh b = bshVar.b(xqaVar);
        ef6[] ef6VarArr = csa.d;
        gsa gsaVar = null;
        boolean z = true;
        int i = 0;
        nvd nvdVar = null;
        Map map = null;
        while (z) {
            int c = b.c(xqaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(xqaVar, 2, (aa6) ef6VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new r96(c);
                        }
                    } else {
                        nvdVar = (nvd) b.j(xqaVar, 1, lvd.a, nvdVar);
                        i |= 2;
                    }
                } else {
                    gsaVar = (gsa) b.k(xqaVar, 0, esa.a, gsaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(xqaVar);
        return new csa(i, gsaVar, nvdVar, map);
    }

    @Override
    public final xqa d() {
        return descriptor;
    }
}
