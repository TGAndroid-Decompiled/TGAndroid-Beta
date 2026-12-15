package defpackage;

import java.util.Map;
public final class sia implements bz4 {
    public static final sia a;
    private static final pha descriptor;

    static {
        ?? obj = new Object();
        a = obj;
        pp8 pp8Var = new pp8("com.google.firebase.sessions.SessionData", obj, 3);
        pp8Var.j("sessionDetails", false);
        pp8Var.j("backgroundTime", true);
        pp8Var.j("processDataMap", true);
        descriptor = pp8Var;
    }

    @Override
    public final u36[] a() {
        return new u36[]{wia.a, v5e.a(v1c.a), v5e.a((u36) uia.d[2].getValue())};
    }

    @Override
    public final void b(k40 k40Var, Object obj) {
        uia uiaVar = (uia) obj;
        uiaVar.getClass();
        pha phaVar = descriptor;
        k40 a2 = k40Var.a(phaVar);
        x86[] x86VarArr = uia.d;
        wia wiaVar = wia.a;
        yia yiaVar = uiaVar.a;
        Map map = uiaVar.c;
        x1c x1cVar = uiaVar.b;
        a2.i(phaVar, 0, wiaVar, yiaVar);
        if (a2.p(phaVar) || x1cVar != null) {
            a2.h(phaVar, 1, v1c.a, x1cVar);
        }
        if (a2.p(phaVar) || map != null) {
            a2.h(phaVar, 2, (u36) x86VarArr[2].getValue(), map);
        }
        a2.l(phaVar);
    }

    @Override
    public final Object c(awf awfVar) {
        pha phaVar = descriptor;
        awf a2 = awfVar.a(phaVar);
        x86[] x86VarArr = uia.d;
        yia yiaVar = null;
        boolean z = true;
        int i = 0;
        x1c x1cVar = null;
        Map map = null;
        while (z) {
            int b = a2.b(phaVar);
            if (b != -1) {
                if (b != 0) {
                    if (b != 1) {
                        if (b == 2) {
                            map = (Map) a2.j(phaVar, 2, (u36) x86VarArr[2].getValue(), map);
                            i |= 4;
                        } else {
                            throw new l36(b);
                        }
                    } else {
                        x1cVar = (x1c) a2.j(phaVar, 1, v1c.a, x1cVar);
                        i |= 2;
                    }
                } else {
                    yiaVar = (yia) a2.k(phaVar, 0, wia.a, yiaVar);
                    i |= 1;
                }
            } else {
                z = false;
            }
        }
        a2.o(phaVar);
        return new uia(i, yiaVar, x1cVar, map);
    }

    @Override
    public final pha d() {
        return descriptor;
    }
}
