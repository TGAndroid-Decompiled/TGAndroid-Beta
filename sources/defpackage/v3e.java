package defpackage;

import sun.misc.Unsafe;
public abstract class v3e {
    public static final bc1 a(bz2 bz2Var) {
        Unsafe unsafe;
        bc1 bc1Var;
        bc1 bc1Var2;
        if (!(bz2Var instanceof fr3)) {
            return new bc1(1, bz2Var);
        }
        fr3 fr3Var = (fr3) bz2Var;
        long j = fr3.n;
        loop0: while (true) {
            unsafe = wx.a;
            Object objectVolatile = unsafe.getObjectVolatile(fr3Var, j);
            bc1Var = null;
            xu5 xu5Var = nfc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(fr3Var, j, xu5Var);
                bc1Var2 = null;
                break;
            } else if (objectVolatile instanceof bc1) {
                do {
                    unsafe = wx.a;
                    if (unsafe.compareAndSwapObject(fr3Var, fr3.n, objectVolatile, xu5Var)) {
                        bc1Var2 = (bc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(fr3Var, j) == objectVolatile);
            } else if (objectVolatile != xu5Var && !(objectVolatile instanceof Throwable)) {
                ka5.i(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (bc1Var2 != null) {
            long j2 = bc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(bc1Var2, j2);
            if ((objectVolatile2 instanceof rr2) && ((rr2) objectVolatile2).d != null) {
                bc1Var2.n();
            } else {
                unsafe.putIntVolatile(bc1Var2, bc1.f, 536870911);
                unsafe.putObjectVolatile(bc1Var2, j2, j9.a);
                bc1Var = bc1Var2;
            }
            if (bc1Var != null) {
                return bc1Var;
            }
        }
        return new bc1(2, bz2Var);
    }
}
