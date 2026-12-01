package defpackage;

import sun.misc.Unsafe;
public abstract class j0e {
    public static ze3 a(yy2 yy2Var, hu4 hu4Var) {
        ?? c2Var = new c2(pje.b(yy2Var, d44.a), true);
        c2Var.R(bz2.a, c2Var, hu4Var);
        return c2Var;
    }

    public static sva b(yy2 yy2Var, hu4 hu4Var) {
        ?? c2Var = new c2(pje.b(yy2Var, d44.a), true);
        c2Var.R(bz2.a, c2Var, hu4Var);
        return c2Var;
    }

    public static final Object c(qy2 qy2Var, hu4 hu4Var, dy2 dy2Var) {
        qy2 a;
        Unsafe unsafe;
        long j;
        qy2 context = dy2Var.getContext();
        if (!((Boolean) qy2Var.fold(Boolean.FALSE, new ao2((byte) 2))).booleanValue()) {
            a = context.plus(qy2Var);
        } else {
            a = pje.a(context, qy2Var, false);
        }
        ewe.a(a);
        if (a == context) {
            cz9 cz9Var = new cz9(dy2Var, a);
            return v7f.a(cz9Var, cz9Var, hu4Var);
        }
        tk2 tk2Var = tk2.b;
        if (vu5.a(a.get(tk2Var), context.get(tk2Var))) {
            bec becVar = new bec(dy2Var, a);
            qy2 qy2Var2 = becVar.d;
            Object c = wnd.c(qy2Var2, null);
            try {
                return v7f.a(becVar, becVar, hu4Var);
            } finally {
                wnd.a(qy2Var2, c);
            }
        }
        cz9 cz9Var2 = new cz9(dy2Var, a);
        try {
            ucc.c(sve.a(((ag0) hu4Var).create(cz9Var2, cz9Var2)), jec.a);
            do {
                unsafe = dx.a;
                j = gq3.f;
                int intVolatile = unsafe.getIntVolatile(cz9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = vkd.a(cz9Var2.v());
                        if (a2 instanceof br2) {
                            throw ((br2) a2).a;
                        }
                        return a2;
                    }
                    qmb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(cz9Var2, j, 0, 1));
            return zy2.a;
        } catch (Throwable th) {
            cz9Var2.resumeWith(new bj9(th));
            throw th;
        }
    }
}
