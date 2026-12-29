package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class tr7 extends hea implements rr7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(tr7.class, Object.class, "owner$volatile");
    public static final long i = ny.a.objectFieldOffset(tr7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = ehg.c;

    public final boolean c() {
        if (Math.max(ny.a.getIntVolatile(this, hea.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(wy2 wy2Var) {
        boolean e = e();
        a8f a8fVar = a8f.a;
        if (!e) {
            mc1 a = pxg.a(ish.a(wy2Var));
            try {
                a(new sr7(this, a));
                Object q = a.q();
                sz2 sz2Var = sz2.a;
                if (q != sz2Var) {
                    q = a8fVar;
                }
                if (q == sz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return a8fVar;
    }

    public final boolean e() {
        tr7 tr7Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = hea.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    long j2 = hea.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        tr7 tr7Var2 = this;
                        tr7Var = tr7Var2;
                        if (!unsafe2.compareAndSwapInt(tr7Var2, j2, intVolatile2, 1)) {
                            this = tr7Var;
                        }
                    } else {
                        tr7Var = this;
                        break;
                    }
                }
            } else {
                tr7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(tr7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(tr7Var, i, (Object) null);
                    return true;
                }
            }
            this = tr7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ny.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            mv2 mv2Var = ehg.c;
            if (objectVolatile != mv2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    tr7 tr7Var = this;
                    if (unsafe2.compareAndSwapObject(tr7Var, i, objectVolatile, mv2Var)) {
                        tr7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(tr7Var, j) != objectVolatile) {
                        this = tr7Var;
                        break;
                    } else {
                        this = tr7Var;
                    }
                }
            }
        }
        rfe.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + mb3.a(this) + "[isLocked=" + c() + ",owner=" + ny.a.getObjectVolatile(this, i) + ']';
    }
}
