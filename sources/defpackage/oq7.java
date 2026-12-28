package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class oq7 extends nca implements mq7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(oq7.class, Object.class, "owner$volatile");
    public static final long i = ny.a.objectFieldOffset(oq7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = zdg.a;

    public final boolean c() {
        if (Math.max(ny.a.getIntVolatile(this, nca.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(uy2 uy2Var) {
        boolean e = e();
        j4f j4fVar = j4f.a;
        if (!e) {
            lc1 a = ztg.a(dph.a(uy2Var));
            try {
                a(new nq7(this, a));
                Object q = a.q();
                qz2 qz2Var = qz2.a;
                if (q != qz2Var) {
                    q = j4fVar;
                }
                if (q == qz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return j4fVar;
    }

    public final boolean e() {
        oq7 oq7Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = nca.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    long j2 = nca.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        oq7 oq7Var2 = this;
                        oq7Var = oq7Var2;
                        if (!unsafe2.compareAndSwapInt(oq7Var2, j2, intVolatile2, 1)) {
                            this = oq7Var;
                        }
                    } else {
                        oq7Var = this;
                        break;
                    }
                }
            } else {
                oq7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(oq7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(oq7Var, i, (Object) null);
                    return true;
                }
            }
            this = oq7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = ny.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            lv2 lv2Var = zdg.a;
            if (objectVolatile != lv2Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    oq7 oq7Var = this;
                    if (unsafe2.compareAndSwapObject(oq7Var, i, objectVolatile, lv2Var)) {
                        oq7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(oq7Var, j) != objectVolatile) {
                        this = oq7Var;
                        break;
                    } else {
                        this = oq7Var;
                    }
                }
            }
        }
        vce.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + lb3.a(this) + "[isLocked=" + c() + ",owner=" + ny.a.getObjectVolatile(this, i) + ']';
    }
}
