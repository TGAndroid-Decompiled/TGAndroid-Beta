package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class d84 extends y74 implements rg3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(d84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(d84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(d84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public es3 a(long j, x2c x2cVar, d03 d03Var) {
        return xd3.a.a(j, x2cVar, d03Var);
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
            z74 z74Var = new z74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, z74Var);
            jc1Var.v(new ec1(z74Var, (byte) 2));
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        b84 b84Var;
        d84 d84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        zk9 zk9Var = vod.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                b84Var = null;
                if (objectVolatile == null) {
                    d84Var = this;
                    break;
                } else if (objectVolatile instanceof sk6) {
                    sk6 sk6Var = (sk6) objectVolatile;
                    Object d = sk6Var.d();
                    if (d != sk6.e) {
                        Runnable runnable2 = (Runnable) d;
                        d84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    sk6 c = sk6Var.c();
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        d84Var = this;
                        if (!unsafe3.compareAndSwapObject(d84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(d84Var, j2) == objectVolatile) {
                            this = d84Var;
                        }
                    }
                    this = d84Var;
                } else {
                    d84Var = this;
                    if (objectVolatile == zk9Var) {
                        break;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(d84Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(d84Var, j2) == objectVolatile);
                    this = d84Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kt ktVar = d84Var.e;
            if (ktVar == null || ktVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(d84Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof sk6) {
                        long longVolatile = unsafe2.getLongVolatile((sk6) objectVolatile2, sk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == zk9Var) {
                        return Long.MAX_VALUE;
                    }
                }
                c84 c84Var = (c84) unsafe.getObjectVolatile(d84Var, h);
                if (c84Var != null) {
                    synchronized (c84Var) {
                        b84[] b84VarArr = c84Var.a;
                        if (b84VarArr != null) {
                            b84Var = b84VarArr[0];
                        }
                    }
                    if (b84Var != null) {
                        long nanoTime = b84Var.a - System.nanoTime();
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
        b84 b84Var;
        b84 b84Var2;
        boolean z;
        c84 c84Var = (c84) cy.a.getObjectVolatile(this, h);
        if (c84Var == null || c84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (c84Var) {
                b84[] b84VarArr = c84Var.a;
                b84Var = null;
                if (b84VarArr != null) {
                    b84Var2 = b84VarArr[0];
                } else {
                    b84Var2 = null;
                }
                if (b84Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - b84Var2.a >= 0) {
                        z = l(b84Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        b84Var = c84Var.d(0);
                    }
                    continue;
                }
            }
        } while (b84Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d84.l(java.lang.Runnable):boolean");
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
            c84 c84Var = (c84) unsafe.getObjectVolatile(this, h);
            if (c84Var != null && c84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof sk6) {
                    long longVolatile = unsafe.getLongVolatile((sk6) objectVolatile, sk6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == vod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, b84 b84Var) {
        wd3.w.p(j, b84Var);
    }

    public final void p(long j, b84 b84Var) {
        d84 d84Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            d84Var = this;
            c = 1;
        } else {
            c84 c84Var = (c84) unsafe2.getObjectVolatile(this, j2);
            if (c84Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = cy.a;
                    d84Var = this;
                    if (unsafe.compareAndSwapObject(d84Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(d84Var, j2) != null) {
                        break;
                    }
                    this = d84Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(d84Var, j2);
                objectVolatile.getClass();
                c84Var = (c84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                d84Var = this;
            }
            c = b84Var.c(j, c84Var, d84Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    trb.b("unexpected result");
                    return;
                }
                return;
            }
            d84Var.o(j, b84Var);
            return;
        }
        c84 c84Var2 = (c84) unsafe2.getObjectVolatile(d84Var, j2);
        b84 b84Var2 = null;
        if (c84Var2 != null) {
            synchronized (c84Var2) {
                b84[] b84VarArr = c84Var2.a;
                if (b84VarArr != null) {
                    b84Var2 = b84VarArr[0];
                }
            }
        }
        if (b84Var2 == b84Var && Thread.currentThread() != (m = d84Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        zk9 zk9Var;
        Unsafe unsafe;
        b84 b84Var;
        m1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        zk9 zk9Var2 = vod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                zk9Var = zk9Var2;
                if (objectVolatile instanceof sk6) {
                    ((sk6) objectVolatile).b();
                    break;
                } else if (objectVolatile == zk9Var) {
                    break;
                } else {
                    sk6 sk6Var = new sk6(8, true);
                    sk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, sk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    zk9Var2 = zk9Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    zk9Var = zk9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, zk9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        zk9Var2 = zk9Var;
                    }
                }
                zk9Var2 = zk9Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            c84 c84Var = (c84) cy.a.getObjectVolatile(this, h);
            if (c84Var != null) {
                synchronized (c84Var) {
                    if (c84Var.b() > 0) {
                        b84Var = c84Var.d(0);
                    } else {
                        b84Var = null;
                    }
                }
                if (b84Var != null) {
                    o(nanoTime, b84Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
