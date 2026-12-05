package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class ko7 extends dba implements io7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ko7.class, Object.class, "owner$volatile");
    public static final long i = rx.a.objectFieldOffset(ko7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = znd.a;

    public final boolean c() {
        if (Math.max(rx.a.getIntVolatile(this, dba.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(wy2 wy2Var) {
        boolean e = e();
        vgc vgcVar = vgc.a;
        if (!e) {
            wb1 a = q3e.a(hye.a(wy2Var));
            try {
                a(new jo7(this, a));
                Object q = a.q();
                sz2 sz2Var = sz2.a;
                if (q != sz2Var) {
                    q = vgcVar;
                }
                if (q == sz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return vgcVar;
    }

    public final boolean e() {
        ko7 ko7Var;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = dba.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    long j2 = dba.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        ko7 ko7Var2 = this;
                        ko7Var = ko7Var2;
                        if (!unsafe2.compareAndSwapInt(ko7Var2, j2, intVolatile2, 1)) {
                            this = ko7Var;
                        }
                    } else {
                        ko7Var = this;
                        break;
                    }
                }
            } else {
                ko7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(ko7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(ko7Var, i, (Object) null);
                    return true;
                }
            }
            this = ko7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = rx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ct8 ct8Var = znd.a;
            if (objectVolatile != ct8Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    ko7 ko7Var = this;
                    if (unsafe2.compareAndSwapObject(ko7Var, i, objectVolatile, ct8Var)) {
                        ko7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(ko7Var, j) != objectVolatile) {
                        this = ko7Var;
                        break;
                    } else {
                        this = ko7Var;
                    }
                }
            }
        }
        xob.c("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + kb3.a(this) + "[isLocked=" + c() + ",owner=" + rx.a.getObjectVolatile(this, i) + ']';
    }
}
