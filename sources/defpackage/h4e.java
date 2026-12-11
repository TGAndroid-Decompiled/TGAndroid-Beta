package defpackage;

import sun.misc.Unsafe;
public abstract class h4e {
    public static final gc1 a(dz2 dz2Var) {
        Unsafe unsafe;
        gc1 gc1Var;
        gc1 gc1Var2;
        if (!(dz2Var instanceof hr3)) {
            return new gc1(1, dz2Var);
        }
        hr3 hr3Var = (hr3) dz2Var;
        long j = hr3.n;
        loop0: while (true) {
            unsafe = ay.a;
            Object objectVolatile = unsafe.getObjectVolatile(hr3Var, j);
            gc1Var = null;
            qv2 qv2Var = vfc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(hr3Var, j, qv2Var);
                gc1Var2 = null;
                break;
            } else if (objectVolatile instanceof gc1) {
                do {
                    unsafe = ay.a;
                    if (unsafe.compareAndSwapObject(hr3Var, hr3.n, objectVolatile, qv2Var)) {
                        gc1Var2 = (gc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(hr3Var, j) == objectVolatile);
            } else if (objectVolatile != qv2Var && !(objectVolatile instanceof Throwable)) {
                pb5.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (gc1Var2 != null) {
            long j2 = gc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(gc1Var2, j2);
            if ((objectVolatile2 instanceof vr2) && ((vr2) objectVolatile2).d != null) {
                gc1Var2.n();
            } else {
                unsafe.putIntVolatile(gc1Var2, gc1.f, 536870911);
                unsafe.putObjectVolatile(gc1Var2, j2, j9.a);
                gc1Var = gc1Var2;
            }
            if (gc1Var != null) {
                return gc1Var;
            }
        }
        return new gc1(2, dz2Var);
    }
}
