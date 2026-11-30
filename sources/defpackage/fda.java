package defpackage;

import java.util.Map;
public final class fda implements cw4 {
    public static final fda a;
    private static final hca descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        ek8 ek8Var = new ek8("com.google.firebase.sessions.SessionData", obj, 3);
        ek8Var.j("sessionDetails", false);
        ek8Var.j("backgroundTime", true);
        ek8Var.j("processDataMap", true);
        descriptor = ek8Var;
    }

    @Override
    public final lz5[] a() {
        return new lz5[]{jda.a, hzd.a(jvb.a), hzd.a((lz5) hda.d[2].getValue())};
    }

    @Override
    public final void b(c30 c30Var, Object obj) {
        hda hdaVar = (hda) obj;
        hdaVar.getClass();
        hca hcaVar = descriptor;
        c30 a2 = c30Var.a(hcaVar);
        m46[] m46VarArr = hda.d;
        jda jdaVar = jda.a;
        lda ldaVar = hdaVar.a;
        Map map = hdaVar.c;
        lvb lvbVar = hdaVar.b;
        a2.i(hcaVar, 0, jdaVar, ldaVar);
        if (a2.p(hcaVar) || lvbVar != null) {
            a2.h(hcaVar, 1, jvb.a, lvbVar);
        }
        if (a2.p(hcaVar) || map != null) {
            a2.h(hcaVar, 2, (lz5) m46VarArr[2].getValue(), map);
        }
        a2.l(hcaVar);
    }

    @Override
    public final Object c(npf npfVar) {
        hca hcaVar = descriptor;
        npf a2 = npfVar.a(hcaVar);
        m46[] m46VarArr = hda.d;
        lda ldaVar = null;
        boolean z = true;
        int i = 0;
        lvb lvbVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(hcaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(hcaVar, 2, (lz5) m46VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new cz5(b);
                        }
                    } else {
                        lvbVar = (lvb) a2.j(hcaVar, 1, jvb.a, lvbVar);
                        i |= 2;
                    }
                } else {
                    ldaVar = (lda) a2.k(hcaVar, 0, jda.a, ldaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(hcaVar);
        return new hda(i, ldaVar, lvbVar, map);
    }

    @Override
    public final hca d() {
        return descriptor;
    }
}
