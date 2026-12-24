package defpackage;

import java.util.Map;
public final class qka implements hz4 {
    public static final qka a;
    private static final nja descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        hr8 hr8Var = new hr8("com.google.firebase.sessions.SessionData", obj, 3);
        hr8Var.j("sessionDetails", false);
        hr8Var.j("backgroundTime", true);
        hr8Var.j("processDataMap", true);
        descriptor = hr8Var;
    }

    @Override
    public final h46[] a() {
        return new h46[]{uka.a, z8e.a(k4c.a), z8e.a((h46) ska.d[2].getValue())};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        ska skaVar = (ska) obj;
        skaVar.getClass();
        nja njaVar = descriptor;
        k40 a2 = k40Var.a(njaVar);
        l96[] l96VarArr = ska.d;
        uka ukaVar = uka.a;
        wka wkaVar = skaVar.a;
        Map map = skaVar.c;
        m4c m4cVar = skaVar.b;
        a2.i(njaVar, 0, ukaVar, wkaVar);
        if (a2.p(njaVar) || m4cVar != null) {
            a2.h(njaVar, 1, k4c.a, m4cVar);
        }
        if (a2.p(njaVar) || map != null) {
            a2.h(njaVar, 2, (h46) l96VarArr[2].getValue(), map);
        }
        a2.l(njaVar);
    }

    @Override
    public final Object c(kzf kzfVar) {
        nja njaVar = descriptor;
        kzf b = kzfVar.b(njaVar);
        l96[] l96VarArr = ska.d;
        wka wkaVar = null;
        boolean z = true;
        int i = 0;
        m4c m4cVar = null;
        Map map = null;
        while (z) {
            int c = b.c(njaVar);
            if (c != -1) {
                if (c != 0) {
                    if (c != 1) {
                        if (c == 2) {
                            map = (Map) b.j(njaVar, 2, (h46) l96VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new y36(c);
                        }
                    } else {
                        m4cVar = (m4c) b.j(njaVar, 1, k4c.a, m4cVar);
                        i |= 2;
                    }
                } else {
                    wkaVar = (wka) b.k(njaVar, 0, uka.a, wkaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        b.o(njaVar);
        return new ska(i, wkaVar, m4cVar, map);
    }

    @Override
    public final nja d() {
        return descriptor;
    }
}
