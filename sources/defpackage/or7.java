package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public final class or7 extends hfa implements mr7 {
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(or7.class, Object.class, "owner$volatile");
    public static final long i = cy.a.objectFieldOffset(or7.class.getDeclaredField("owner$volatile"));
    private volatile Object owner$volatile = cud.a;

    public final boolean c() {
        if (Math.max(cy.a.getIntVolatile(this, hfa.e), 0) != 0) {
            return false;
        }
        return true;
    }

    public final Object d(nz2 nz2Var) {
        boolean e = e();
        emc emcVar = emc.a;
        if (!e) {
            gc1 a = o9e.a(l4f.a(nz2Var));
            try {
                a(new nr7(this, a));
                Object q = a.q();
                j03 j03Var = j03.a;
                if (q != j03Var) {
                    q = emcVar;
                }
                if (q == j03Var) {
                    return q;
                }
            } catch (Throwable th) {
                a.z();
                throw th;
            }
        }
        return emcVar;
    }

    public final boolean e() {
        or7 or7Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = hfa.e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > 1) {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    long j2 = hfa.e;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    if (intVolatile2 > 1) {
                        or7 or7Var2 = this;
                        or7Var = or7Var2;
                        if (!unsafe2.compareAndSwapInt(or7Var2, j2, intVolatile2, 1)) {
                            this = or7Var;
                        }
                    } else {
                        or7Var = this;
                        break;
                    }
                }
            } else {
                or7Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(or7Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(or7Var, i, (Object) null);
                    return true;
                }
            }
            this = or7Var;
        }
    }

    public final void f(Object obj) {
        while (this.c()) {
            Unsafe unsafe = cy.a;
            long j = i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            kf3 kf3Var = cud.a;
            if (objectVolatile != kf3Var) {
                if (objectVolatile != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + objectVolatile + ", but " + obj + " is expected").toString());
                }
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    or7 or7Var = this;
                    if (unsafe2.compareAndSwapObject(or7Var, i, objectVolatile, kf3Var)) {
                        or7Var.b();
                        return;
                    } else if (unsafe2.getObjectVolatile(or7Var, j) != objectVolatile) {
                        this = or7Var;
                        break;
                    } else {
                        this = or7Var;
                    }
                }
            }
        }
        cub.b("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + bc3.a(this) + "[isLocked=" + c() + ",owner=" + cy.a.getObjectVolatile(this, i) + ']';
    }
}
