package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class k64 extends f64 implements qf3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = jy.a;
        r = unsafe.objectFieldOffset(k64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public er3 a(long j, rze rzeVar, ux2 ux2Var) {
        return cc3.a.a(j, rzeVar, ux2Var);
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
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
            g64 g64Var = new g64(this, j2 + nanoTime, xb1Var);
            t(nanoTime, g64Var);
            xb1Var.v(new sb1(g64Var, (byte) 2));
        }
    }

    @Override
    public final void d(ux2 ux2Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        i64 i64Var;
        k64 k64Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        xt2 xt2Var = rmg.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = jy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                i64Var = null;
                if (objectVolatile == null) {
                    k64Var = this;
                    break;
                } else if (objectVolatile instanceof yh6) {
                    yh6 yh6Var = (yh6) objectVolatile;
                    Object d = yh6Var.d();
                    if (d != yh6.e) {
                        Runnable runnable2 = (Runnable) d;
                        k64Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    yh6 c = yh6Var.c();
                    while (true) {
                        Unsafe unsafe3 = jy.a;
                        k64Var = this;
                        if (!unsafe3.compareAndSwapObject(k64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(k64Var, j2) == objectVolatile) {
                            this = k64Var;
                        }
                    }
                    this = k64Var;
                } else {
                    k64Var = this;
                    if (objectVolatile == xt2Var) {
                        break;
                    }
                    do {
                        unsafe2 = jy.a;
                        if (unsafe2.compareAndSwapObject(k64Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(k64Var, j2) == objectVolatile);
                    this = k64Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            wt wtVar = k64Var.e;
            if (wtVar == null || wtVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k64Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof yh6) {
                        long longVolatile = unsafe2.getLongVolatile((yh6) objectVolatile2, yh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == xt2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                j64 j64Var = (j64) unsafe.getObjectVolatile(k64Var, h);
                if (j64Var != null) {
                    synchronized (j64Var) {
                        i64[] i64VarArr = j64Var.a;
                        if (i64VarArr != null) {
                            i64Var = i64VarArr[0];
                        }
                    }
                    if (i64Var != null) {
                        long nanoTime = i64Var.a - System.nanoTime();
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

    public void n(Runnable runnable) {
        o();
        if (p(runnable)) {
            Thread q = q();
            if (Thread.currentThread() != q) {
                LockSupport.unpark(q);
                return;
            }
            return;
        }
        bc3.w.n(runnable);
    }

    public final void o() {
        i64 i64Var;
        i64 i64Var2;
        boolean z;
        j64 j64Var = (j64) jy.a.getObjectVolatile(this, h);
        if (j64Var == null || j64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j64Var) {
                i64[] i64VarArr = j64Var.a;
                i64Var = null;
                if (i64VarArr != null) {
                    i64Var2 = i64VarArr[0];
                } else {
                    i64Var2 = null;
                }
                if (i64Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - i64Var2.a >= 0) {
                        z = p(i64Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        i64Var = j64Var.d(0);
                    }
                    continue;
                }
            }
        } while (i64Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k64.p(java.lang.Runnable):boolean");
    }

    public abstract Thread q();

    public final boolean r() {
        boolean z;
        wt wtVar = this.e;
        if (wtVar != null) {
            z = wtVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = jy.a;
            j64 j64Var = (j64) unsafe.getObjectVolatile(this, h);
            if (j64Var != null && j64Var.b() != 0) {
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
                } else if (objectVolatile == rmg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, i64 i64Var) {
        bc3.w.t(j, i64Var);
    }

    @Override
    public void shutdown() {
        xt2 xt2Var;
        Unsafe unsafe;
        i64 i64Var;
        yxe.a.set(null);
        jy.a.putIntVolatile(this, n, 1);
        xt2 xt2Var2 = rmg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = jy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                xt2Var = xt2Var2;
                if (objectVolatile instanceof yh6) {
                    ((yh6) objectVolatile).b();
                    break;
                } else if (objectVolatile == xt2Var) {
                    break;
                } else {
                    yh6 yh6Var = new yh6(8, true);
                    yh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, yh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    xt2Var2 = xt2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = jy.a;
                    xt2Var = xt2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, xt2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        xt2Var2 = xt2Var;
                    }
                }
                xt2Var2 = xt2Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            j64 j64Var = (j64) jy.a.getObjectVolatile(this, h);
            if (j64Var != null) {
                synchronized (j64Var) {
                    if (j64Var.b() > 0) {
                        i64Var = j64Var.d(0);
                    } else {
                        i64Var = null;
                    }
                }
                if (i64Var != null) {
                    s(nanoTime, i64Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, i64 i64Var) {
        k64 k64Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = jy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k64Var = this;
            c = 1;
        } else {
            j64 j64Var = (j64) unsafe2.getObjectVolatile(this, j2);
            if (j64Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = jy.a;
                    k64Var = this;
                    if (unsafe.compareAndSwapObject(k64Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(k64Var, j2) != null) {
                        break;
                    }
                    this = k64Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(k64Var, j2);
                objectVolatile.getClass();
                j64Var = (j64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                k64Var = this;
            }
            c = i64Var.c(j, j64Var, k64Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    une.b("unexpected result");
                    return;
                }
                return;
            }
            k64Var.s(j, i64Var);
            return;
        }
        j64 j64Var2 = (j64) unsafe2.getObjectVolatile(k64Var, j2);
        i64 i64Var2 = null;
        if (j64Var2 != null) {
            synchronized (j64Var2) {
                i64[] i64VarArr = j64Var2.a;
                if (i64VarArr != null) {
                    i64Var2 = i64VarArr[0];
                }
            }
        }
        if (i64Var2 == i64Var && Thread.currentThread() != (q = k64Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
