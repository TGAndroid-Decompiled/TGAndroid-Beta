package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class gq7 extends fda implements eq7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(gq7.class, Object.class, "owner$volatile");
    public static final long i = cy.a.objectFieldOffset(gq7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = iqd.a;

    public final boolean c() {
        if (Math.max(cy.a.getIntVolatile(this, fda.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(qz2 qz2Var) {
        boolean e = e();
        fjc fjcVar = fjc.a;
        if (!e) {
            jc1 a = z5e.a(t0f.a(qz2Var));
            try {
                a(new fq7(this, a));
                Object q = a.q();
                m03 m03Var = m03.a;
                if (q != m03Var) {
                    q = fjcVar;
                }
                if (q == m03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return fjcVar;
    }

    public final boolean e() {
        gq7 gq7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = fda.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = fda.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        gq7 gq7Var2 = this;
                        gq7Var = gq7Var2;
                        if (!unsafe2.compareAndSwapInt(gq7Var2, j2, intVolatile2, 1)) {
                            this = gq7Var;
                        }
                    } else {
                        gq7Var = this;
                        break;
                    }
                }
            } else {
                gq7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(gq7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(gq7Var, i, (Object) null);
                    return true;
                }
            }
            this = gq7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            vk9 vk9Var = iqd.a;
            if (objectVolatile != vk9Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gq7 gq7Var = this;
                    if (unsafe2.compareAndSwapObject(gq7Var, i, objectVolatile, vk9Var)) {
                        gq7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(gq7Var, j) != objectVolatile) {
                        this = gq7Var;
                        break;
                    } else {
                        this = gq7Var;
                    }
                }
            }
        }
        irb.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + gc3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
