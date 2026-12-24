package defpackage;

import sun.misc.Unsafe;
public abstract class o9e {
    public static final gc1 a(nz2 nz2Var) {
        Unsafe unsafe;
        gc1 gc1Var;
        gc1 gc1Var2;
        if (!(nz2Var instanceof bs3)) {
            return new gc1(1, nz2Var);
        }
        bs3 bs3Var = (bs3) nz2Var;
        long j = bs3.n;
        loop0: while (true) {
            unsafe = cy.a;
            Object objectVolatile = unsafe.getObjectVolatile(bs3Var, j);
            gc1Var = null;
            kf3 kf3Var = k88.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(bs3Var, j, kf3Var);
                gc1Var2 = null;
                break;
            } else if (objectVolatile instanceof gc1) {
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(bs3Var, bs3.n, objectVolatile, kf3Var)) {
                        gc1Var2 = (gc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(bs3Var, j) == objectVolatile);
            } else if (objectVolatile != kf3Var && !(objectVolatile instanceof Throwable)) {
                ad5.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (gc1Var2 != null) {
            long j2 = gc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(gc1Var2, j2);
            if ((objectVolatile2 instanceof fs2) && ((fs2) objectVolatile2).d != null) {
                gc1Var2.n();
            } else {
                unsafe.putIntVolatile(gc1Var2, gc1.f, 536870911);
                unsafe.putObjectVolatile(gc1Var2, j2, k9.a);
                gc1Var = gc1Var2;
            }
            if (gc1Var != null) {
                return gc1Var;
            }
        }
        return new gc1(2, nz2Var);
    }
}
