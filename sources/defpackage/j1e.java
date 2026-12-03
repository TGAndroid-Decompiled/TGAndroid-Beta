package defpackage;

import sun.misc.Unsafe;
public abstract class j1e {
    public static sf3 a(rz2 rz2Var, zu4 zu4Var) {
        ?? c2Var = new c2(oke.b(rz2Var, x44.a), true);
        c2Var.R(uz2.a, c2Var, zu4Var);
        return c2Var;
    }

    public static lwa b(rz2 rz2Var, zu4 zu4Var) {
        ?? c2Var = new c2(oke.b(rz2Var, x44.a), true);
        c2Var.R(uz2.a, c2Var, zu4Var);
        return c2Var;
    }

    public static final Object c(jz2 jz2Var, zu4 zu4Var, wy2 wy2Var) {
        jz2 a;
        Unsafe unsafe;
        long j;
        jz2 context = wy2Var.getContext();
        if (!((Boolean) jz2Var.fold(Boolean.FALSE, new no2((byte) 2))).booleanValue()) {
            a = context.plus(jz2Var);
        } else {
            a = oke.a(context, jz2Var, false);
        }
        cxe.a(a);
        if (a == context) {
            sz9 sz9Var = new sz9(wy2Var, a);
            return v8f.a(sz9Var, sz9Var, zu4Var);
        }
        gl2 gl2Var = gl2.b;
        if (ov5.a(a.get(gl2Var), context.get(gl2Var))) {
            xec xecVar = new xec(wy2Var, a);
            jz2 jz2Var2 = xecVar.d;
            Object c = wod.c(jz2Var2, null);
            try {
                return v8f.a(xecVar, xecVar, zu4Var);
            } finally {
                wod.a(jz2Var2, c);
            }
        }
        sz9 sz9Var2 = new sz9(wy2Var, a);
        try {
            qdc.c(qwe.a(((ng0) zu4Var).create(sz9Var2, sz9Var2)), ffc.a);
            do {
                unsafe = qx.a;
                j = ar3.f;
                int intVolatile = unsafe.getIntVolatile(sz9Var2, j);
                if (intVolatile != 0) {
                    if (intVolatile == 2) {
                        Object a2 = vld.a(sz9Var2.v());
                        if (a2 instanceof or2) {
                            throw ((or2) a2).a;
                        }
                        return a2;
                    }
                    jnb.g("Already suspended");
                    return null;
                }
            } while (!unsafe.compareAndSwapInt(sz9Var2, j, 0, 1));
            return sz2.a;
        } catch (Throwable th) {
            sz9Var2.resumeWith(new qj9(th));
            throw th;
        }
    }
}
