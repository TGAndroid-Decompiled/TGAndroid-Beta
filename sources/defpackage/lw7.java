package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class lw7 extends gla implements jw7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(lw7.class, Object.class, "owner$volatile");
    public static final long i = ey.a.objectFieldOffset(lw7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = f1e.a;

    public final boolean c() {
        if (Math.max(ey.a.getIntVolatile(this, gla.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(v03 v03Var) {
        boolean e = e();
        fsc fscVar = fsc.a;
        if (!e) {
            ad1 a = dhe.a(wbf.a(v03Var));
            try {
                a(new kw7(this, a));
                Object q = a.q();
                r13 r13Var = r13.a;
                if (q != r13Var) {
                    q = fscVar;
                }
                if (q == r13Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return fscVar;
    }

    public final boolean e() {
        lw7 lw7Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = gla.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    long j2 = gla.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        lw7 lw7Var2 = this;
                        lw7Var = lw7Var2;
                        if (!unsafe2.compareAndSwapInt(lw7Var2, j2, intVolatile2, 1)) {
                            this = lw7Var;
                        }
                    } else {
                        lw7Var = this;
                        break;
                    }
                }
            } else {
                lw7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(lw7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(lw7Var, i, (Object) null);
                    return true;
                }
            }
            this = lw7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ey.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            cv3 cv3Var = f1e.a;
            if (objectVolatile != cv3Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    lw7 lw7Var = this;
                    if (unsafe2.compareAndSwapObject(lw7Var, i, objectVolatile, cv3Var)) {
                        lw7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(lw7Var, j) != objectVolatile) {
                        this = lw7Var;
                        break;
                    } else {
                        this = lw7Var;
                    }
                }
            }
        }
        wzb.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + md3.a(this) + "[isLocked=" + c() + ",owner=" + ey.a.getObjectVolatile(this, i) + ']';
    }
}
