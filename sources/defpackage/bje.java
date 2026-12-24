package defpackage;

import sun.misc.Unsafe;
public abstract class bje {
    public static hk3 a(s23 s23Var, q15 q15Var) {
        ?? b2Var = new b2(z2f.b(s23Var, v94.a), true);
        b2Var.R(v23.a, b2Var, q15Var);
        return b2Var;
    }

    public static dab b(s23 s23Var, q15 q15Var) {
        ?? b2Var = new b2(z2f.b(s23Var, v94.a), true);
        b2Var.R(v23.a, b2Var, q15Var);
        return b2Var;
    }

    public static final Object c(k23 k23Var, q15 q15Var, x13 x13Var) {
        k23 a;
        Unsafe unsafe;
        long j;
        k23 context = x13Var.getContext();
        if (!((Boolean) k23Var.fold(Boolean.FALSE, new qr2((byte) 2))).booleanValue()) {
            a = context.plus(k23Var);
        } else {
            a = z2f.a(context, k23Var, false);
        }
        qff.a(a);
        if (a == context) {
            nca ncaVar = new nca(x13Var, a);
            return vqf.a(ncaVar, ncaVar, q15Var);
        }
        bs5 bs5Var = bs5.a;
        if (q46.a(a.get(bs5Var), context.get(bs5Var))) {
            euc eucVar = new euc(x13Var, a);
            k23 k23Var2 = eucVar.d;
            Object c = g6e.c(k23Var2, null);
            try {
                return vqf.a(eucVar, eucVar, q15Var);
            } finally {
                g6e.a(k23Var2, c);
            }
        }
        nca ncaVar2 = new nca(x13Var, a);
        try {
            we8.b(jef.a(((ki0) q15Var).create(ncaVar2, ncaVar2)), nuc.a);
            do {
                unsafe = ez.a;
                j = vv3.f;
                int intVolatile = unsafe.getIntVolatile(ncaVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = e3e.a(ncaVar2.v());
                        if (a2 instanceof ru2) {
                            throw ((ru2) a2).a;
                        }
                        return a2;
                    }
                    w5c.h("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(ncaVar2, j, 0, 1));
            return t23.a;
        } catch (Throwable th) {
            ncaVar2.resumeWith(new tv9(th));
            throw th;
        }
    }
}
