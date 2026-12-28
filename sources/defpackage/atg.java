package defpackage;

import sun.misc.Unsafe;
public abstract class atg {
    public static dh3 a(pz2 pz2Var, kx4 kx4Var) {
        ?? b2Var = new b2(xdh.b(pz2Var, z54.a), true);
        b2Var.R(sz2.a, b2Var, kx4Var);
        return b2Var;
    }

    public static uya b(pz2 pz2Var, kx4 kx4Var) {
        ?? b2Var = new b2(xdh.b(pz2Var, z54.a), true);
        b2Var.R(sz2.a, b2Var, kx4Var);
        return b2Var;
    }

    public static final Object c(hz2 hz2Var, kx4 kx4Var, uy2 uy2Var) {
        hz2 a;
        Unsafe unsafe;
        long j;
        hz2 context = uy2Var.getContext();
        if (!((Boolean) hz2Var.fold(Boolean.FALSE, new to2((byte) 2))).booleanValue()) {
            a = context.plus(hz2Var);
        } else {
            a = xdh.a(context, hz2Var, false);
        }
        tph.a(a);
        if (a == context) {
            n2a n2aVar = new n2a(uy2Var, a);
            return g1i.a(n2aVar, n2aVar, kx4Var);
        }
        dm5 dm5Var = dm5.b;
        if (uy5.a(a.get(dm5Var), context.get(dm5Var))) {
            a4f a4fVar = new a4f(uy2Var, a);
            hz2 hz2Var2 = a4fVar.d;
            Object c = wfg.c(hz2Var2, null);
            try {
                return g1i.a(a4fVar, a4fVar, kx4Var);
            } finally {
                wfg.a(hz2Var2, c);
            }
        }
        n2a n2aVar2 = new n2a(uy2Var, a);
        try {
            l1g.a(dph.a(((oh0) kx4Var).create(n2aVar2, n2aVar2)), j4f.a);
            do {
                unsafe = ny.a;
                j = os3.f;
                int intVolatile = unsafe.getIntVolatile(n2aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = ycg.a(n2aVar2.v());
                        if (a2 instanceof ur2) {
                            throw ((ur2) a2).a;
                        }
                        return a2;
                    }
                    vce.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(n2aVar2, j, 0, 1));
            return qz2.a;
        } catch (Throwable th) {
            n2aVar2.resumeWith(new im9(th));
            throw th;
        }
    }
}
