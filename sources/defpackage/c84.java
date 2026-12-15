package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class c84 extends x74 implements rg3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(c84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(c84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(c84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public ds3 a(long j, v2c v2cVar, d03 d03Var) {
        return xd3.a.a(j, v2cVar, d03Var);
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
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
            y74 y74Var = new y74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, y74Var);
            jc1Var.v(new ec1(y74Var, (byte) 2));
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        a84 a84Var;
        c84 c84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        yk9 yk9Var = tod.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                a84Var = null;
                if (objectVolatile == null) {
                    c84Var = this;
                    break;
                } else if (objectVolatile instanceof rk6) {
                    rk6 rk6Var = (rk6) objectVolatile;
                    Object d = rk6Var.d();
                    if (d != rk6.e) {
                        Runnable runnable2 = (Runnable) d;
                        c84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    rk6 c = rk6Var.c();
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        c84Var = this;
                        if (!unsafe3.compareAndSwapObject(c84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(c84Var, j2) == objectVolatile) {
                            this = c84Var;
                        }
                    }
                    this = c84Var;
                } else {
                    c84Var = this;
                    if (objectVolatile == yk9Var) {
                        break;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(c84Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(c84Var, j2) == objectVolatile);
                    this = c84Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = c84Var.e;
            if (ktVar == null || ktVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(c84Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof rk6) {
                        long longVolatile = unsafe2.getLongVolatile((rk6) objectVolatile2, rk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yk9Var) {
                        return Long.MAX_VALUE;
                    }
                }
                b84 b84Var = (b84) unsafe.getObjectVolatile(c84Var, h);
                if (b84Var != null) {
                    synchronized (b84Var) {
                        a84[] a84VarArr = b84Var.a;
                        if (a84VarArr != null) {
                            a84Var = a84VarArr[0];
                        }
                    }
                    if (a84Var != null) {
                        long nanoTime = a84Var.a - System.nanoTime();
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

    public void j(Runnable runnable) {
        k();
        if (l(runnable)) {
            Thread m = m();
            if (Thread.currentThread() != m) {
                LockSupport.unpark(m);
                return;
            }
            return;
        }
        wd3.w.j(runnable);
    }

    public final void k() {
        a84 a84Var;
        a84 a84Var2;
        boolean z;
        b84 b84Var = (b84) cy.a.getObjectVolatile(this, h);
        if (b84Var == null || b84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (b84Var) {
                a84[] a84VarArr = b84Var.a;
                a84Var = null;
                if (a84VarArr != null) {
                    a84Var2 = a84VarArr[0];
                } else {
                    a84Var2 = null;
                }
                if (a84Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - a84Var2.a >= 0) {
                        z = l(a84Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        a84Var = b84Var.d(0);
                    }
                    continue;
                }
            }
        } while (a84Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c84.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        kt ktVar = this.e;
        if (ktVar != null) {
            z = ktVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = cy.a;
            b84 b84Var = (b84) unsafe.getObjectVolatile(this, h);
            if (b84Var != null && b84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof rk6) {
                    long longVolatile = unsafe.getLongVolatile((rk6) objectVolatile, rk6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == tod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, a84 a84Var) {
        wd3.w.p(j, a84Var);
    }

    public final void p(long j, a84 a84Var) {
        c84 c84Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            c84Var = this;
            c = 1;
        } else {
            b84 b84Var = (b84) unsafe2.getObjectVolatile(this, j2);
            if (b84Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = cy.a;
                    c84Var = this;
                    if (unsafe.compareAndSwapObject(c84Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(c84Var, j2) != null) {
                        break;
                    }
                    this = c84Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(c84Var, j2);
                objectVolatile.getClass();
                b84Var = (b84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                c84Var = this;
            }
            c = a84Var.c(j, b84Var, c84Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    prb.b("unexpected result");
                    return;
                }
                return;
            }
            c84Var.o(j, a84Var);
            return;
        }
        b84 b84Var2 = (b84) unsafe2.getObjectVolatile(c84Var, j2);
        a84 a84Var2 = null;
        if (b84Var2 != null) {
            synchronized (b84Var2) {
                a84[] a84VarArr = b84Var2.a;
                if (a84VarArr != null) {
                    a84Var2 = a84VarArr[0];
                }
            }
        }
        if (a84Var2 == a84Var && Thread.currentThread() != (m = c84Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        yk9 yk9Var;
        Unsafe unsafe;
        a84 a84Var;
        k1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        yk9 yk9Var2 = tod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yk9Var = yk9Var2;
                if (objectVolatile instanceof rk6) {
                    ((rk6) objectVolatile).b();
                    break;
                } else if (objectVolatile == yk9Var) {
                    break;
                } else {
                    rk6 rk6Var = new rk6(8, true);
                    rk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, rk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    yk9Var2 = yk9Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    yk9Var = yk9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, yk9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        yk9Var2 = yk9Var;
                    }
                }
                yk9Var2 = yk9Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            b84 b84Var = (b84) cy.a.getObjectVolatile(this, h);
            if (b84Var != null) {
                synchronized (b84Var) {
                    if (b84Var.b() > 0) {
                        a84Var = b84Var.d(0);
                    } else {
                        a84Var = null;
                    }
                }
                if (a84Var != null) {
                    o(nanoTime, a84Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
