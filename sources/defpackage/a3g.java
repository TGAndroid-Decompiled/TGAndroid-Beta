package defpackage;

import sun.misc.Unsafe;
public abstract class a3g {
    public static final td1 a(p13 p13Var) {
        Unsafe unsafe;
        td1 td1Var;
        td1 td1Var2;
        if (!(p13Var instanceof ov3)) {
            return new td1(1, p13Var);
        }
        ov3 ov3Var = (ov3) p13Var;
        long j = ov3.n;
        loop0: while (true) {
            unsafe = cz.a;
            Object objectVolatile = unsafe.getObjectVolatile(ov3Var, j);
            td1Var = null;
            dy2 dy2Var = ace.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ov3Var, j, dy2Var);
                td1Var2 = null;
                break;
            } else if (objectVolatile instanceof td1) {
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(ov3Var, ov3.n, objectVolatile, dy2Var)) {
                        td1Var2 = (td1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ov3Var, j) == objectVolatile);
            } else if (objectVolatile != dy2Var && !(objectVolatile instanceof Throwable)) {
                ye5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (td1Var2 != null) {
            long j2 = td1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(td1Var2, j2);
            if ((objectVolatile2 instanceof hu2) && ((hu2) objectVolatile2).d != null) {
                td1Var2.n();
            } else {
                unsafe.putIntVolatile(td1Var2, td1.f, 536870911);
                unsafe.putObjectVolatile(td1Var2, j2, k9.a);
                td1Var = td1Var2;
            }
            if (td1Var != null) {
                return td1Var;
            }
        }
        return new td1(2, p13Var);
    }
}
