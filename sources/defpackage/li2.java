package defpackage;

import sun.misc.Unsafe;
public final class li2 extends fz5 {
    public final vb1 e;

    public li2(vb1 vb1Var) {
        this.e = vb1Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        pz5 j = j();
        vb1 vb1Var = this.e;
        Throwable p = vb1Var.p(j);
        if (vb1Var.w()) {
            zq3 zq3Var = (zq3) vb1Var.d;
            long j2 = zq3.n;
            loop0: while (true) {
                Object objectVolatile = qx.a.getObjectVolatile(zq3Var, j2);
                iu5 iu5Var = rdc.b;
                if (pv5.a(objectVolatile, iu5Var)) {
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(zq3Var, zq3.n, iu5Var, p)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(zq3Var, j2) == iu5Var);
                } else if (objectVolatile instanceof Throwable) {
                    return;
                } else {
                    do {
                        unsafe2 = qx.a;
                        if (unsafe2.compareAndSwapObject(zq3Var, zq3.n, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(zq3Var, j2) == objectVolatile);
                }
            }
        }
        vb1Var.m(p);
        if (!vb1Var.w()) {
            vb1Var.n();
        }
    }
}
