package defpackage;

import sun.misc.Unsafe;
public abstract class dhe {
    public static final ad1 a(v03 v03Var) {
        Unsafe unsafe;
        ad1 ad1Var;
        ad1 ad1Var2;
        if (!(v03Var instanceof nu3)) {
            return new ad1(1, v03Var);
        }
        nu3 nu3Var = (nu3) v03Var;
        long j = nu3.n;
        loop0: while (true) {
            unsafe = ey.a;
            Object objectVolatile = unsafe.getObjectVolatile(nu3Var, j);
            ad1Var = null;
            cv3 cv3Var = hd8.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(nu3Var, j, cv3Var);
                ad1Var2 = null;
                break;
            } else if (objectVolatile instanceof ad1) {
                do {
                    unsafe = ey.a;
                    if (unsafe.compareAndSwapObject(nu3Var, nu3.n, objectVolatile, cv3Var)) {
                        ad1Var2 = (ad1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(nu3Var, j) == objectVolatile);
            } else if (objectVolatile != cv3Var && !(objectVolatile instanceof Throwable)) {
                wd5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (ad1Var2 != null) {
            long j2 = ad1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(ad1Var2, j2);
            if ((objectVolatile2 instanceof mt2) && ((mt2) objectVolatile2).d != null) {
                ad1Var2.n();
            } else {
                unsafe.putIntVolatile(ad1Var2, ad1.f, 536870911);
                unsafe.putObjectVolatile(ad1Var2, j2, k9.a);
                ad1Var = ad1Var2;
            }
            if (ad1Var != null) {
                return ad1Var;
            }
        }
        return new ad1(2, v03Var);
    }
}
