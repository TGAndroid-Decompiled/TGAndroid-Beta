package defpackage;

import sun.misc.Unsafe;
public abstract class czd {
    public static ee3 a(fy2 fy2Var, kt4 kt4Var) {
        ?? c2Var = new c2(iie.b(fy2Var, g34.a), true);
        c2Var.R(iy2.a, c2Var, kt4Var);
        return c2Var;
    }

    public static oua b(fy2 fy2Var, kt4 kt4Var) {
        ?? c2Var = new c2(iie.b(fy2Var, g34.a), true);
        c2Var.R(iy2.a, c2Var, kt4Var);
        return c2Var;
    }

    public static final Object c(xx2 xx2Var, kt4 kt4Var, kx2 kx2Var) {
        xx2 a;
        Unsafe unsafe;
        long j;
        xx2 context = kx2Var.getContext();
        if (!((Boolean) xx2Var.fold(Boolean.FALSE, new hn2((byte) 2))).booleanValue()) {
            a = context.plus(xx2Var);
        } else {
            a = iie.a(context, xx2Var, false);
        }
        yue.a(a);
        if (a == context) {
            ay9 ay9Var = new ay9(kx2Var, a);
            return s6f.a(ay9Var, ay9Var, kt4Var);
        }
        ak2 ak2Var = ak2.b;
        if (xt5.a(a.get(ak2Var), context.get(ak2Var))) {
            wcc wccVar = new wcc(kx2Var, a);
            xx2 xx2Var2 = wccVar.d;
            Object c = smd.c(xx2Var2, null);
            try {
                return s6f.a(wccVar, wccVar, kt4Var);
            } finally {
                smd.a(xx2Var2, c);
            }
        }
        ay9 ay9Var2 = new ay9(kx2Var, a);
        try {
            pbc.c(pue.a(((qf0) kt4Var).create(ay9Var2, ay9Var2)), edc.a);
            do {
                unsafe = ex.a;
                j = mp3.f;
                int intVolatile = unsafe.getIntVolatile(ay9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = sjd.a(ay9Var2.v());
                        if (a2 instanceof iq2) {
                            throw ((iq2) a2).a;
                        }
                        return a2;
                    }
                    llb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(ay9Var2, j, 0, 1));
            return gy2.a;
        } catch (Throwable th) {
            ay9Var2.resumeWith(new xh9(th));
            throw th;
        }
    }
}
