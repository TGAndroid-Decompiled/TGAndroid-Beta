package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class in7 extends c9a implements gn7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(in7.class, Object.class, "owner$volatile");
    public static final long i = dx.a.objectFieldOffset(in7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = gld.a;

    public final boolean c() {
        if (Math.max(dx.a.getIntVolatile(this, c9a.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(dy2 dy2Var) {
        boolean e = e();
        gec gecVar = gec.a;
        if (!e) {
            jb1 a = x0e.a(pve.a(dy2Var));
            try {
                a(new hn7(this, a));
                Object q = a.q();
                zy2 zy2Var = zy2.a;
                if (q != zy2Var) {
                    q = gecVar;
                }
                if (q == zy2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return gecVar;
    }

    public final boolean e() {
        in7 in7Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = c9a.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    long j2 = c9a.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        in7 in7Var2 = this;
                        in7Var = in7Var2;
                        if (!unsafe2.compareAndSwapInt(in7Var2, j2, intVolatile2, 1)) {
                            this = in7Var;
                        }
                    } else {
                        in7Var = this;
                        break;
                    }
                }
            } else {
                in7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(in7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(in7Var, i, (Object) null);
                    return true;
                }
            }
            this = in7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = dx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            yd3 yd3Var = gld.a;
            if (objectVolatile != yd3Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    in7 in7Var = this;
                    if (unsafe2.compareAndSwapObject(in7Var, i, objectVolatile, yd3Var)) {
                        in7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(in7Var, j) != objectVolatile) {
                        this = in7Var;
                        break;
                    } else {
                        this = in7Var;
                    }
                }
            }
        }
        nmb.g("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + ra3.a(this) + "[isLocked=" + c() + ",owner=" + dx.a.getObjectVolatile(this, i) + ']';
    }
}
