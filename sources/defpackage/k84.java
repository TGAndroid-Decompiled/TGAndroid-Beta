package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class k84 extends f84 implements gh3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ny.a;
        r = unsafe.objectFieldOffset(k84.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(k84.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(k84.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public ts3 a(long j, tne tneVar, hz2 hz2Var) {
        return qd3.a.a(j, tneVar, hz2Var);
    }

    @Override
    public final void b(long j, lc1 lc1Var) {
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
            g84 g84Var = new g84(this, j2 + nanoTime, lc1Var);
            t(nanoTime, g84Var);
            lc1Var.v(new gc1(g84Var, (byte) 2));
        }
    }

    @Override
    public final void d(hz2 hz2Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        i84 i84Var;
        k84 k84Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        lv2 lv2Var = qbg.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ny.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                i84Var = null;
                if (objectVolatile == null) {
                    k84Var = this;
                    break;
                } else if (objectVolatile instanceof uk6) {
                    uk6 uk6Var = (uk6) objectVolatile;
                    Object d = uk6Var.d();
                    if (d != uk6.e) {
                        Runnable runnable2 = (Runnable) d;
                        k84Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    uk6 c = uk6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        k84Var = this;
                        if (!unsafe3.compareAndSwapObject(k84Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(k84Var, j2) == objectVolatile) {
                            this = k84Var;
                        }
                    }
                    this = k84Var;
                } else {
                    k84Var = this;
                    if (objectVolatile == lv2Var) {
                        break;
                    }
                    do {
                        unsafe2 = ny.a;
                        if (unsafe2.compareAndSwapObject(k84Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(k84Var, j2) == objectVolatile);
                    this = k84Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            vt vtVar = k84Var.e;
            if (vtVar == null || vtVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(k84Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof uk6) {
                        long longVolatile = unsafe2.getLongVolatile((uk6) objectVolatile2, uk6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == lv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                j84 j84Var = (j84) unsafe.getObjectVolatile(k84Var, h);
                if (j84Var != null) {
                    synchronized (j84Var) {
                        i84[] i84VarArr = j84Var.a;
                        if (i84VarArr != null) {
                            i84Var = i84VarArr[0];
                        }
                    }
                    if (i84Var != null) {
                        long nanoTime = i84Var.a - System.nanoTime();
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
        pd3.w.n(runnable);
    }

    public final void o() {
        i84 i84Var;
        i84 i84Var2;
        boolean z;
        j84 j84Var = (j84) ny.a.getObjectVolatile(this, h);
        if (j84Var == null || j84Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (j84Var) {
                i84[] i84VarArr = j84Var.a;
                i84Var = null;
                if (i84VarArr != null) {
                    i84Var2 = i84VarArr[0];
                } else {
                    i84Var2 = null;
                }
                if (i84Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - i84Var2.a >= 0) {
                        z = p(i84Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        i84Var = j84Var.d(0);
                    }
                    continue;
                }
            }
        } while (i84Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k84.p(java.lang.Runnable):boolean");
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
            j84 j84Var = (j84) unsafe.getObjectVolatile(this, h);
            if (j84Var != null && j84Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uk6) {
                    long longVolatile = unsafe.getLongVolatile((uk6) objectVolatile, uk6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == qbg.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, i84 i84Var) {
        pd3.w.t(j, i84Var);
    }

    @Override
    public void shutdown() {
        lv2 lv2Var;
        Unsafe unsafe;
        i84 i84Var;
        eme.a.set(null);
        ny.a.putIntVolatile(this, n, 1);
        lv2 lv2Var2 = qbg.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                lv2Var = lv2Var2;
                if (objectVolatile instanceof uk6) {
                    ((uk6) objectVolatile).b();
                    break;
                } else if (objectVolatile == lv2Var) {
                    break;
                } else {
                    uk6 uk6Var = new uk6(8, true);
                    uk6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, uk6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    lv2Var2 = lv2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    lv2Var = lv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, lv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        lv2Var2 = lv2Var;
                    }
                }
                lv2Var2 = lv2Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            j84 j84Var = (j84) ny.a.getObjectVolatile(this, h);
            if (j84Var != null) {
                synchronized (j84Var) {
                    if (j84Var.b() > 0) {
                        i84Var = j84Var.d(0);
                    } else {
                        i84Var = null;
                    }
                }
                if (i84Var != null) {
                    s(nanoTime, i84Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, i84 i84Var) {
        k84 k84Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ny.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            k84Var = this;
            c = 1;
        } else {
            j84 j84Var = (j84) unsafe2.getObjectVolatile(this, j2);
            if (j84Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ny.a;
                    k84Var = this;
                    if (unsafe.compareAndSwapObject(k84Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(k84Var, j2) != null) {
                        break;
                    }
                    this = k84Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(k84Var, j2);
                objectVolatile.getClass();
                j84Var = (j84) objectVolatile;
                unsafe2 = unsafe;
            } else {
                k84Var = this;
            }
            c = i84Var.c(j, j84Var, k84Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    vce.b("unexpected result");
                    return;
                }
                return;
            }
            k84Var.s(j, i84Var);
            return;
        }
        j84 j84Var2 = (j84) unsafe2.getObjectVolatile(k84Var, j2);
        i84 i84Var2 = null;
        if (j84Var2 != null) {
            synchronized (j84Var2) {
                i84[] i84VarArr = j84Var2.a;
                if (i84VarArr != null) {
                    i84Var2 = i84VarArr[0];
                }
            }
        }
        if (i84Var2 == i84Var && Thread.currentThread() != (q = k84Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
