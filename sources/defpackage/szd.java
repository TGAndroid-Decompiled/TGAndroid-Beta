package defpackage;

import sun.misc.Unsafe;
public abstract class szd {
    public static final xa1 a(kx2 kx2Var) {
        Unsafe unsafe;
        xa1 xa1Var;
        xa1 xa1Var2;
        if (!(kx2Var instanceof lp3)) {
            return new xa1(1, kx2Var);
        }
        lp3 lp3Var = (lp3) kx2Var;
        long j = lp3.n;
        loop0: while (true) {
            unsafe = ex.a;
            Object objectVolatile = unsafe.getObjectVolatile(lp3Var, j);
            xa1Var = null;
            sy5 sy5Var = pbc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(lp3Var, j, sy5Var);
                xa1Var2 = null;
                break;
            } else if (objectVolatile instanceof xa1) {
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(lp3Var, lp3.n, objectVolatile, sy5Var)) {
                        xa1Var2 = (xa1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(lp3Var, j) == objectVolatile);
            } else if (objectVolatile != sy5Var && !(objectVolatile instanceof Throwable)) {
                d85.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (xa1Var2 != null) {
            long j2 = xa1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(xa1Var2, j2);
            if ((objectVolatile2 instanceof gq2) && ((gq2) objectVolatile2).d != null) {
                xa1Var2.n();
            } else {
                unsafe.putIntVolatile(xa1Var2, xa1.f, 536870911);
                unsafe.putObjectVolatile(xa1Var2, j2, h9.a);
                xa1Var = xa1Var2;
            }
            if (xa1Var != null) {
                return xa1Var;
            }
        }
        return new xa1(2, kx2Var);
    }
}
