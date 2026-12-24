package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class a84 extends v74 implements og3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(a84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(a84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(a84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public hs3 a(long j, p5c p5cVar, a03 a03Var) {
        return rd3.a.a(j, p5cVar, a03Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        long j2 = 0;
        if (j > 0) {
            if (j >= 9223372036854L) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = 1000000 * j;
            }
        }
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            w74 w74Var = new w74(this, j2 + nanoTime, gc1Var);
            q(nanoTime, w74Var);
            gc1Var.v(new bc1(w74Var, (byte) 2));
        }
    }

    @Override
    public final void d(a03 a03Var, Runnable runnable) {
        k(runnable);
    }

    @Override
    public final long i() {
        Unsafe unsafe;
        y74 y74Var;
        a84 a84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        kf3 kf3Var = csd.b;
        long j2 = r;
        if (!j()) {
            l();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                y74Var = null;
                if (objectVolatile == null) {
                    a84Var = this;
                    break;
                } else if (objectVolatile instanceof gl6) {
                    gl6 gl6Var = (gl6) objectVolatile;
                    Object d = gl6Var.d();
                    if (d != gl6.e) {
                        Runnable runnable2 = (Runnable) d;
                        a84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    gl6 c = gl6Var.c();
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        a84Var = this;
                        if (!unsafe3.compareAndSwapObject(a84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(a84Var, j2) == objectVolatile) {
                            this = a84Var;
                        }
                    }
                    this = a84Var;
                } else {
                    a84Var = this;
                    if (objectVolatile == kf3Var) {
                        break;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(a84Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(a84Var, j2) == objectVolatile);
                    this = a84Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = a84Var.e;
            if (ktVar == null || ktVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(a84Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof gl6) {
                        long longVolatile = unsafe2.getLongVolatile((gl6) objectVolatile2, gl6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == kf3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                z74 z74Var = (z74) unsafe.getObjectVolatile(a84Var, h);
                if (z74Var != null) {
                    synchronized (z74Var) {
                        y74[] y74VarArr = z74Var.a;
                        if (y74VarArr != null) {
                            y74Var = y74VarArr[0];
                        }
                    }
                    if (y74Var != null) {
                        long nanoTime = y74Var.a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void k(Runnable runnable) {
        l();
        if (m(runnable)) {
            Thread n2 = n();
            if (Thread.currentThread() != n2) {
                LockSupport.unpark(n2);
                return;
            }
            return;
        }
        qd3.w.k(runnable);
    }

    public final void l() {
        y74 y74Var;
        y74 y74Var2;
        boolean z;
        z74 z74Var = (z74) cy.a.getObjectVolatile(this, h);
        if (z74Var == null || z74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (z74Var) {
                y74[] y74VarArr = z74Var.a;
                y74Var = null;
                if (y74VarArr != null) {
                    y74Var2 = y74VarArr[0];
                } else {
                    y74Var2 = null;
                }
                if (y74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - y74Var2.a >= 0) {
                        z = m(y74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        y74Var = z74Var.d(0);
                    }
                    continue;
                }
            }
        } while (y74Var != null);
    }

    public final boolean m(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a84.m(java.lang.Runnable):boolean");
    }

    public abstract Thread n();

    public final boolean o() {
        boolean z;
        kt ktVar = this.e;
        if (ktVar != null) {
            z = ktVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = cy.a;
            z74 z74Var = (z74) unsafe.getObjectVolatile(this, h);
            if (z74Var != null && z74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof gl6) {
                    long longVolatile = unsafe.getLongVolatile((gl6) objectVolatile, gl6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == csd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void p(long j, y74 y74Var) {
        qd3.w.q(j, y74Var);
    }

    public final void q(long j, y74 y74Var) {
        a84 a84Var;
        int c;
        Unsafe unsafe;
        Thread n2;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            a84Var = this;
            c = 1;
        } else {
            z74 z74Var = (z74) unsafe2.getObjectVolatile(this, j2);
            if (z74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = cy.a;
                    a84Var = this;
                    if (unsafe.compareAndSwapObject(a84Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(a84Var, j2) != null) {
                        break;
                    }
                    this = a84Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(a84Var, j2);
                objectVolatile.getClass();
                z74Var = (z74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                a84Var = this;
            }
            c = y74Var.c(j, z74Var, a84Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    cub.b("unexpected result");
                    return;
                }
                return;
            }
            a84Var.p(j, y74Var);
            return;
        }
        z74 z74Var2 = (z74) unsafe2.getObjectVolatile(a84Var, j2);
        y74 y74Var2 = null;
        if (z74Var2 != null) {
            synchronized (z74Var2) {
                y74[] y74VarArr = z74Var2.a;
                if (y74VarArr != null) {
                    y74Var2 = y74VarArr[0];
                }
            }
        }
        if (y74Var2 == y74Var && Thread.currentThread() != (n2 = a84Var.n())) {
            LockSupport.unpark(n2);
        }
    }

    @Override
    public void shutdown() {
        kf3 kf3Var;
        Unsafe unsafe;
        y74 y74Var;
        y3c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        kf3 kf3Var2 = csd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                kf3Var = kf3Var2;
                if (objectVolatile instanceof gl6) {
                    ((gl6) objectVolatile).b();
                    break;
                } else if (objectVolatile == kf3Var) {
                    break;
                } else {
                    gl6 gl6Var = new gl6(8, true);
                    gl6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, gl6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    kf3Var2 = kf3Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    kf3Var = kf3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, kf3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        kf3Var2 = kf3Var;
                    }
                }
                kf3Var2 = kf3Var;
            }
        }
        do {
        } while (i() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            z74 z74Var = (z74) cy.a.getObjectVolatile(this, h);
            if (z74Var != null) {
                synchronized (z74Var) {
                    if (z74Var.b() > 0) {
                        y74Var = z74Var.d(0);
                    } else {
                        y74Var = null;
                    }
                }
                if (y74Var != null) {
                    p(nanoTime, y74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
