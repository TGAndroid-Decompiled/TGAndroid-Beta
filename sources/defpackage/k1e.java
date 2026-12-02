package defpackage;

import sun.misc.Unsafe;
public abstract class k1e {
    public static sf3 a(rz2 rz2Var, av4 av4Var) {
        ?? c2Var = new c2(pke.b(rz2Var, x44.a), true);
        c2Var.R(uz2.a, c2Var, av4Var);
        return c2Var;
    }

    public static mwa b(rz2 rz2Var, av4 av4Var) {
        ?? c2Var = new c2(pke.b(rz2Var, x44.a), true);
        c2Var.R(uz2.a, c2Var, av4Var);
        return c2Var;
    }

    public static final Object c(jz2 jz2Var, av4 av4Var, wy2 wy2Var) {
        jz2 a;
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        if (!((Boolean) jz2Var.fold(Boolean.FALSE, new no2((byte) 2))).booleanValue()) {
            a = context.plus(jz2Var);
        } else {
            a = pke.a(context, jz2Var, false);
        }
        dxe.a(a);
        if (a == context) {
            tz9 tz9Var = new tz9(wy2Var, a);
            return w8f.a(tz9Var, tz9Var, av4Var);
        }
        gl2 gl2Var = gl2.b;
        if (pv5.a(a.get(gl2Var), context.get(gl2Var))) {
            yec yecVar = new yec(wy2Var, a);
            jz2 jz2Var2 = yecVar.d;
            Object c = xod.c(jz2Var2, null);
            try {
                return w8f.a(yecVar, yecVar, av4Var);
            } finally {
                xod.a(jz2Var2, c);
            }
        }
        tz9 tz9Var2 = new tz9(wy2Var, a);
        try {
            rdc.c(rwe.a(((ng0) av4Var).create(tz9Var2, tz9Var2)), gfc.a);
            do {
                unsafe = qx.a;
                j = ar3.f;
                int intVolatile = unsafe.getIntVolatile(tz9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = wld.a(tz9Var2.v());
                        if (a2 instanceof or2) {
                            throw ((or2) a2).a;
                        }
                        return a2;
                    }
                    knb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(tz9Var2, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            tz9Var2.resumeWith(new rj9(th));
            throw th;
        }
    }
}
