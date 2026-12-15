package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class mq7 extends lda implements kq7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(mq7.class, Object.class, "owner$volatile");
    public static final long i = cy.a.objectFieldOffset(mq7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = wqd.a;

    public final boolean c() {
        if (Math.max(cy.a.getIntVolatile(this, lda.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(qz2 qz2Var) {
        boolean e = e();
        qjc qjcVar = qjc.a;
        if (!e) {
            jc1 a = n6e.a(h1f.a(qz2Var));
            try {
                a(new lq7(this, a));
                Object q = a.q();
                m03 m03Var = m03.a;
                if (q != m03Var) {
                    q = qjcVar;
                }
                if (q == m03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return qjcVar;
    }

    public final boolean e() {
        mq7 mq7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = lda.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = lda.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        mq7 mq7Var2 = this;
                        mq7Var = mq7Var2;
                        if (!unsafe2.compareAndSwapInt(mq7Var2, j2, intVolatile2, 1)) {
                            this = mq7Var;
                        }
                    } else {
                        mq7Var = this;
                        break;
                    }
                }
            } else {
                mq7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(mq7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(mq7Var, i, (Object) null);
                    return true;
                }
            }
            this = mq7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            bl9 bl9Var = wqd.a;
            if (objectVolatile != bl9Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    mq7 mq7Var = this;
                    if (unsafe2.compareAndSwapObject(mq7Var, i, objectVolatile, bl9Var)) {
                        mq7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(mq7Var, j) != objectVolatile) {
                        this = mq7Var;
                        break;
                    } else {
                        this = mq7Var;
                    }
                }
            }
        }
        vrb.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + gc3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
