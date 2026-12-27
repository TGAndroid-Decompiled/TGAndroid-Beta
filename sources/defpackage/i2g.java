package defpackage;

import sun.misc.Unsafe;
public abstract class i2g {
    public static yj3 a(k23 k23Var, k15 k15Var) {
        ?? b2Var = new b2(lmg.b(k23Var, p94.a), true);
        b2Var.R(n23.a, b2Var, k15Var);
        return b2Var;
    }

    public static w9b b(k23 k23Var, k15 k15Var) {
        ?? b2Var = new b2(lmg.b(k23Var, p94.a), true);
        b2Var.R(n23.a, b2Var, k15Var);
        return b2Var;
    }

    public static final Object c(c23 c23Var, k15 k15Var, p13 p13Var) {
        c23 a;
        Unsafe unsafe;
        long j;
        c23 context = p13Var.getContext();
        if (!((Boolean) c23Var.fold(Boolean.FALSE, new ir2((byte) 2))).booleanValue()) {
            a = context.plus(c23Var);
        } else {
            a = lmg.a(context, c23Var, false);
        }
        xyg.a(a);
        if (a == context) {
            fca fcaVar = new fca(p13Var, a);
            return iah.a(fcaVar, fcaVar, k15Var);
        }
        sr5 sr5Var = sr5.a;
        if (i46.a(a.get(sr5Var), context.get(sr5Var))) {
            ide ideVar = new ide(p13Var, a);
            c23 c23Var2 = ideVar.d;
            Object c = opf.c(c23Var2, null);
            try {
                return iah.a(ideVar, ideVar, k15Var);
            } finally {
                opf.a(c23Var2, c);
            }
        }
        fca fcaVar2 = new fca(p13Var, a);
        try {
            ace.c(uxg.a(((hi0) k15Var).create(fcaVar2, fcaVar2)), rde.a);
            do {
                unsafe = cz.a;
                j = pv3.f;
                int intVolatile = unsafe.getIntVolatile(fcaVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = mmf.a(fcaVar2.v());
                        if (a2 instanceof ju2) {
                            throw ((ju2) a2).a;
                        }
                        return a2;
                    }
                    dld.b("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(fcaVar2, j, 0, 1));
            return l23.a;
        } catch (Throwable th) {
            fcaVar2.resumeWith(new ov9(th));
            throw th;
        }
    }
}
