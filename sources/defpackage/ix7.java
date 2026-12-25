package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class ix7 extends xla implements gx7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(ix7.class, Object.class, "owner$volatile");
    public static final long i = ez.a.objectFieldOffset(ix7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = m2e.c;

    public final boolean c() {
        if (Math.max(ez.a.getIntVolatile(this, xla.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(v13 v13Var) {
        boolean e = e();
        etc etcVar = etc.a;
        if (!e) {
            xd1 a = lie.a(fdf.a(v13Var));
            try {
                a(new hx7(this, a));
                Object q = a.q();
                r23 r23Var = r23.a;
                if (q != r23Var) {
                    q = etcVar;
                }
                if (q == r23Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return etcVar;
    }

    public final boolean e() {
        ix7 ix7Var;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = xla.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    long j2 = xla.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        ix7 ix7Var2 = this;
                        ix7Var = ix7Var2;
                        if (!unsafe2.compareAndSwapInt(ix7Var2, j2, intVolatile2, 1)) {
                            this = ix7Var;
                        }
                    } else {
                        ix7Var = this;
                        break;
                    }
                }
            } else {
                ix7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(ix7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(ix7Var, i, (Object) null);
                    return true;
                }
            }
            this = ix7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ez.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            a36 a36Var = m2e.c;
            if (objectVolatile != a36Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    ix7 ix7Var = this;
                    if (unsafe2.compareAndSwapObject(ix7Var, i, objectVolatile, a36Var)) {
                        ix7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(ix7Var, j) != objectVolatile) {
                        this = ix7Var;
                        break;
                    } else {
                        this = ix7Var;
                    }
                }
            }
        }
        qac.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + oe3.a(this) + "[isLocked=" + c() + ",owner=" + ez.a.getObjectVolatile(this, i) + ']';
    }
}
