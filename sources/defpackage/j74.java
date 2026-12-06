package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class j74 extends e74 implements bg3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = wx.a;
        r = unsafe.objectFieldOffset(j74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(j74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(j74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public lr3 a(long j, h0c h0cVar, oz2 oz2Var) {
        return gd3.a.a(j, h0cVar, oz2Var);
    }

    @Override
    public final void b(long j, bc1 bc1Var) {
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
            f74 f74Var = new f74(this, j2 + nanoTime, bc1Var);
            p(nanoTime, f74Var);
            bc1Var.v(new wb1(f74Var, (byte) 2));
        }
    }

    @Override
    public final void c(oz2 oz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        h74 h74Var;
        j74 j74Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        xu5 xu5Var = fmd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = wx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                h74Var = null;
                if (objectVolatile == null) {
                    j74Var = this;
                    break;
                } else if (objectVolatile instanceof pi6) {
                    pi6 pi6Var = (pi6) objectVolatile;
                    Object d = pi6Var.d();
                    if (d != pi6.e) {
                        Runnable runnable2 = (Runnable) d;
                        j74Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    pi6 c = pi6Var.c();
                    while (true) {
                        Unsafe unsafe3 = wx.a;
                        j74Var = this;
                        if (!unsafe3.compareAndSwapObject(j74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(j74Var, j2) == objectVolatile) {
                            this = j74Var;
                        }
                    }
                    this = j74Var;
                } else {
                    j74Var = this;
                    if (objectVolatile == xu5Var) {
                        break;
                    }
                    do {
                        unsafe2 = wx.a;
                        if (unsafe2.compareAndSwapObject(j74Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(j74Var, j2) == objectVolatile);
                    this = j74Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ct ctVar = j74Var.e;
            if (ctVar == null || ctVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(j74Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof pi6) {
                        long longVolatile = unsafe2.getLongVolatile((pi6) objectVolatile2, pi6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == xu5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                i74 i74Var = (i74) unsafe.getObjectVolatile(j74Var, h);
                if (i74Var != null) {
                    synchronized (i74Var) {
                        h74[] h74VarArr = i74Var.a;
                        if (h74VarArr != null) {
                            h74Var = h74VarArr[0];
                        }
                    }
                    if (h74Var != null) {
                        long nanoTime = h74Var.a - System.nanoTime();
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
        fd3.w.j(runnable);
    }

    public final void k() {
        h74 h74Var;
        h74 h74Var2;
        boolean z;
        i74 i74Var = (i74) wx.a.getObjectVolatile(this, h);
        if (i74Var == null || i74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (i74Var) {
                h74[] h74VarArr = i74Var.a;
                h74Var = null;
                if (h74VarArr != null) {
                    h74Var2 = h74VarArr[0];
                } else {
                    h74Var2 = null;
                }
                if (h74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - h74Var2.a >= 0) {
                        z = l(h74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        h74Var = i74Var.d(0);
                    }
                    continue;
                }
            }
        } while (h74Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j74.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        ct ctVar = this.e;
        if (ctVar != null) {
            z = ctVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = wx.a;
            i74 i74Var = (i74) unsafe.getObjectVolatile(this, h);
            if (i74Var != null && i74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pi6) {
                    long longVolatile = unsafe.getLongVolatile((pi6) objectVolatile, pi6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == fmd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, h74 h74Var) {
        fd3.w.p(j, h74Var);
    }

    public final void p(long j, h74 h74Var) {
        j74 j74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = wx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            j74Var = this;
            c = 1;
        } else {
            i74 i74Var = (i74) unsafe2.getObjectVolatile(this, j2);
            if (i74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = wx.a;
                    j74Var = this;
                    if (unsafe.compareAndSwapObject(j74Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(j74Var, j2) != null) {
                        break;
                    }
                    this = j74Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(j74Var, j2);
                objectVolatile.getClass();
                i74Var = (i74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                j74Var = this;
            }
            c = h74Var.c(j, i74Var, j74Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    fpb.c("unexpected result");
                    return;
                }
                return;
            }
            j74Var.o(j, h74Var);
            return;
        }
        i74 i74Var2 = (i74) unsafe2.getObjectVolatile(j74Var, j2);
        h74 h74Var2 = null;
        if (i74Var2 != null) {
            synchronized (i74Var2) {
                h74[] h74VarArr = i74Var2.a;
                if (h74VarArr != null) {
                    h74Var2 = h74VarArr[0];
                }
            }
        }
        if (h74Var2 == h74Var && Thread.currentThread() != (m = j74Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        xu5 xu5Var;
        Unsafe unsafe;
        h74 h74Var;
        xyb.a.set(null);
        wx.a.putIntVolatile(this, n, 1);
        xu5 xu5Var2 = fmd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = wx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                xu5Var = xu5Var2;
                if (objectVolatile instanceof pi6) {
                    ((pi6) objectVolatile).b();
                    break;
                } else if (objectVolatile == xu5Var) {
                    break;
                } else {
                    pi6 pi6Var = new pi6(8, true);
                    pi6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pi6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    xu5Var2 = xu5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    xu5Var = xu5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, xu5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        xu5Var2 = xu5Var;
                    }
                }
                xu5Var2 = xu5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            i74 i74Var = (i74) wx.a.getObjectVolatile(this, h);
            if (i74Var != null) {
                synchronized (i74Var) {
                    if (i74Var.b() > 0) {
                        h74Var = i74Var.d(0);
                    } else {
                        h74Var = null;
                    }
                }
                if (h74Var != null) {
                    o(nanoTime, h74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
