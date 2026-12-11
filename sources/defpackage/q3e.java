package defpackage;

import sun.misc.Unsafe;
public abstract class q3e {
    public static bg3 a(yz2 yz2Var, rv4 rv4Var) {
        ?? c2Var = new c2(ume.b(yz2Var, e54.a), true);
        c2Var.R(b03.a, c2Var, rv4Var);
        return c2Var;
    }

    public static yya b(yz2 yz2Var, rv4 rv4Var) {
        ?? c2Var = new c2(ume.b(yz2Var, e54.a), true);
        c2Var.R(b03.a, c2Var, rv4Var);
        return c2Var;
    }

    public static final Object c(qz2 qz2Var, rv4 rv4Var, dz2 dz2Var) {
        qz2 a;
        Unsafe unsafe;
        long j;
        qz2 context = dz2Var.getContext();
        if (!((Boolean) qz2Var.fold(Boolean.FALSE, new xo2((byte) 2))).booleanValue()) {
            a = context.plus(qz2Var);
        } else {
            a = ume.a(context, qz2Var, false);
        }
        nze.a(a);
        if (a == context) {
            x1a x1aVar = new x1a(dz2Var, a);
            return ibf.a(x1aVar, x1aVar, rv4Var);
        }
        pl2 pl2Var = pl2.b;
        if (fx5.a(a.get(pl2Var), context.get(pl2Var))) {
            dhc dhcVar = new dhc(dz2Var, a);
            qz2 qz2Var2 = dhcVar.d;
            Object c = crd.c(qz2Var2, null);
            try {
                return ibf.a(dhcVar, dhcVar, rv4Var);
            } finally {
                crd.a(qz2Var2, c);
            }
        }
        x1a x1aVar2 = new x1a(dz2Var, a);
        try {
            vfc.c(zye.a(((yg0) rv4Var).create(x1aVar2, x1aVar2)), mhc.a);
            do {
                unsafe = ay.a;
                j = ir3.f;
                int intVolatile = unsafe.getIntVolatile(x1aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = cod.a(x1aVar2.v());
                        if (a2 instanceof xr2) {
                            throw ((xr2) a2).a;
                        }
                        return a2;
                    }
                    xpb.d("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(x1aVar2, j, 0, 1));
            return zz2.a;
        } catch (Throwable th) {
            x1aVar2.resumeWith(new ul9(th));
            throw th;
        }
    }
}
