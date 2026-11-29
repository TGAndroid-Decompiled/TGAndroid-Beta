package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class i64 extends d64 implements ff3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = fy.a;
        r = unsafe.objectFieldOffset(i64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(i64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(i64.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        return jc3.a.a(j, pvbVar, sy2Var);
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
            e64 e64Var = new e64(this, j2 + nanoTime, xb1Var);
            p(nanoTime, e64Var);
            xb1Var.v(new sb1(e64Var, (byte) 2));
        }
    }

    @Override
    public final void c(sy2 sy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        g64 g64Var;
        i64 i64Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        ky5 ky5Var = bhd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = fy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                g64Var = null;
                if (objectVolatile == null) {
                    i64Var = this;
                    break;
                } else if (objectVolatile instanceof xf6) {
                    xf6 xf6Var = (xf6) objectVolatile;
                    Object d = xf6Var.d();
                    if (d != xf6.e) {
                        Runnable runnable2 = (Runnable) d;
                        i64Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    xf6 c = xf6Var.c();
                    while (true) {
                        Unsafe unsafe3 = fy.a;
                        i64Var = this;
                        if (!unsafe3.compareAndSwapObject(i64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(i64Var, j2) == objectVolatile) {
                            this = i64Var;
                        }
                    }
                    this = i64Var;
                } else {
                    i64Var = this;
                    if (objectVolatile == ky5Var) {
                        break;
                    }
                    do {
                        unsafe2 = fy.a;
                        if (unsafe2.compareAndSwapObject(i64Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(i64Var, j2) == objectVolatile);
                    this = i64Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lt ltVar = i64Var.e;
            if (ltVar == null || ltVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(i64Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof xf6) {
                        long longVolatile = unsafe2.getLongVolatile((xf6) objectVolatile2, xf6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ky5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                h64 h64Var = (h64) unsafe.getObjectVolatile(i64Var, h);
                if (h64Var != null) {
                    synchronized (h64Var) {
                        g64[] g64VarArr = h64Var.a;
                        if (g64VarArr != null) {
                            g64Var = g64VarArr[0];
                        }
                    }
                    if (g64Var != null) {
                        long nanoTime = g64Var.a - System.nanoTime();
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
        ic3.w.j(runnable);
    }

    public final void k() {
        g64 g64Var;
        g64 g64Var2;
        boolean z;
        h64 h64Var = (h64) fy.a.getObjectVolatile(this, h);
        if (h64Var == null || h64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (h64Var) {
                g64[] g64VarArr = h64Var.a;
                g64Var = null;
                if (g64VarArr != null) {
                    g64Var2 = g64VarArr[0];
                } else {
                    g64Var2 = null;
                }
                if (g64Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - g64Var2.a >= 0) {
                        z = l(g64Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        g64Var = h64Var.d(0);
                    }
                    continue;
                }
            }
        } while (g64Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i64.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        lt ltVar = this.e;
        if (ltVar != null) {
            z = ltVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = fy.a;
            h64 h64Var = (h64) unsafe.getObjectVolatile(this, h);
            if (h64Var != null && h64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof xf6) {
                    long longVolatile = unsafe.getLongVolatile((xf6) objectVolatile, xf6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == bhd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, g64 g64Var) {
        ic3.w.p(j, g64Var);
    }

    public final void p(long j, g64 g64Var) {
        i64 i64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = fy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            i64Var = this;
            c = 1;
        } else {
            h64 h64Var = (h64) unsafe2.getObjectVolatile(this, j2);
            if (h64Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = fy.a;
                    i64Var = this;
                    if (unsafe.compareAndSwapObject(i64Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(i64Var, j2) != null) {
                        break;
                    }
                    this = i64Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(i64Var, j2);
                objectVolatile.getClass();
                h64Var = (h64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                i64Var = this;
            }
            c = g64Var.c(j, h64Var, i64Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    okb.g("unexpected result");
                    return;
                }
                return;
            }
            i64Var.o(j, g64Var);
            return;
        }
        h64 h64Var2 = (h64) unsafe2.getObjectVolatile(i64Var, j2);
        g64 g64Var2 = null;
        if (h64Var2 != null) {
            synchronized (h64Var2) {
                g64[] g64VarArr = h64Var2.a;
                if (g64VarArr != null) {
                    g64Var2 = g64VarArr[0];
                }
            }
        }
        if (g64Var2 == g64Var && Thread.currentThread() != (m = i64Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        ky5 ky5Var;
        Unsafe unsafe;
        g64 g64Var;
        fub.a.set(null);
        fy.a.putIntVolatile(this, n, 1);
        ky5 ky5Var2 = bhd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = fy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                ky5Var = ky5Var2;
                if (objectVolatile instanceof xf6) {
                    ((xf6) objectVolatile).b();
                    break;
                } else if (objectVolatile == ky5Var) {
                    break;
                } else {
                    xf6 xf6Var = new xf6(8, true);
                    xf6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = fy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, xf6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    ky5Var2 = ky5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = fy.a;
                    ky5Var = ky5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, ky5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        ky5Var2 = ky5Var;
                    }
                }
                ky5Var2 = ky5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            h64 h64Var = (h64) fy.a.getObjectVolatile(this, h);
            if (h64Var != null) {
                synchronized (h64Var) {
                    if (h64Var.b() > 0) {
                        g64Var = h64Var.d(0);
                    } else {
                        g64Var = null;
                    }
                }
                if (g64Var != null) {
                    o(nanoTime, g64Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
