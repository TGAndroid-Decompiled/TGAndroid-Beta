package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class jq7 extends ida implements hq7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(jq7.class, Object.class, "owner$volatile");
    public static final long i = cy.a.objectFieldOffset(jq7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = sqd.a;

    public final boolean c() {
        if (Math.max(cy.a.getIntVolatile(this, ida.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(qz2 qz2Var) {
        boolean e = e();
        mjc mjcVar = mjc.a;
        if (!e) {
            jc1 a = j6e.a(d1f.a(qz2Var));
            try {
                a(new iq7(this, a));
                Object q = a.q();
                m03 m03Var = m03.a;
                if (q != m03Var) {
                    q = mjcVar;
                }
                if (q == m03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return mjcVar;
    }

    public final boolean e() {
        jq7 jq7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = ida.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = ida.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        jq7 jq7Var2 = this;
                        jq7Var = jq7Var2;
                        if (!unsafe2.compareAndSwapInt(jq7Var2, j2, intVolatile2, 1)) {
                            this = jq7Var;
                        }
                    } else {
                        jq7Var = this;
                        break;
                    }
                }
            } else {
                jq7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(jq7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(jq7Var, i, (Object) null);
                    return true;
                }
            }
            this = jq7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            yk9 yk9Var = sqd.a;
            if (objectVolatile != yk9Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    jq7 jq7Var = this;
                    if (unsafe2.compareAndSwapObject(jq7Var, i, objectVolatile, yk9Var)) {
                        jq7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(jq7Var, j) != objectVolatile) {
                        this = jq7Var;
                        break;
                    } else {
                        this = jq7Var;
                    }
                }
            }
        }
        prb.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + gc3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
