package defpackage;

import sun.misc.Unsafe;
public abstract class pxg {
    public static final mc1 a(wy2 wy2Var) {
        Unsafe unsafe;
        mc1 mc1Var;
        mc1 mc1Var2;
        if (!(wy2Var instanceof os3)) {
            return new mc1(1, wy2Var);
        }
        os3 os3Var = (os3) wy2Var;
        long j = os3.n;
        loop0: while (true) {
            unsafe = ny.a;
            Object objectVolatile = unsafe.getObjectVolatile(os3Var, j);
            mc1Var = null;
            mv2 mv2Var = k6f.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(os3Var, j, mv2Var);
                mc1Var2 = null;
                break;
            } else if (objectVolatile instanceof mc1) {
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(os3Var, os3.n, objectVolatile, mv2Var)) {
                        mc1Var2 = (mc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(os3Var, j) == objectVolatile);
            } else if (objectVolatile != mv2Var && !(objectVolatile instanceof Throwable)) {
                wa5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (mc1Var2 != null) {
            long j2 = mc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(mc1Var2, j2);
            if ((objectVolatile2 instanceof tr2) && ((tr2) objectVolatile2).d != null) {
                mc1Var2.n();
            } else {
                unsafe.putIntVolatile(mc1Var2, mc1.f, 536870911);
                unsafe.putObjectVolatile(mc1Var2, j2, i9.a);
                mc1Var = mc1Var2;
            }
            if (mc1Var != null) {
                return mc1Var;
            }
        }
        return new mc1(2, wy2Var);
    }
}
