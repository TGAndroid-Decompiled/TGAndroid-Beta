package defpackage;

import sun.misc.Unsafe;
public abstract class i5e {
    public static og3 a(l03 l03Var, ew4 ew4Var) {
        ?? c2Var = new c2(toe.b(l03Var, s54.a), true);
        c2Var.R(o03.a, c2Var, ew4Var);
        return c2Var;
    }

    public static i0b b(l03 l03Var, ew4 ew4Var) {
        ?? c2Var = new c2(toe.b(l03Var, s54.a), true);
        c2Var.R(o03.a, c2Var, ew4Var);
        return c2Var;
    }

    public static final Object c(d03 d03Var, ew4 ew4Var, qz2 qz2Var) {
        d03 a;
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        if (!((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue()) {
            a = context.plus(d03Var);
        } else {
            a = toe.a(context, d03Var, false);
        }
        i1f.a(a);
        if (a == context) {
            d3a d3aVar = new d3a(qz2Var, a);
            return bdf.a(d3aVar, d3aVar, ew4Var);
        }
        bm2 bm2Var = bm2.b;
        if (by5.a(a.get(bm2Var), context.get(bm2Var))) {
            wic wicVar = new wic(qz2Var, a);
            d03 d03Var2 = wicVar.d;
            Object c = usd.c(d03Var2, null);
            try {
                return bdf.a(wicVar, wicVar, ew4Var);
            } finally {
                usd.a(d03Var2, c);
            }
        }
        d3a d3aVar2 = new d3a(qz2Var, a);
        try {
            ohc.c(t0f.a(((yg0) ew4Var).create(d3aVar2, d3aVar2)), fjc.a);
            do {
                unsafe = cy.a;
                j = wr3.f;
                int intVolatile = unsafe.getIntVolatile(d3aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = upd.a(d3aVar2.v());
                        if (a2 instanceof js2) {
                            throw ((js2) a2).a;
                        }
                        return a2;
                    }
                    irb.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(d3aVar2, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            d3aVar2.resumeWith(new xm9(th));
            throw th;
        }
    }
}
