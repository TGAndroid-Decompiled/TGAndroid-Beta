package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class a84 extends v74 implements rg3 {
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
    public bs3 a(long j, n2c n2cVar, d03 d03Var) {
        return xd3.a.a(j, n2cVar, d03Var);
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
            w74 w74Var = new w74(this, j2 + nanoTime, jc1Var);
            p(nanoTime, w74Var);
            jc1Var.v(new ec1(w74Var, (byte) 2));
        }
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        y74 y74Var;
        a84 a84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        vk9 vk9Var = jod.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                y74Var = null;
                if (objectVolatile == null) {
                    a84Var = this;
                    break;
                } else if (objectVolatile instanceof pk6) {
                    pk6 pk6Var = (pk6) objectVolatile;
                    Object d = pk6Var.d();
                    if (d != pk6.e) {
                        Runnable runnable2 = (Runnable) d;
                        a84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    pk6 c = pk6Var.c();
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
                    if (objectVolatile == vk9Var) {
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
                    if (objectVolatile2 instanceof pk6) {
                        long longVolatile = unsafe2.getLongVolatile((pk6) objectVolatile2, pk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == vk9Var) {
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
                        z = l(y74Var2);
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

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a84.l(java.lang.Runnable):boolean");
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
            z74 z74Var = (z74) unsafe.getObjectVolatile(this, h);
            if (z74Var != null && z74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pk6) {
                    long longVolatile = unsafe.getLongVolatile((pk6) objectVolatile, pk6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == jod.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, y74 y74Var) {
        wd3.w.p(j, y74Var);
    }

    public final void p(long j, y74 y74Var) {
        a84 a84Var;
        int c;
        Unsafe unsafe;
        Thread m;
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
                    irb.b("unexpected result");
                    return;
                }
                return;
            }
            a84Var.o(j, y74Var);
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
        if (y74Var2 == y74Var && Thread.currentThread() != (m = a84Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        vk9 vk9Var;
        Unsafe unsafe;
        y74 y74Var;
        d1c.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        vk9 vk9Var2 = jod.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                vk9Var = vk9Var2;
                if (objectVolatile instanceof pk6) {
                    ((pk6) objectVolatile).b();
                    break;
                } else if (objectVolatile == vk9Var) {
                    break;
                } else {
                    pk6 pk6Var = new pk6(8, true);
                    pk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    vk9Var2 = vk9Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    vk9Var = vk9Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, vk9Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        vk9Var2 = vk9Var;
                    }
                }
                vk9Var2 = vk9Var;
            }
        }
        do {
        } while (h() <= 0);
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
                    o(nanoTime, y74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
