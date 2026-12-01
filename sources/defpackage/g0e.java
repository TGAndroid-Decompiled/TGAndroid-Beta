package defpackage;

import sun.misc.Unsafe;
public abstract class g0e {
    public static ze3 a(yy2 yy2Var, gu4 gu4Var) {
        ?? c2Var = new c2(mje.b(yy2Var, c44.a), true);
        c2Var.R(bz2.a, c2Var, gu4Var);
        return c2Var;
    }

    public static pva b(yy2 yy2Var, gu4 gu4Var) {
        ?? c2Var = new c2(mje.b(yy2Var, c44.a), true);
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
            a = mje.a(context, qy2Var, false);
        }
        bwe.a(a);
        if (a == context) {
            zy9 zy9Var = new zy9(dy2Var, a);
            return s7f.a(zy9Var, zy9Var, gu4Var);
        }
        tk2 tk2Var = tk2.b;
        if (uu5.a(a.get(tk2Var), context.get(tk2Var))) {
            ydc ydcVar = new ydc(dy2Var, a);
            qy2 qy2Var2 = ydcVar.d;
            Object c = tnd.c(qy2Var2, null);
            try {
                return s7f.a(ydcVar, ydcVar, gu4Var);
            } finally {
                tnd.a(qy2Var2, c);
            }
        }
        zy9 zy9Var2 = new zy9(dy2Var, a);
        try {
            rcc.c(pve.a(((ag0) gu4Var).create(zy9Var2, zy9Var2)), gec.a);
            do {
                unsafe = dx.a;
                j = fq3.f;
                int intVolatile = unsafe.getIntVolatile(zy9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = skd.a(zy9Var2.v());
                        if (a2 instanceof br2) {
                            throw ((br2) a2).a;
                        }
                        return a2;
                    }
                    nmb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(zy9Var2, j, 0, 1));
            return zy2.a;
        } catch (Throwable th) {
            zy9Var2.resumeWith(new yi9(th));
            throw th;
        }
    }
}
