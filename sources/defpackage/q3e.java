package defpackage;

import sun.misc.Unsafe;
public abstract class q3e {
    public static final wb1 a(wy2 wy2Var) {
        Unsafe unsafe;
        wb1 wb1Var;
        wb1 wb1Var2;
        if (!(wy2Var instanceof ar3)) {
            return new wb1(1, wy2Var);
        }
        ar3 ar3Var = (ar3) wy2Var;
        long j = ar3.n;
        loop0: while (true) {
            unsafe = rx.a;
            Object objectVolatile = unsafe.getObjectVolatile(ar3Var, j);
            wb1Var = null;
            ct8 ct8Var = gfc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ar3Var, j, ct8Var);
                wb1Var2 = null;
                break;
            } else if (objectVolatile instanceof wb1) {
                do {
                    unsafe = rx.a;
                    if (unsafe.compareAndSwapObject(ar3Var, ar3.n, objectVolatile, ct8Var)) {
                        wb1Var2 = (wb1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ar3Var, j) == objectVolatile);
            } else if (objectVolatile != ct8Var && !(objectVolatile instanceof Throwable)) {
                ea5.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (wb1Var2 != null) {
            long j2 = wb1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(wb1Var2, j2);
            if ((objectVolatile2 instanceof nr2) && ((nr2) objectVolatile2).d != null) {
                wb1Var2.n();
            } else {
                unsafe.putIntVolatile(wb1Var2, wb1.f, 536870911);
                unsafe.putObjectVolatile(wb1Var2, j2, i9.a);
                wb1Var = wb1Var2;
            }
            if (wb1Var != null) {
                return wb1Var;
            }
        }
        return new wb1(2, wy2Var);
    }
}
