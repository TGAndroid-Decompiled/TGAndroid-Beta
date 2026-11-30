package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class n54 extends i54 implements ee3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ex.a;
        r = unsafe.objectFieldOffset(n54.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(n54.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(n54.class.getDeclaredField("_isCompleted$volatile"));
    }

    public op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        return kb3.a.a(j, dvbVar, vx2Var);
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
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
            j54 j54Var = new j54(this, j2 + nanoTime, xa1Var);
            p(nanoTime, j54Var);
            xa1Var.v(new sa1(j54Var, (byte) 2));
        }
    }

    @Override
    public final void c(vx2 vx2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        l54 l54Var;
        n54 n54Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        px5 px5Var = pgd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ex.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                l54Var = null;
                if (objectVolatile == null) {
                    n54Var = this;
                    break;
                } else if (objectVolatile instanceof cf6) {
                    cf6 cf6Var = (cf6) objectVolatile;
                    Object d = cf6Var.d();
                    if (d != cf6.e) {
                        Runnable runnable2 = (Runnable) d;
                        n54Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    cf6 c = cf6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        n54Var = this;
                        if (!unsafe3.compareAndSwapObject(n54Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(n54Var, j2) == objectVolatile) {
                            this = n54Var;
                        }
                    }
                    this = n54Var;
                } else {
                    n54Var = this;
                    if (objectVolatile == px5Var) {
                        break;
                    }
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(n54Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(n54Var, j2) == objectVolatile);
                    this = n54Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ks ksVar = n54Var.e;
            if (ksVar == null || ksVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(n54Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof cf6) {
                        long longVolatile = unsafe2.getLongVolatile((cf6) objectVolatile2, cf6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == px5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                m54 m54Var = (m54) unsafe.getObjectVolatile(n54Var, h);
                if (m54Var != null) {
                    synchronized (m54Var) {
                        l54[] l54VarArr = m54Var.a;
                        if (l54VarArr != null) {
                            l54Var = l54VarArr[0];
                        }
                    }
                    if (l54Var != null) {
                        long nanoTime = l54Var.a - System.nanoTime();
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
        jb3.w.j(runnable);
    }

    public final void k() {
        l54 l54Var;
        l54 l54Var2;
        boolean z;
        m54 m54Var = (m54) ex.a.getObjectVolatile(this, h);
        if (m54Var == null || m54Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (m54Var) {
                l54[] l54VarArr = m54Var.a;
                l54Var = null;
                if (l54VarArr != null) {
                    l54Var2 = l54VarArr[0];
                } else {
                    l54Var2 = null;
                }
                if (l54Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - l54Var2.a >= 0) {
                        z = l(l54Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        l54Var = m54Var.d(0);
                    }
                    continue;
                }
            }
        } while (l54Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n54.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        ks ksVar = this.e;
        if (ksVar != null) {
            z = ksVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = ex.a;
            m54 m54Var = (m54) unsafe.getObjectVolatile(this, h);
            if (m54Var != null && m54Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof cf6) {
                    long longVolatile = unsafe.getLongVolatile((cf6) objectVolatile, cf6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == pgd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, l54 l54Var) {
        jb3.w.p(j, l54Var);
    }

    public final void p(long j, l54 l54Var) {
        n54 n54Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ex.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            n54Var = this;
            c = 1;
        } else {
            m54 m54Var = (m54) unsafe2.getObjectVolatile(this, j2);
            if (m54Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ex.a;
                    n54Var = this;
                    if (unsafe.compareAndSwapObject(n54Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(n54Var, j2) != null) {
                        break;
                    }
                    this = n54Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(n54Var, j2);
                objectVolatile.getClass();
                m54Var = (m54) objectVolatile;
                unsafe2 = unsafe;
            } else {
                n54Var = this;
            }
            c = l54Var.c(j, m54Var, n54Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    wtb.i("unexpected result");
                    return;
                }
                return;
            }
            n54Var.o(j, l54Var);
            return;
        }
        m54 m54Var2 = (m54) unsafe2.getObjectVolatile(n54Var, j2);
        l54 l54Var2 = null;
        if (m54Var2 != null) {
            synchronized (m54Var2) {
                l54[] l54VarArr = m54Var2.a;
                if (l54VarArr != null) {
                    l54Var2 = l54VarArr[0];
                }
            }
        }
        if (l54Var2 == l54Var && Thread.currentThread() != (m = n54Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        px5 px5Var;
        Unsafe unsafe;
        l54 l54Var;
        stb.a.set(null);
        ex.a.putIntVolatile(this, n, 1);
        px5 px5Var2 = pgd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                px5Var = px5Var2;
                if (objectVolatile instanceof cf6) {
                    ((cf6) objectVolatile).b();
                    break;
                } else if (objectVolatile == px5Var) {
                    break;
                } else {
                    cf6 cf6Var = new cf6(8, true);
                    cf6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, cf6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    px5Var2 = px5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    px5Var = px5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, px5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        px5Var2 = px5Var;
                    }
                }
                px5Var2 = px5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            m54 m54Var = (m54) ex.a.getObjectVolatile(this, h);
            if (m54Var != null) {
                synchronized (m54Var) {
                    if (m54Var.b() > 0) {
                        l54Var = m54Var.d(0);
                    } else {
                        l54Var = null;
                    }
                }
                if (l54Var != null) {
                    o(nanoTime, l54Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
