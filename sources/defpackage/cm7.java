package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class cm7 extends c7a implements am7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(cm7.class, Object.class, "owner$volatile");
    public static final long i = fy.a.objectFieldOffset(cm7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = ajd.a;

    public final boolean c() {
        if (Math.max(fy.a.getIntVolatile(this, c7a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(fy2 fy2Var) {
        boolean e = e();
        icc iccVar = icc.a;
        if (!e) {
            xb1 a = lyd.a(hte.a(fy2Var));
            try {
                a(new bm7(this, a));
                Object q = a.q();
                bz2 bz2Var = bz2.a;
                if (q != bz2Var) {
                    q = iccVar;
                }
                if (q == bz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return iccVar;
    }

    public final boolean e() {
        cm7 cm7Var;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = c7a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    long j2 = c7a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        cm7 cm7Var2 = this;
                        cm7Var = cm7Var2;
                        if (!unsafe2.compareAndSwapInt(cm7Var2, j2, intVolatile2, 1)) {
                            this = cm7Var;
                        }
                    } else {
                        cm7Var = this;
                        break;
                    }
                }
            } else {
                cm7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(cm7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(cm7Var, i, (Object) null);
                    return true;
                }
            }
            this = cm7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = fy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ky5 ky5Var = ajd.a;
            if (objectVolatile != ky5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    cm7 cm7Var = this;
                    if (unsafe2.compareAndSwapObject(cm7Var, i, objectVolatile, ky5Var)) {
                        cm7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(cm7Var, j) != objectVolatile) {
                        this = cm7Var;
                        break;
                    } else {
                        this = cm7Var;
                    }
                }
            }
        }
        okb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + ta3.a(this) + "[isLocked=" + c() + ",owner=" + fy.a.getObjectVolatile(this, i) + ']';
    }
}
