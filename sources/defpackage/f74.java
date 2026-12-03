package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class f74 extends a74 implements vf3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = qx.a;
        r = unsafe.objectFieldOffset(f74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(f74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(f74.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public fr3 a(long j, kyb kybVar, jz2 jz2Var) {
        return ad3.a.a(j, kybVar, jz2Var);
    }

    @Override
    public final void b(long j, vb1 vb1Var) {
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
            b74 b74Var = new b74(this, j2 + nanoTime, vb1Var);
            p(nanoTime, b74Var);
            vb1Var.v(new qb1(b74Var, (byte) 2));
        }
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        d74 d74Var;
        f74 f74Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        hu5 hu5Var = kkd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = qx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                d74Var = null;
                if (objectVolatile == null) {
                    f74Var = this;
                    break;
                } else if (objectVolatile instanceof yh6) {
                    yh6 yh6Var = (yh6) objectVolatile;
                    Object d = yh6Var.d();
                    if (d != yh6.e) {
                        Runnable runnable2 = (Runnable) d;
                        f74Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    yh6 c = yh6Var.c();
                    while (true) {
                        Unsafe unsafe3 = qx.a;
                        f74Var = this;
                        if (!unsafe3.compareAndSwapObject(f74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(f74Var, j2) == objectVolatile) {
                            this = f74Var;
                        }
                    }
                    this = f74Var;
                } else {
                    f74Var = this;
                    if (objectVolatile == hu5Var) {
                        break;
                    }
                    do {
                        unsafe2 = qx.a;
                        if (unsafe2.compareAndSwapObject(f74Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(f74Var, j2) == objectVolatile);
                    this = f74Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ws wsVar = f74Var.e;
            if (wsVar == null || wsVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(f74Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof yh6) {
                        long longVolatile = unsafe2.getLongVolatile((yh6) objectVolatile2, yh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == hu5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                e74 e74Var = (e74) unsafe.getObjectVolatile(f74Var, h);
                if (e74Var != null) {
                    synchronized (e74Var) {
                        d74[] d74VarArr = e74Var.a;
                        if (d74VarArr != null) {
                            d74Var = d74VarArr[0];
                        }
                    }
                    if (d74Var != null) {
                        long nanoTime = d74Var.a - System.nanoTime();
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
        zc3.w.j(runnable);
    }

    public final void k() {
        d74 d74Var;
        d74 d74Var2;
        boolean z;
        e74 e74Var = (e74) qx.a.getObjectVolatile(this, h);
        if (e74Var == null || e74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (e74Var) {
                d74[] d74VarArr = e74Var.a;
                d74Var = null;
                if (d74VarArr != null) {
                    d74Var2 = d74VarArr[0];
                } else {
                    d74Var2 = null;
                }
                if (d74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - d74Var2.a >= 0) {
                        z = l(d74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        d74Var = e74Var.d(0);
                    }
                    continue;
                }
            }
        } while (d74Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f74.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        ws wsVar = this.e;
        if (wsVar != null) {
            z = wsVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = qx.a;
            e74 e74Var = (e74) unsafe.getObjectVolatile(this, h);
            if (e74Var != null && e74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof yh6) {
                    long longVolatile = unsafe.getLongVolatile((yh6) objectVolatile, yh6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == kkd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, d74 d74Var) {
        zc3.w.p(j, d74Var);
    }

    public final void p(long j, d74 d74Var) {
        f74 f74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = qx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            f74Var = this;
            c = 1;
        } else {
            e74 e74Var = (e74) unsafe2.getObjectVolatile(this, j2);
            if (e74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = qx.a;
                    f74Var = this;
                    if (unsafe.compareAndSwapObject(f74Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(f74Var, j2) != null) {
                        break;
                    }
                    this = f74Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(f74Var, j2);
                objectVolatile.getClass();
                e74Var = (e74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                f74Var = this;
            }
            c = d74Var.c(j, e74Var, f74Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    jnb.g("unexpected result");
                    return;
                }
                return;
            }
            f74Var.o(j, d74Var);
            return;
        }
        e74 e74Var2 = (e74) unsafe2.getObjectVolatile(f74Var, j2);
        d74 d74Var2 = null;
        if (e74Var2 != null) {
            synchronized (e74Var2) {
                d74[] d74VarArr = e74Var2.a;
                if (d74VarArr != null) {
                    d74Var2 = d74VarArr[0];
                }
            }
        }
        if (d74Var2 == d74Var && Thread.currentThread() != (m = f74Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        hu5 hu5Var;
        Unsafe unsafe;
        d74 d74Var;
        zwb.a.set(null);
        qx.a.putIntVolatile(this, n, 1);
        hu5 hu5Var2 = kkd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = qx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                hu5Var = hu5Var2;
                if (objectVolatile instanceof yh6) {
                    ((yh6) objectVolatile).b();
                    break;
                } else if (objectVolatile == hu5Var) {
                    break;
                } else {
                    yh6 yh6Var = new yh6(8, true);
                    yh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = qx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, yh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    hu5Var2 = hu5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = qx.a;
                    hu5Var = hu5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, hu5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        hu5Var2 = hu5Var;
                    }
                }
                hu5Var2 = hu5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            e74 e74Var = (e74) qx.a.getObjectVolatile(this, h);
            if (e74Var != null) {
                synchronized (e74Var) {
                    if (e74Var.b() > 0) {
                        d74Var = e74Var.d(0);
                    } else {
                        d74Var = null;
                    }
                }
                if (d74Var != null) {
                    o(nanoTime, d74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
