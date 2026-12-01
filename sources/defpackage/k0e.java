package defpackage;

import sun.misc.Unsafe;
public abstract class k0e {
    public static ze3 a(yy2 yy2Var, gu4 gu4Var) {
        ?? c2Var = new c2(qje.b(yy2Var, c44.a), true);
        c2Var.R(bz2.a, c2Var, gu4Var);
        return c2Var;
    }

    public static tva b(yy2 yy2Var, gu4 gu4Var) {
        ?? c2Var = new c2(qje.b(yy2Var, c44.a), true);
        c2Var.R(bz2.a, c2Var, gu4Var);
        return c2Var;
    }

    public static final Object c(qy2 qy2Var, gu4 gu4Var, dy2 dy2Var) {
        qy2 a;
        Unsafe unsafe;
        long j;
        qy2 context = dy2Var.getContext();
        if (!((Boolean) qy2Var.fold(Boolean.FALSE, new ao2((byte) 2))).booleanValue()) {
            a = context.plus(qy2Var);
        } else {
            a = qje.a(context, qy2Var, false);
        }
        fwe.a(a);
        if (a == context) {
            dz9 dz9Var = new dz9(dy2Var, a);
            return w7f.a(dz9Var, dz9Var, gu4Var);
        }
        tk2 tk2Var = tk2.b;
        if (uu5.a(a.get(tk2Var), context.get(tk2Var))) {
            dec decVar = new dec(dy2Var, a);
            qy2 qy2Var2 = decVar.d;
            Object c = xnd.c(qy2Var2, null);
            try {
                return w7f.a(decVar, decVar, gu4Var);
            } finally {
                xnd.a(qy2Var2, c);
            }
        }
        dz9 dz9Var2 = new dz9(dy2Var, a);
        try {
            wcc.c(tve.a(((ag0) gu4Var).create(dz9Var2, dz9Var2)), lec.a);
            do {
                unsafe = dx.a;
                j = fq3.f;
                int intVolatile = unsafe.getIntVolatile(dz9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = wkd.a(dz9Var2.v());
                        if (a2 instanceof br2) {
                            throw ((br2) a2).a;
                        }
                        return a2;
                    }
                    rmb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(dz9Var2, j, 0, 1));
            return zy2.a;
        } catch (Throwable th) {
            dz9Var2.resumeWith(new bj9(th));
            throw th;
        }
    }
}
