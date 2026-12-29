package defpackage;

import sun.misc.Unsafe;
public abstract class uwg {
    public static eh3 a(rz2 rz2Var, lx4 lx4Var) {
        ?? b2Var = new b2(qhh.b(rz2Var, a64.a), true);
        b2Var.R(uz2.a, b2Var, lx4Var);
        return b2Var;
    }

    public static p0b b(rz2 rz2Var, lx4 lx4Var) {
        ?? b2Var = new b2(qhh.b(rz2Var, a64.a), true);
        b2Var.R(uz2.a, b2Var, lx4Var);
        return b2Var;
    }

    public static final Object c(jz2 jz2Var, lx4 lx4Var, wy2 wy2Var) {
        jz2 a;
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        if (!((Boolean) jz2Var.fold(Boolean.FALSE, new uo2((byte) 2))).booleanValue()) {
            a = context.plus(jz2Var);
        } else {
            a = qhh.a(context, jz2Var, false);
        }
        mth.a(a);
        if (a == context) {
            i4a i4aVar = new i4a(wy2Var, a);
            return x4i.a(i4aVar, i4aVar, lx4Var);
        }
        fm5 fm5Var = fm5.b;
        if (vy5.a(a.get(fm5Var), context.get(fm5Var))) {
            r7f r7fVar = new r7f(wy2Var, a);
            jz2 jz2Var2 = r7fVar.d;
            Object c = ojg.c(jz2Var2, null);
            try {
                return x4i.a(r7fVar, r7fVar, lx4Var);
            } finally {
                ojg.a(jz2Var2, c);
            }
        }
        i4a i4aVar2 = new i4a(wy2Var, a);
        try {
            k6f.c(ish.a(((oh0) lx4Var).create(i4aVar2, i4aVar2)), a8f.a);
            do {
                unsafe = ny.a;
                j = ps3.f;
                int intVolatile = unsafe.getIntVolatile(i4aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = ogg.a(i4aVar2.v());
                        if (a2 instanceof vr2) {
                            throw ((vr2) a2).a;
                        }
                        return a2;
                    }
                    rfe.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(i4aVar2, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            i4aVar2.resumeWith(new bo9(th));
            throw th;
        }
    }
}
