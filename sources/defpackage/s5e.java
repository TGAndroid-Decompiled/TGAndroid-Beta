package defpackage;

import sun.misc.Unsafe;
public abstract class s5e {
    public static og3 a(l03 l03Var, gw4 gw4Var) {
        ?? c2Var = new c2(dpe.b(l03Var, u54.a), true);
        c2Var.R(o03.a, c2Var, gw4Var);
        return c2Var;
    }

    public static l0b b(l03 l03Var, gw4 gw4Var) {
        ?? c2Var = new c2(dpe.b(l03Var, u54.a), true);
        c2Var.R(o03.a, c2Var, gw4Var);
        return c2Var;
    }

    public static final Object c(d03 d03Var, gw4 gw4Var, qz2 qz2Var) {
        d03 a;
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        if (!((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue()) {
            a = context.plus(d03Var);
        } else {
            a = dpe.a(context, d03Var, false);
        }
        s1f.a(a);
        if (a == context) {
            g3a g3aVar = new g3a(qz2Var, a);
            return ldf.a(g3aVar, g3aVar, gw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (dy5.a(a.get(bm2Var), context.get(bm2Var))) {
            djc djcVar = new djc(qz2Var, a);
            d03 d03Var2 = djcVar.d;
            Object c = etd.c(d03Var2, null);
            try {
                return ldf.a(djcVar, djcVar, gw4Var);
            } finally {
                etd.a(d03Var2, c);
            }
        }
        g3a g3aVar2 = new g3a(qz2Var, a);
        try {
            vhc.c(d1f.a(((yg0) gw4Var).create(g3aVar2, g3aVar2)), mjc.a);
            do {
                unsafe = cy.a;
                j = yr3.f;
                int intVolatile = unsafe.getIntVolatile(g3aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = eqd.a(g3aVar2.v());
                        if (a2 instanceof js2) {
                            throw ((js2) a2).a;
                        }
                        return a2;
                    }
                    prb.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(g3aVar2, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            g3aVar2.resumeWith(new an9(th));
            throw th;
        }
    }
}
