package defpackage;

import sun.misc.Unsafe;
public abstract class u5e {
    public static og3 a(l03 l03Var, hw4 hw4Var) {
        ?? c2Var = new c2(fpe.b(l03Var, v54.a), true);
        c2Var.R(o03.a, c2Var, hw4Var);
        return c2Var;
    }

    public static m0b b(l03 l03Var, hw4 hw4Var) {
        ?? c2Var = new c2(fpe.b(l03Var, v54.a), true);
        c2Var.R(o03.a, c2Var, hw4Var);
        return c2Var;
    }

    public static final Object c(d03 d03Var, hw4 hw4Var, qz2 qz2Var) {
        d03 a;
        Unsafe unsafe;
        long j;
        d03 context = qz2Var.getContext();
        if (!((Boolean) d03Var.fold(Boolean.FALSE, new jp2((byte) 2))).booleanValue()) {
            a = context.plus(d03Var);
        } else {
            a = fpe.a(context, d03Var, false);
        }
        u1f.a(a);
        if (a == context) {
            h3a h3aVar = new h3a(qz2Var, a);
            return ndf.a(h3aVar, h3aVar, hw4Var);
        }
        bm2 bm2Var = bm2.b;
        if (ey5.a(a.get(bm2Var), context.get(bm2Var))) {
            fjc fjcVar = new fjc(qz2Var, a);
            d03 d03Var2 = fjcVar.d;
            Object c = gtd.c(d03Var2, null);
            try {
                return ndf.a(fjcVar, fjcVar, hw4Var);
            } finally {
                gtd.a(d03Var2, c);
            }
        }
        h3a h3aVar2 = new h3a(qz2Var, a);
        try {
            xhc.c(f1f.a(((yg0) hw4Var).create(h3aVar2, h3aVar2)), ojc.a);
            do {
                unsafe = cy.a;
                j = zr3.f;
                int intVolatile = unsafe.getIntVolatile(h3aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = gqd.a(h3aVar2.v());
                        if (a2 instanceof js2) {
                            throw ((js2) a2).a;
                        }
                        return a2;
                    }
                    trb.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(h3aVar2, j, 0, 1));
            return m03.a;
        } catch (Throwable th) {
            h3aVar2.resumeWith(new bn9(th));
            throw th;
        }
    }
}
