package defpackage;

import java.util.Map;
public final class gea implements yw4 {
    public static final gea a;
    private static final ida descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        gl8 gl8Var = new gl8("com.google.firebase.sessions.SessionData", obj, 3);
        gl8Var.j("sessionDetails", false);
        gl8Var.j("backgroundTime", true);
        gl8Var.j("processDataMap", true);
        descriptor = gl8Var;
    }

    @Override
    public final i06[] a() {
        return new i06[]{kea.a, h0e.a(lwb.a), h0e.a((i06) iea.d[2].getValue())};
    }

    @Override
    public final void b(m30 m30Var, Object obj) {
        iea ieaVar = (iea) obj;
        ieaVar.getClass();
        ida idaVar = descriptor;
        m30 a2 = m30Var.a(idaVar);
        j56[] j56VarArr = iea.d;
        kea keaVar = kea.a;
        mea meaVar = ieaVar.a;
        Map map = ieaVar.c;
        nwb nwbVar = ieaVar.b;
        a2.i(idaVar, 0, keaVar, meaVar);
        if (a2.p(idaVar) || nwbVar != null) {
            a2.h(idaVar, 1, lwb.a, nwbVar);
        }
        if (a2.p(idaVar) || map != null) {
            a2.h(idaVar, 2, (i06) j56VarArr[2].getValue(), map);
        }
        a2.l(idaVar);
    }

    @Override
    public final Object c(mqf mqfVar) {
        ida idaVar = descriptor;
        mqf a2 = mqfVar.a(idaVar);
        j56[] j56VarArr = iea.d;
        mea meaVar = null;
        boolean z = true;
        int i = 0;
        nwb nwbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(idaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(idaVar, 2, (i06) j56VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new zz5(b);
                        }
                    } else {
                        nwbVar = (nwb) a2.j(idaVar, 1, lwb.a, nwbVar);
                        i |= 2;
                    }
                } else {
                    meaVar = (mea) a2.k(idaVar, 0, kea.a, meaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(idaVar);
        return new iea(i, meaVar, nwbVar, map);
    }

    @Override
    public final ida d() {
        return descriptor;
    }
}
