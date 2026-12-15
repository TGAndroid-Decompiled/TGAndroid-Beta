package defpackage;

import sun.misc.Unsafe;
public abstract class j6e {
    public static final jc1 a(qz2 qz2Var) {
        Unsafe unsafe;
        jc1 jc1Var;
        jc1 jc1Var2;
        if (!(qz2Var instanceof xr3)) {
            return new jc1(1, qz2Var);
        }
        xr3 xr3Var = (xr3) qz2Var;
        long j = xr3.n;
        loop0: while (true) {
            unsafe = cy.a;
            Object objectVolatile = unsafe.getObjectVolatile(xr3Var, j);
            jc1Var = null;
            yk9 yk9Var = vhc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(xr3Var, j, yk9Var);
                jc1Var2 = null;
                break;
            } else if (objectVolatile instanceof jc1) {
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(xr3Var, xr3.n, objectVolatile, yk9Var)) {
                        jc1Var2 = (jc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(xr3Var, j) == objectVolatile);
            } else if (objectVolatile != yk9Var && !(objectVolatile instanceof Throwable)) {
                g95.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (jc1Var2 != null) {
            long j2 = jc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(jc1Var2, j2);
            if ((objectVolatile2 instanceof hs2) && ((hs2) objectVolatile2).d != null) {
                jc1Var2.n();
            } else {
                unsafe.putIntVolatile(jc1Var2, jc1.f, 536870911);
                unsafe.putObjectVolatile(jc1Var2, j2, k9.a);
                jc1Var = jc1Var2;
            }
            if (jc1Var != null) {
                return jc1Var;
            }
        }
        return new jc1(2, qz2Var);
    }
}
