package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class qo7 extends oba implements oo7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(qo7.class, Object.class, "owner$volatile");
    public static final long i = wx.a.objectFieldOffset(qo7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = eod.a;

    public final boolean c() {
        if (Math.max(wx.a.getIntVolatile(this, oba.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(bz2 bz2Var) {
        boolean e = e();
        chc chcVar = chc.a;
        if (!e) {
            bc1 a = v3e.a(lye.a(bz2Var));
            try {
                a(new po7(this, a));
                Object q = a.q();
                xz2 xz2Var = xz2.a;
                if (q != xz2Var) {
                    q = chcVar;
                }
                if (q == xz2Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return chcVar;
    }

    public final boolean e() {
        qo7 qo7Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = oba.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    long j2 = oba.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        qo7 qo7Var2 = this;
                        qo7Var = qo7Var2;
                        if (!unsafe2.compareAndSwapInt(qo7Var2, j2, intVolatile2, 1)) {
                            this = qo7Var;
                        }
                    } else {
                        qo7Var = this;
                        break;
                    }
                }
            } else {
                qo7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(qo7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(qo7Var, i, (Object) null);
                    return true;
                }
            }
            this = qo7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = wx.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            xu5 xu5Var = eod.a;
            if (objectVolatile != xu5Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    qo7 qo7Var = this;
                    if (unsafe2.compareAndSwapObject(qo7Var, i, objectVolatile, xu5Var)) {
                        qo7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(qo7Var, j) != objectVolatile) {
                        this = qo7Var;
                        break;
                    } else {
                        this = qo7Var;
                    }
                }
            }
        }
        fpb.c("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + pb3.a(this) + "[isLocked=" + c() + ",owner=" + wx.a.getObjectVolatile(this, i) + ']';
    }
}
