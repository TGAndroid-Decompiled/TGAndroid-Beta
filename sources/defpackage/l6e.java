package defpackage;

import sun.misc.Unsafe;
public abstract class l6e {
    public static final jc1 a(qz2 qz2Var) {
        Unsafe unsafe;
        jc1 jc1Var;
        jc1 jc1Var2;
        if (!(qz2Var instanceof yr3)) {
            return new jc1(1, qz2Var);
        }
        yr3 yr3Var = (yr3) qz2Var;
        long j = yr3.n;
        loop0: while (true) {
            unsafe = cy.a;
            Object objectVolatile = unsafe.getObjectVolatile(yr3Var, j);
            jc1Var = null;
            zk9 zk9Var = xhc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(yr3Var, j, zk9Var);
                jc1Var2 = null;
                break;
            } else if (objectVolatile instanceof jc1) {
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(yr3Var, yr3.n, objectVolatile, zk9Var)) {
                        jc1Var2 = (jc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(yr3Var, j) == objectVolatile);
            } else if (objectVolatile != zk9Var && !(objectVolatile instanceof Throwable)) {
                h95.j(objectVolatile, "Inconsistent state ");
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
