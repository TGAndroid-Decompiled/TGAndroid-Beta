package defpackage;

import sun.misc.Unsafe;
public abstract class e3e {
    public static yf3 a(wz2 wz2Var, ov4 ov4Var) {
        ?? c2Var = new c2(jme.b(wz2Var, c54.a), true);
        c2Var.R(zz2.a, c2Var, ov4Var);
        return c2Var;
    }

    public static iya b(wz2 wz2Var, ov4 ov4Var) {
        ?? c2Var = new c2(jme.b(wz2Var, c54.a), true);
        c2Var.R(zz2.a, c2Var, ov4Var);
        return c2Var;
    }

    public static final Object c(oz2 oz2Var, ov4 ov4Var, bz2 bz2Var) {
        oz2 a;
        Unsafe unsafe;
        long j;
        oz2 context = bz2Var.getContext();
        if (!((Boolean) oz2Var.fold(Boolean.FALSE, new so2((byte) 2))).booleanValue()) {
            a = context.plus(oz2Var);
        } else {
            a = jme.a(context, oz2Var, false);
        }
        xye.a(a);
        if (a == context) {
            l1a l1aVar = new l1a(bz2Var, a);
            return uaf.a(l1aVar, l1aVar, ov4Var);
        }
        ll2 ll2Var = ll2.b;
        if (dw5.a(a.get(ll2Var), context.get(ll2Var))) {
            ugc ugcVar = new ugc(bz2Var, a);
            oz2 oz2Var2 = ugcVar.d;
            Object c = qqd.c(oz2Var2, null);
            try {
                return uaf.a(ugcVar, ugcVar, ov4Var);
            } finally {
                qqd.a(oz2Var2, c);
            }
        }
        l1a l1aVar2 = new l1a(bz2Var, a);
        try {
            nfc.c(lye.a(((tg0) ov4Var).create(l1aVar2, l1aVar2)), chc.a);
            do {
                unsafe = wx.a;
                j = gr3.f;
                int intVolatile = unsafe.getIntVolatile(l1aVar2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = qnd.a(l1aVar2.v());
                        if (a2 instanceof tr2) {
                            throw ((tr2) a2).a;
                        }
                        return a2;
                    }
                    fpb.c("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(l1aVar2, j, 0, 1));
            return xz2.a;
        } catch (Throwable th) {
            l1aVar2.resumeWith(new il9(th));
            throw th;
        }
    }
}
