package defpackage;

import java.util.Map;
public final class fca implements cw4 {
    public static final fca a;
    private static final hba descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gj8 gj8Var = new gj8("com.google.firebase.sessions.SessionData", obj, 3);
        gj8Var.j("sessionDetails", false);
        gj8Var.j("backgroundTime", true);
        gj8Var.j("processDataMap", true);
        descriptor = gj8Var;
    }

    @Override
    public final dz5[] a() {
        return new dz5[]{jca.a, wxd.a(oub.a), wxd.a((dz5) hca.d[2].getValue())};
    }

    @Override
    public final void b(c40 c40Var, Object obj) {
        hca hcaVar = (hca) obj;
        hcaVar.getClass();
        hba hbaVar = descriptor;
        c40 a2 = c40Var.a(hbaVar);
        e46[] e46VarArr = hca.d;
        jca jcaVar = jca.a;
        lca lcaVar = hcaVar.a;
        Map map = hcaVar.c;
        qub qubVar = hcaVar.b;
        a2.i(hbaVar, 0, jcaVar, lcaVar);
        if (a2.p(hbaVar) || qubVar != null) {
            a2.h(hbaVar, 1, oub.a, qubVar);
        }
        if (a2.p(hbaVar) || map != null) {
            a2.h(hbaVar, 2, (dz5) e46VarArr[2].getValue(), map);
        }
        a2.l(hbaVar);
    }

    @Override
    public final Object c(hof hofVar) {
        hba hbaVar = descriptor;
        hof a2 = hofVar.a(hbaVar);
        e46[] e46VarArr = hca.d;
        lca lcaVar = null;
        boolean z = true;
        int i = 0;
        qub qubVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(hbaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(hbaVar, 2, (dz5) e46VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new uy5(b);
                        }
                    } else {
                        qubVar = (qub) a2.j(hbaVar, 1, oub.a, qubVar);
                        i |= 2;
                    }
                } else {
                    lcaVar = (lca) a2.k(hbaVar, 0, jca.a, lcaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hbaVar);
        return new hca(i, lcaVar, qubVar, map);
    }

    @Override
    public final hba d() {
        return descriptor;
    }
}
