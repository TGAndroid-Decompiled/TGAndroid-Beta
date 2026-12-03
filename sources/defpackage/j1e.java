package defpackage;

import sun.misc.Unsafe;
public abstract class j1e {
    public static tf3 a(sz2 sz2Var, bv4 bv4Var) {
        ?? c2Var = new c2(oke.b(sz2Var, y44.a), true);
        c2Var.R(vz2.a, c2Var, bv4Var);
        return c2Var;
    }

    public static mwa b(sz2 sz2Var, bv4 bv4Var) {
        ?? c2Var = new c2(oke.b(sz2Var, y44.a), true);
        c2Var.R(vz2.a, c2Var, bv4Var);
        return c2Var;
    }

    public static final Object c(kz2 kz2Var, bv4 bv4Var, xy2 xy2Var) {
        kz2 a;
        Unsafe unsafe;
        long j;
        kz2 context = xy2Var.getContext();
        if (!((Boolean) kz2Var.fold(Boolean.FALSE, new oo2((byte) 2))).booleanValue()) {
            a = context.plus(kz2Var);
        } else {
            a = oke.a(context, kz2Var, false);
        }
        cxe.a(a);
        if (a == context) {
            tz9 tz9Var = new tz9(xy2Var, a);
            return v8f.a(tz9Var, tz9Var, bv4Var);
        }
        hl2 hl2Var = hl2.b;
        if (qv5.a(a.get(hl2Var), context.get(hl2Var))) {
            yec yecVar = new yec(xy2Var, a);
            kz2 kz2Var2 = yecVar.d;
            Object c = wod.c(kz2Var2, null);
            try {
                return v8f.a(yecVar, yecVar, bv4Var);
            } finally {
                wod.a(kz2Var2, c);
            }
        }
        tz9 tz9Var2 = new tz9(xy2Var, a);
        try {
            rdc.c(qwe.a(((og0) bv4Var).create(tz9Var2, tz9Var2)), gfc.a);
            do {
                unsafe = rx.a;
                j = br3.f;
                int intVolatile = unsafe.getIntVolatile(tz9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = vld.a(tz9Var2.v());
                        if (a2 instanceof pr2) {
                            throw ((pr2) a2).a;
                        }
                        return a2;
                    }
                    knb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(tz9Var2, j, 0, 1));
            return tz2.a;
        } catch (Throwable th) {
            tz9Var2.resumeWith(new rj9(th));
            throw th;
        }
    }
}
