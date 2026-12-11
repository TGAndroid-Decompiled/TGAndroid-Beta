package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class kp7 extends bca implements ip7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(kp7.class, Object.class, "owner$volatile");
    public static final long i = ay.a.objectFieldOffset(kp7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = qod.a;

    public final boolean c() {
        if (Math.max(ay.a.getIntVolatile(this, bca.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(dz2 dz2Var) {
        boolean e = e();
        mhc mhcVar = mhc.a;
        if (!e) {
            gc1 a = h4e.a(zye.a(dz2Var));
            try {
                a(new jp7(this, a));
                Object q = a.q();
                zz2 zz2Var = zz2.a;
                if (q != zz2Var) {
                    q = mhcVar;
                }
                if (q == zz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return mhcVar;
    }

    public final boolean e() {
        kp7 kp7Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = bca.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    long j2 = bca.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        kp7 kp7Var2 = this;
                        kp7Var = kp7Var2;
                        if (!unsafe2.compareAndSwapInt(kp7Var2, j2, intVolatile2, 1)) {
                            this = kp7Var;
                        }
                    } else {
                        kp7Var = this;
                        break;
                    }
                }
            } else {
                kp7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(kp7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(kp7Var, i, (Object) null);
                    return true;
                }
            }
            this = kp7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ay.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            qv2 qv2Var = qod.a;
            if (objectVolatile != qv2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    kp7 kp7Var = this;
                    if (unsafe2.compareAndSwapObject(kp7Var, i, objectVolatile, qv2Var)) {
                        kp7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(kp7Var, j) != objectVolatile) {
                        this = kp7Var;
                        break;
                    } else {
                        this = kp7Var;
                    }
                }
            }
        }
        xpb.d("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + sb3.a(this) + "[isLocked=" + c() + ",owner=" + ay.a.getObjectVolatile(this, i) + ']';
    }
}
