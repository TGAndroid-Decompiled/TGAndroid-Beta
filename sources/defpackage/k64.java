package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class k64 extends f64 implements cf3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = dx.a;
        r = unsafe.objectFieldOffset(k64.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k64.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k64.class.getDeclaredField("_isCompleted$volatile"));
    }

    public kq3 a(long j, sxb sxbVar, qy2 qy2Var) {
        return hc3.a.a(j, sxbVar, qy2Var);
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
            g64 g64Var = new g64(this, j2 + nanoTime, jb1Var);
            p(nanoTime, g64Var);
            jb1Var.v(new eb1(g64Var, (byte) 2));
        }
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        i64 i64Var;
        k64 k64Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        yd3 yd3Var = ljd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = dx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                i64Var = null;
                if (objectVolatile == null) {
                    k64Var = this;
                    break;
                } else if (objectVolatile instanceof eh6) {
                    eh6 eh6Var = (eh6) objectVolatile;
                    Object d = eh6Var.d();
                    if (d != eh6.e) {
                        Runnable runnable2 = (Runnable) d;
                        k64Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    eh6 c = eh6Var.c();
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        k64Var = this;
                        if (!unsafe3.compareAndSwapObject(k64Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(k64Var, j2) == objectVolatile) {
                            this = k64Var;
                        }
                    }
                    this = k64Var;
                } else {
                    k64Var = this;
                    if (objectVolatile == yd3Var) {
                        break;
                    }
                    do {
                        unsafe2 = dx.a;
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
            js jsVar = k64Var.e;
            if (jsVar == null || jsVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k64Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof eh6) {
                        long longVolatile = unsafe2.getLongVolatile((eh6) objectVolatile2, eh6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == yd3Var) {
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
        i64 i64Var;
        i64 i64Var2;
        boolean z;
        j64 j64Var = (j64) dx.a.getObjectVolatile(this, h);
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
                        z = l(i64Var2);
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

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k64.l(java.lang.Runnable):boolean");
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
            j64 j64Var = (j64) unsafe.getObjectVolatile(this, h);
            if (j64Var != null && j64Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof eh6) {
                    long longVolatile = unsafe.getLongVolatile((eh6) objectVolatile, eh6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == ljd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, i64 i64Var) {
        gc3.w.p(j, i64Var);
    }

    public final void p(long j, i64 i64Var) {
        k64 k64Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = dx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k64Var = this;
            c = 1;
        } else {
            j64 j64Var = (j64) unsafe2.getObjectVolatile(this, j2);
            if (j64Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = dx.a;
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
                    rmb.g("unexpected result");
                    return;
                }
                return;
            }
            k64Var.o(j, i64Var);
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
        if (i64Var2 == i64Var && Thread.currentThread() != (m = k64Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        yd3 yd3Var;
        Unsafe unsafe;
        i64 i64Var;
        hwb.a.set(null);
        dx.a.putIntVolatile(this, n, 1);
        yd3 yd3Var2 = ljd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                yd3Var = yd3Var2;
                if (objectVolatile instanceof eh6) {
                    ((eh6) objectVolatile).b();
                    break;
                } else if (objectVolatile == yd3Var) {
                    break;
                } else {
                    eh6 eh6Var = new eh6(8, true);
                    eh6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, eh6Var)) {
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
            j64 j64Var = (j64) dx.a.getObjectVolatile(this, h);
            if (j64Var != null) {
                synchronized (j64Var) {
                    if (j64Var.b() > 0) {
                        i64Var = j64Var.d(0);
                    } else {
                        i64Var = null;
                    }
                }
                if (i64Var != null) {
                    o(nanoTime, i64Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
