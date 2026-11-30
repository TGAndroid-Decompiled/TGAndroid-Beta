package defpackage;

import sun.misc.Unsafe;
public abstract class cxd {
    public static be3 a(dy2 dy2Var, ft4 ft4Var) {
        ?? c2Var = new c2(d7e.b(dy2Var, d34.a), true);
        c2Var.R(gy2.a, c2Var, ft4Var);
        return c2Var;
    }

    public static gta b(dy2 dy2Var, ft4 ft4Var) {
        ?? c2Var = new c2(d7e.b(dy2Var, d34.a), true);
        c2Var.R(gy2.a, c2Var, ft4Var);
        return c2Var;
    }

    public static final Object c(vx2 vx2Var, ft4 ft4Var, ix2 ix2Var) {
        vx2 a;
        Unsafe unsafe;
        long j;
        vx2 context = ix2Var.getContext();
        if (!((Boolean) vx2Var.fold(Boolean.FALSE, new gn2((byte) 2))).booleanValue()) {
            a = context.plus(vx2Var);
        } else {
            a = d7e.a(context, vx2Var, false);
        }
        dte.a(a);
        if (a == context) {
            sw9 sw9Var = new sw9(ix2Var, a);
            return x4f.a(sw9Var, sw9Var, ft4Var);
        }
        zj2 zj2Var = zj2.b;
        if (us5.a(a.get(zj2Var), context.get(zj2Var))) {
            pbc pbcVar = new pbc(ix2Var, a);
            vx2 vx2Var2 = pbcVar.d;
            Object c = ukd.c(vx2Var2, null);
            try {
                return x4f.a(pbcVar, pbcVar, ft4Var);
            } finally {
                ukd.a(vx2Var2, c);
            }
        }
        sw9 sw9Var2 = new sw9(ix2Var, a);
        try {
            iac.c(use.a(((qf0) ft4Var).create(sw9Var2, sw9Var2)), xbc.a);
            do {
                unsafe = ex.a;
                j = jp3.f;
                int intVolatile = unsafe.getIntVolatile(sw9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = vhd.a(sw9Var2.v());
                        if (a2 instanceof hq2) {
                            throw ((hq2) a2).a;
                        }
                        return a2;
                    }
                    wtb.i("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(sw9Var2, j, 0, 1));
            return ey2.a;
        } catch (Throwable th) {
            sw9Var2.resumeWith(new qg9(th));
            throw th;
        }
    }
}
