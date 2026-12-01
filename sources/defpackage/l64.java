package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class l64 extends g64 implements cf3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = dx.a;
        r = unsafe.objectFieldOffset(l64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(l64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(l64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        return hc3.a.a(j, qxbVar, qy2Var);
    }

    @Override
    public final void b(long j, jb1 jb1Var) {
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
            h64 h64Var = new h64(this, j2 + nanoTime, jb1Var);
            p(nanoTime, h64Var);
            jb1Var.v(new eb1(h64Var, (byte) 2));
        }
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        j64 j64Var;
        l64 l64Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        yd3 yd3Var = kjd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = dx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                j64Var = null;
                if (objectVolatile == null) {
                    l64Var = this;
                    break;
                } else if (objectVolatile instanceof fh6) {
                    fh6 fh6Var = (fh6) objectVolatile;
                    Object d = fh6Var.d();
                    if (d != fh6.e) {
                        Runnable runnable2 = (Runnable) d;
                        l64Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    fh6 c = fh6Var.c();
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        l64Var = this;
                        if (!unsafe3.compareAndSwapObject(l64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(l64Var, j2) == objectVolatile) {
                            this = l64Var;
                        }
                    }
                    this = l64Var;
                } else {
                    l64Var = this;
                    if (objectVolatile == yd3Var) {
                        break;
                    }
                    do {
                        unsafe2 = dx.a;
                        if (unsafe2.compareAndSwapObject(l64Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(l64Var, j2) == objectVolatile);
                    this = l64Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            js jsVar = l64Var.e;
            if (jsVar == null || jsVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(l64Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof fh6) {
                        long longVolatile = unsafe2.getLongVolatile((fh6) objectVolatile2, fh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yd3Var) {
                        return Long.MAX_VALUE;
                    }
                }
                k64 k64Var = (k64) unsafe.getObjectVolatile(l64Var, h);
                if (k64Var != null) {
                    synchronized (k64Var) {
                        j64[] j64VarArr = k64Var.a;
                        if (j64VarArr != null) {
                            j64Var = j64VarArr[0];
                        }
                    }
                    if (j64Var != null) {
                        long nanoTime = j64Var.a - System.nanoTime();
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
        gc3.w.j(runnable);
    }

    public final void k() {
        j64 j64Var;
        j64 j64Var2;
        boolean z;
        k64 k64Var = (k64) dx.a.getObjectVolatile(this, h);
        if (k64Var == null || k64Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (k64Var) {
                j64[] j64VarArr = k64Var.a;
                j64Var = null;
                if (j64VarArr != null) {
                    j64Var2 = j64VarArr[0];
                } else {
                    j64Var2 = null;
                }
                if (j64Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - j64Var2.a >= 0) {
                        z = l(j64Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        j64Var = k64Var.d(0);
                    }
                    continue;
                }
            }
        } while (j64Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l64.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        js jsVar = this.e;
        if (jsVar != null) {
            z = jsVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = dx.a;
            k64 k64Var = (k64) unsafe.getObjectVolatile(this, h);
            if (k64Var != null && k64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fh6) {
                    long longVolatile = unsafe.getLongVolatile((fh6) objectVolatile, fh6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == kjd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, j64 j64Var) {
        gc3.w.p(j, j64Var);
    }

    public final void p(long j, j64 j64Var) {
        l64 l64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = dx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            l64Var = this;
            c = 1;
        } else {
            k64 k64Var = (k64) unsafe2.getObjectVolatile(this, j2);
            if (k64Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = dx.a;
                    l64Var = this;
                    if (unsafe.compareAndSwapObject(l64Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(l64Var, j2) != null) {
                        break;
                    }
                    this = l64Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(l64Var, j2);
                objectVolatile.getClass();
                k64Var = (k64) objectVolatile;
                unsafe2 = unsafe;
            } else {
                l64Var = this;
            }
            c = j64Var.c(j, k64Var, l64Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    qmb.g("unexpected result");
                    return;
                }
                return;
            }
            l64Var.o(j, j64Var);
            return;
        }
        k64 k64Var2 = (k64) unsafe2.getObjectVolatile(l64Var, j2);
        j64 j64Var2 = null;
        if (k64Var2 != null) {
            synchronized (k64Var2) {
                j64[] j64VarArr = k64Var2.a;
                if (j64VarArr != null) {
                    j64Var2 = j64VarArr[0];
                }
            }
        }
        if (j64Var2 == j64Var && Thread.currentThread() != (m = l64Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        yd3 yd3Var;
        Unsafe unsafe;
        j64 j64Var;
        fwb.a.set(null);
        dx.a.putIntVolatile(this, n, 1);
        yd3 yd3Var2 = kjd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yd3Var = yd3Var2;
                if (objectVolatile instanceof fh6) {
                    ((fh6) objectVolatile).b();
                    break;
                } else if (objectVolatile == yd3Var) {
                    break;
                } else {
                    fh6 fh6Var = new fh6(8, true);
                    fh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, fh6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    yd3Var2 = yd3Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    yd3Var = yd3Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, yd3Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        yd3Var2 = yd3Var;
                    }
                }
                yd3Var2 = yd3Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            k64 k64Var = (k64) dx.a.getObjectVolatile(this, h);
            if (k64Var != null) {
                synchronized (k64Var) {
                    if (k64Var.b() > 0) {
                        j64Var = k64Var.d(0);
                    } else {
                        j64Var = null;
                    }
                }
                if (j64Var != null) {
                    o(nanoTime, j64Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
