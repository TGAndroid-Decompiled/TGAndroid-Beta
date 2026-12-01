package defpackage;

import java.util.Map;
public final class kea implements yw4 {
    public static final kea a;
    private static final mda descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        kl8 kl8Var = new kl8("com.google.firebase.sessions.SessionData", obj, 3);
        kl8Var.j("sessionDetails", false);
        kl8Var.j("backgroundTime", true);
        kl8Var.j("processDataMap", true);
        descriptor = kl8Var;
    }

    @Override
    public final i06[] a() {
        return new i06[]{oea.a, l0e.a(qwb.a), l0e.a((i06) mea.d[2].getValue())};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        mea meaVar = (mea) obj;
        meaVar.getClass();
        mda mdaVar = descriptor;
        m30 a2 = m30Var.a(mdaVar);
        j56[] j56VarArr = mea.d;
        oea oeaVar = oea.a;
        qea qeaVar = meaVar.a;
        Map map = meaVar.c;
        swb swbVar = meaVar.b;
        a2.i(mdaVar, 0, oeaVar, qeaVar);
        if (a2.p(mdaVar) || swbVar != null) {
            a2.h(mdaVar, 1, qwb.a, swbVar);
        }
        if (a2.p(mdaVar) || map != null) {
            a2.h(mdaVar, 2, (i06) j56VarArr[2].getValue(), map);
        }
        a2.l(mdaVar);
    }

    @Override
    public final Object c(qqf qqfVar) {
        mda mdaVar = descriptor;
        qqf a2 = qqfVar.a(mdaVar);
        j56[] j56VarArr = mea.d;
        qea qeaVar = null;
        boolean z = true;
        int i = 0;
        swb swbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(mdaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(mdaVar, 2, (i06) j56VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new zz5(b);
                        }
                    } else {
                        swbVar = (swb) a2.j(mdaVar, 1, qwb.a, swbVar);
                        i |= 2;
                    }
                } else {
                    qeaVar = (qea) a2.k(mdaVar, 0, oea.a, qeaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(mdaVar);
        return new mea(i, qeaVar, swbVar, map);
    }

    @Override
    public final mda d() {
        return descriptor;
    }
}
