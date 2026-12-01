package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class jn7 extends f9a implements hn7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(jn7.class, Object.class, "owner$volatile");
    public static final long i = dx.a.objectFieldOffset(jn7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = jld.a;

    public final boolean c() {
        if (Math.max(dx.a.getIntVolatile(this, f9a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(dy2 dy2Var) {
        boolean e = e();
        jec jecVar = jec.a;
        if (!e) {
            jb1 a = a1e.a(sve.a(dy2Var));
            try {
                a(new in7(this, a));
                Object q = a.q();
                zy2 zy2Var = zy2.a;
                if (q != zy2Var) {
                    q = jecVar;
                }
                if (q == zy2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return jecVar;
    }

    public final boolean e() {
        jn7 jn7Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f9a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    long j2 = f9a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        jn7 jn7Var2 = this;
                        jn7Var = jn7Var2;
                        if (!unsafe2.compareAndSwapInt(jn7Var2, j2, intVolatile2, 1)) {
                            this = jn7Var;
                        }
                    } else {
                        jn7Var = this;
                        break;
                    }
                }
            } else {
                jn7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(jn7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(jn7Var, i, (Object) null);
                    return true;
                }
            }
            this = jn7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = dx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            yd3 yd3Var = jld.a;
            if (objectVolatile != yd3Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    jn7 jn7Var = this;
                    if (unsafe2.compareAndSwapObject(jn7Var, i, objectVolatile, yd3Var)) {
                        jn7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(jn7Var, j) != objectVolatile) {
                        this = jn7Var;
                        break;
                    } else {
                        this = jn7Var;
                    }
                }
            }
        }
        qmb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + ra3.a(this) + "[isLocked=" + c() + ",owner=" + dx.a.getObjectVolatile(this, i) + ']';
    }
}
