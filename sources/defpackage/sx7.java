package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class sx7 extends pma implements qx7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(sx7.class, Object.class, "owner$volatile");
    public static final long i = cz.a.objectFieldOffset(sx7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = cnf.c;

    public final boolean c() {
        if (Math.max(cz.a.getIntVolatile(this, pma.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(p13 p13Var) {
        boolean e = e();
        rde rdeVar = rde.a;
        if (!e) {
            td1 a = a3g.a(uxg.a(p13Var));
            try {
                a(new rx7(this, a));
                Object q = a.q();
                l23 l23Var = l23.a;
                if (q != l23Var) {
                    q = rdeVar;
                }
                if (q == l23Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return rdeVar;
    }

    public final boolean e() {
        sx7 sx7Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = pma.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    long j2 = pma.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        sx7 sx7Var2 = this;
                        sx7Var = sx7Var2;
                        if (!unsafe2.compareAndSwapInt(sx7Var2, j2, intVolatile2, 1)) {
                            this = sx7Var;
                        }
                    } else {
                        sx7Var = this;
                        break;
                    }
                }
            } else {
                sx7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(sx7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(sx7Var, i, (Object) null);
                    return true;
                }
            }
            this = sx7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cz.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            dy2 dy2Var = cnf.c;
            if (objectVolatile != dy2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    sx7 sx7Var = this;
                    if (unsafe2.compareAndSwapObject(sx7Var, i, objectVolatile, dy2Var)) {
                        sx7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(sx7Var, j) != objectVolatile) {
                        this = sx7Var;
                        break;
                    } else {
                        this = sx7Var;
                    }
                }
            }
        }
        dld.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + ie3.a(this) + "[isLocked=" + c() + ",owner=" + cz.a.getObjectVolatile(this, i) + ']';
    }
}
