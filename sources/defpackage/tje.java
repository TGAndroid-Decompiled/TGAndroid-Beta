package defpackage;

import sun.misc.Unsafe;
public abstract class tje {
    public static final zd1 a(x13 x13Var) {
        Unsafe unsafe;
        zd1 zd1Var;
        zd1 zd1Var2;
        if (!(x13Var instanceof uv3)) {
            return new zd1(1, x13Var);
        }
        uv3 uv3Var = (uv3) x13Var;
        long j = uv3.n;
        loop0: while (true) {
            unsafe = ez.a;
            Object objectVolatile = unsafe.getObjectVolatile(uv3Var, j);
            zd1Var = null;
            e36 e36Var = we8.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(uv3Var, j, e36Var);
                zd1Var2 = null;
                break;
            } else if (objectVolatile instanceof zd1) {
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(uv3Var, uv3.n, objectVolatile, e36Var)) {
                        zd1Var2 = (zd1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(uv3Var, j) == objectVolatile);
            } else if (objectVolatile != e36Var && !(objectVolatile instanceof Throwable)) {
                ff5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (zd1Var2 != null) {
            long j2 = zd1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(zd1Var2, j2);
            if ((objectVolatile2 instanceof pu2) && ((pu2) objectVolatile2).d != null) {
                zd1Var2.n();
            } else {
                unsafe.putIntVolatile(zd1Var2, zd1.f, 536870911);
                unsafe.putObjectVolatile(zd1Var2, j2, k9.a);
                zd1Var = zd1Var2;
            }
            if (zd1Var != null) {
                return zd1Var;
            }
        }
        return new zd1(2, x13Var);
    }
}
