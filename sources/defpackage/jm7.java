package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class jm7 extends c8a implements hm7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(jm7.class, Object.class, "owner$volatile");
    public static final long i = ex.a.objectFieldOffset(jm7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = gkd.a;

    public final boolean c() {
        if (Math.max(ex.a.getIntVolatile(this, c8a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(kx2 kx2Var) {
        boolean e = e();
        edc edcVar = edc.a;
        if (!e) {
            xa1 a = szd.a(pue.a(kx2Var));
            try {
                a(new im7(this, a));
                Object q = a.q();
                gy2 gy2Var = gy2.a;
                if (q != gy2Var) {
                    q = edcVar;
                }
                if (q == gy2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return edcVar;
    }

    public final boolean e() {
        jm7 jm7Var;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = c8a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    long j2 = c8a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        jm7 jm7Var2 = this;
                        jm7Var = jm7Var2;
                        if (!unsafe2.compareAndSwapInt(jm7Var2, j2, intVolatile2, 1)) {
                            this = jm7Var;
                        }
                    } else {
                        jm7Var = this;
                        break;
                    }
                }
            } else {
                jm7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(jm7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(jm7Var, i, (Object) null);
                    return true;
                }
            }
            this = jm7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ex.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            sy5 sy5Var = gkd.a;
            if (objectVolatile != sy5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    jm7 jm7Var = this;
                    if (unsafe2.compareAndSwapObject(jm7Var, i, objectVolatile, sy5Var)) {
                        jm7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(jm7Var, j) != objectVolatile) {
                        this = jm7Var;
                        break;
                    } else {
                        this = jm7Var;
                    }
                }
            }
        }
        llb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + x93.a(this) + "[isLocked=" + c() + ",owner=" + ex.a.getObjectVolatile(this, i) + ']';
    }
}
