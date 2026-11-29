package defpackage;

import sun.misc.Unsafe;
public abstract class lyd {
    public static final xb1 a(fy2 fy2Var) {
        Unsafe unsafe;
        xb1 xb1Var;
        xb1 xb1Var2;
        if (!(fy2Var instanceof fq3)) {
            return new xb1(1, fy2Var);
        }
        fq3 fq3Var = (fq3) fy2Var;
        long j = fq3.n;
        loop0: while (true) {
            unsafe = fy.a;
            Object objectVolatile = unsafe.getObjectVolatile(fq3Var, j);
            xb1Var = null;
            ky5 ky5Var = tac.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(fq3Var, j, ky5Var);
                xb1Var2 = null;
                break;
            } else if (objectVolatile instanceof xb1) {
                do {
                    unsafe = fy.a;
                    if (unsafe.compareAndSwapObject(fq3Var, fq3.n, objectVolatile, ky5Var)) {
                        xb1Var2 = (xb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(fq3Var, j) == objectVolatile);
            } else if (objectVolatile != ky5Var && !(objectVolatile instanceof Throwable)) {
                no5.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (xb1Var2 != null) {
            long j2 = xb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(xb1Var2, j2);
            if ((objectVolatile2 instanceof cr2) && ((cr2) objectVolatile2).d != null) {
                xb1Var2.n();
            } else {
                unsafe.putIntVolatile(xb1Var2, xb1.f, 536870911);
                unsafe.putObjectVolatile(xb1Var2, j2, h9.a);
                xb1Var = xb1Var2;
            }
            if (xb1Var != null) {
                return xb1Var;
            }
        }
        return new xb1(2, fy2Var);
    }
}
