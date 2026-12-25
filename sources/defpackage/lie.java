package defpackage;

import sun.misc.Unsafe;
public abstract class lie {
    public static final xd1 a(v13 v13Var) {
        Unsafe unsafe;
        xd1 xd1Var;
        xd1 xd1Var2;
        if (!(v13Var instanceof sv3)) {
            return new xd1(1, v13Var);
        }
        sv3 sv3Var = (sv3) v13Var;
        long j = sv3.n;
        loop0: while (true) {
            unsafe = ez.a;
            Object objectVolatile = unsafe.getObjectVolatile(sv3Var, j);
            xd1Var = null;
            a36 a36Var = nrc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(sv3Var, j, a36Var);
                xd1Var2 = null;
                break;
            } else if (objectVolatile instanceof xd1) {
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(sv3Var, sv3.n, objectVolatile, a36Var)) {
                        xd1Var2 = (xd1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(sv3Var, j) == objectVolatile);
            } else if (objectVolatile != a36Var && !(objectVolatile instanceof Throwable)) {
                bf5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (xd1Var2 != null) {
            long j2 = xd1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(xd1Var2, j2);
            if ((objectVolatile2 instanceof nu2) && ((nu2) objectVolatile2).d != null) {
                xd1Var2.n();
            } else {
                unsafe.putIntVolatile(xd1Var2, xd1.f, 536870911);
                unsafe.putObjectVolatile(xd1Var2, j2, k9.a);
                xd1Var = xd1Var2;
            }
            if (xd1Var != null) {
                return xd1Var;
            }
        }
        return new xd1(2, v13Var);
    }
}
