package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class hl7 extends v6a implements fl7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(hl7.class, Object.class, "owner$volatile");
    public static final long i = ex.a.objectFieldOffset(hl7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = mid.a;

    public final boolean c() {
        if (Math.max(ex.a.getIntVolatile(this, v6a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(ix2 ix2Var) {
        boolean e = e();
        xbc xbcVar = xbc.a;
        if (!e) {
            xa1 a = vxd.a(use.a(ix2Var));
            try {
                a(new gl7(this, a));
                Object q = a.q();
                ey2 ey2Var = ey2.a;
                if (q != ey2Var) {
                    q = xbcVar;
                }
                if (q == ey2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return xbcVar;
    }

    public final boolean e() {
        hl7 hl7Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = v6a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    long j2 = v6a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        hl7 hl7Var2 = this;
                        hl7Var = hl7Var2;
                        if (!unsafe2.compareAndSwapInt(hl7Var2, j2, intVolatile2, 1)) {
                            this = hl7Var;
                        }
                    } else {
                        hl7Var = this;
                        break;
                    }
                }
            } else {
                hl7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(hl7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(hl7Var, i, (Object) null);
                    return true;
                }
            }
            this = hl7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ex.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            px5 px5Var = mid.a;
            if (objectVolatile != px5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    hl7 hl7Var = this;
                    if (unsafe2.compareAndSwapObject(hl7Var, i, objectVolatile, px5Var)) {
                        hl7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(hl7Var, j) != objectVolatile) {
                        this = hl7Var;
                        break;
                    } else {
                        this = hl7Var;
                    }
                }
            }
        }
        wtb.i("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + u93.a(this) + "[isLocked=" + c() + ",owner=" + ex.a.getObjectVolatile(this, i) + ']';
    }
}
