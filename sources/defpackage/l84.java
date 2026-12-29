package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class l84 extends g84 implements hh3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ny.a;
        r = unsafe.objectFieldOffset(l84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(l84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(l84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        return rd3.a.a(j, uqeVar, jz2Var);
    }

    @Override
    public final void b(long j, mc1 mc1Var) {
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
            h84 h84Var = new h84(this, j2 + nanoTime, mc1Var);
            t(nanoTime, h84Var);
            mc1Var.v(new hc1(h84Var, (byte) 2));
        }
    }

    @Override
    public final void d(jz2 jz2Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        j84 j84Var;
        l84 l84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        mv2 mv2Var = cfg.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ny.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                j84Var = null;
                if (objectVolatile == null) {
                    l84Var = this;
                    break;
                } else if (objectVolatile instanceof pl6) {
                    pl6 pl6Var = (pl6) objectVolatile;
                    Object d = pl6Var.d();
                    if (d != pl6.e) {
                        Runnable runnable2 = (Runnable) d;
                        l84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    pl6 c = pl6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        l84Var = this;
                        if (!unsafe3.compareAndSwapObject(l84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(l84Var, j2) == objectVolatile) {
                            this = l84Var;
                        }
                    }
                    this = l84Var;
                } else {
                    l84Var = this;
                    if (objectVolatile == mv2Var) {
                        break;
                    }
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(l84Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(l84Var, j2) == objectVolatile);
                    this = l84Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            vt vtVar = l84Var.e;
            if (vtVar == null || vtVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(l84Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof pl6) {
                        long longVolatile = unsafe2.getLongVolatile((pl6) objectVolatile2, pl6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == mv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                k84 k84Var = (k84) unsafe.getObjectVolatile(l84Var, h);
                if (k84Var != null) {
                    synchronized (k84Var) {
                        j84[] j84VarArr = k84Var.a;
                        if (j84VarArr != null) {
                            j84Var = j84VarArr[0];
                        }
                    }
                    if (j84Var != null) {
                        long nanoTime = j84Var.a - System.nanoTime();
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
        qd3.w.n(runnable);
    }

    public final void o() {
        j84 j84Var;
        j84 j84Var2;
        boolean z;
        k84 k84Var = (k84) ny.a.getObjectVolatile(this, h);
        if (k84Var == null || k84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (k84Var) {
                j84[] j84VarArr = k84Var.a;
                j84Var = null;
                if (j84VarArr != null) {
                    j84Var2 = j84VarArr[0];
                } else {
                    j84Var2 = null;
                }
                if (j84Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - j84Var2.a >= 0) {
                        z = p(j84Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        j84Var = k84Var.d(0);
                    }
                    continue;
                }
            }
        } while (j84Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l84.p(java.lang.Runnable):boolean");
    }

    public abstract Thread q();

    public final boolean r() {
        boolean z;
        vt vtVar = this.e;
        if (vtVar != null) {
            z = vtVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = ny.a;
            k84 k84Var = (k84) unsafe.getObjectVolatile(this, h);
            if (k84Var != null && k84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof pl6) {
                    long longVolatile = unsafe.getLongVolatile((pl6) objectVolatile, pl6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == cfg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, j84 j84Var) {
        qd3.w.t(j, j84Var);
    }

    @Override
    public void shutdown() {
        mv2 mv2Var;
        Unsafe unsafe;
        j84 j84Var;
        cpe.a.set(null);
        ny.a.putIntVolatile(this, n, 1);
        mv2 mv2Var2 = cfg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                mv2Var = mv2Var2;
                if (objectVolatile instanceof pl6) {
                    ((pl6) objectVolatile).b();
                    break;
                } else if (objectVolatile == mv2Var) {
                    break;
                } else {
                    pl6 pl6Var = new pl6(8, true);
                    pl6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, pl6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    mv2Var2 = mv2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    mv2Var = mv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, mv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        mv2Var2 = mv2Var;
                    }
                }
                mv2Var2 = mv2Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            k84 k84Var = (k84) ny.a.getObjectVolatile(this, h);
            if (k84Var != null) {
                synchronized (k84Var) {
                    if (k84Var.b() > 0) {
                        j84Var = k84Var.d(0);
                    } else {
                        j84Var = null;
                    }
                }
                if (j84Var != null) {
                    s(nanoTime, j84Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, j84 j84Var) {
        l84 l84Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ny.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            l84Var = this;
            c = 1;
        } else {
            k84 k84Var = (k84) unsafe2.getObjectVolatile(this, j2);
            if (k84Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ny.a;
                    l84Var = this;
                    if (unsafe.compareAndSwapObject(l84Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(l84Var, j2) != null) {
                        break;
                    }
                    this = l84Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(l84Var, j2);
                objectVolatile.getClass();
                k84Var = (k84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                l84Var = this;
            }
            c = j84Var.c(j, k84Var, l84Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    rfe.b("unexpected result");
                    return;
                }
                return;
            }
            l84Var.s(j, j84Var);
            return;
        }
        k84 k84Var2 = (k84) unsafe2.getObjectVolatile(l84Var, j2);
        j84 j84Var2 = null;
        if (k84Var2 != null) {
            synchronized (k84Var2) {
                j84[] j84VarArr = k84Var2.a;
                if (j84VarArr != null) {
                    j84Var2 = j84VarArr[0];
                }
            }
        }
        if (j84Var2 == j84Var && Thread.currentThread() != (q = l84Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
