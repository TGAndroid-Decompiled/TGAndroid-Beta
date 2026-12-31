package defpackage;

import java.util.Map;
public final class eda implements nx4 {
    public static final eda a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        em8 em8Var = new em8("com.google.firebase.sessions.SessionData", obj, 3);
        em8Var.j("sessionDetails", false);
        em8Var.j("backgroundTime", true);
        em8Var.j("processDataMap", true);
        descriptor = em8Var;
    }

    @Override
    public final t06[] a() {
        return new t06[]{ida.a, c5h.a(kye.a), c5h.a((t06) gda.d[2].getValue())};
    }

    @Override
    public final void b(y40 y40Var, Object obj) {
        gda gdaVar = (gda) obj;
        gdaVar.getClass();
        hca hcaVar = descriptor;
        y40 a2 = y40Var.a(hcaVar);
        v56[] v56VarArr = gda.d;
        ida idaVar = ida.a;
        kda kdaVar = gdaVar.a;
        Map map = gdaVar.c;
        mye myeVar = gdaVar.b;
        a2.i(hcaVar, 0, idaVar, kdaVar);
        if (a2.p(hcaVar) || myeVar != null) {
            a2.h(hcaVar, 1, kye.a, myeVar);
        }
        if (a2.p(hcaVar) || map != null) {
            a2.h(hcaVar, 2, (t06) v56VarArr[2].getValue(), map);
        }
        a2.l(hcaVar);
    }

    @Override
    public final Object c(nti ntiVar) {
        hca hcaVar = descriptor;
        nti b = ntiVar.b(hcaVar);
        v56[] v56VarArr = gda.d;
        kda kdaVar = null;
        boolean z = true;
        int i = 0;
        mye myeVar = null;
        Map map = null;
        while (z) {
            int c = b.c(hcaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(hcaVar, 2, (t06) v56VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new k06(c);
                        }
                    } else {
                        myeVar = (mye) b.j(hcaVar, 1, kye.a, myeVar);
                        i |= 2;
                    }
                } else {
                    kdaVar = (kda) b.k(hcaVar, 0, ida.a, kdaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(hcaVar);
        return new gda(i, kdaVar, myeVar, map);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
