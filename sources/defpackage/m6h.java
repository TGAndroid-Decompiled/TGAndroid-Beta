package defpackage;

import sun.misc.Unsafe;
public abstract class m6h {
    public static final xb1 a(hx2 hx2Var) {
        Unsafe unsafe;
        xb1 xb1Var;
        xb1 xb1Var2;
        if (!(hx2Var instanceof yq3)) {
            return new xb1(1, hx2Var);
        }
        yq3 yq3Var = (yq3) hx2Var;
        long j = yq3.n;
        loop0: while (true) {
            unsafe = jy.a;
            Object objectVolatile = unsafe.getObjectVolatile(yq3Var, j);
            xb1Var = null;
            xt2 xt2Var = pef.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(yq3Var, j, xt2Var);
                xb1Var2 = null;
                break;
            } else if (objectVolatile instanceof xb1) {
                do {
                    unsafe = jy.a;
                    if (unsafe.compareAndSwapObject(yq3Var, yq3.n, objectVolatile, xt2Var)) {
                        xb1Var2 = (xb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(yq3Var, j) == objectVolatile);
            } else if (objectVolatile != xt2Var && !(objectVolatile instanceof Throwable)) {
                c85.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (xb1Var2 != null) {
            long j2 = xb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(xb1Var2, j2);
            if ((objectVolatile2 instanceof dq2) && ((dq2) objectVolatile2).d != null) {
                xb1Var2.n();
            } else {
                unsafe.putIntVolatile(xb1Var2, xb1.f, 536870911);
                unsafe.putObjectVolatile(xb1Var2, j2, k9.a);
                xb1Var = xb1Var2;
            }
            if (xb1Var != null) {
                return xb1Var;
            }
        }
        return new xb1(2, hx2Var);
    }
}
