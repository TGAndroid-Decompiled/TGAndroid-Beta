package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class gc4 extends bc4 implements kk3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ez.a;
        r = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(gc4.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public aw3 a(long j, ndc ndcVar, k23 k23Var) {
        return vg3.a.a(j, ndcVar, k23Var);
    }

    @Override
    public final void b(long j, zd1 zd1Var) {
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
            cc4 cc4Var = new cc4(this, j2 + nanoTime, zd1Var);
            t(nanoTime, cc4Var);
            zd1Var.v(new ud1(cc4Var, (byte) 2));
        }
    }

    @Override
    public final void d(k23 k23Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        ec4 ec4Var;
        gc4 gc4Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        e36 e36Var = q1e.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ez.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                ec4Var = null;
                if (objectVolatile == null) {
                    gc4Var = this;
                    break;
                } else if (objectVolatile instanceof ir6) {
                    ir6 ir6Var = (ir6) objectVolatile;
                    Object d = ir6Var.d();
                    if (d != ir6.e) {
                        Runnable runnable2 = (Runnable) d;
                        gc4Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    ir6 c = ir6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        gc4Var = this;
                        if (!unsafe3.compareAndSwapObject(gc4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(gc4Var, j2) == objectVolatile) {
                            this = gc4Var;
                        }
                    }
                    this = gc4Var;
                } else {
                    gc4Var = this;
                    if (objectVolatile == e36Var) {
                        break;
                    }
                    do {
                        unsafe2 = ez.a;
                        if (unsafe2.compareAndSwapObject(gc4Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(gc4Var, j2) == objectVolatile);
                    this = gc4Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lu luVar = gc4Var.e;
            if (luVar == null || luVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(gc4Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ir6) {
                        long longVolatile = unsafe2.getLongVolatile((ir6) objectVolatile2, ir6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == e36Var) {
                        return Long.MAX_VALUE;
                    }
                }
                fc4 fc4Var = (fc4) unsafe.getObjectVolatile(gc4Var, h);
                if (fc4Var != null) {
                    synchronized (fc4Var) {
                        ec4[] ec4VarArr = fc4Var.a;
                        if (ec4VarArr != null) {
                            ec4Var = ec4VarArr[0];
                        }
                    }
                    if (ec4Var != null) {
                        long nanoTime = ec4Var.a - System.nanoTime();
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
        ug3.w.n(runnable);
    }

    public final void o() {
        ec4 ec4Var;
        ec4 ec4Var2;
        boolean z;
        fc4 fc4Var = (fc4) ez.a.getObjectVolatile(this, h);
        if (fc4Var == null || fc4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (fc4Var) {
                ec4[] ec4VarArr = fc4Var.a;
                ec4Var = null;
                if (ec4VarArr != null) {
                    ec4Var2 = ec4VarArr[0];
                } else {
                    ec4Var2 = null;
                }
                if (ec4Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - ec4Var2.a >= 0) {
                        z = p(ec4Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        ec4Var = fc4Var.d(0);
                    }
                    continue;
                }
            }
        } while (ec4Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc4.p(java.lang.Runnable):boolean");
    }

    public abstract Thread q();

    public final boolean r() {
        boolean z;
        lu luVar = this.e;
        if (luVar != null) {
            z = luVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = ez.a;
            fc4 fc4Var = (fc4) unsafe.getObjectVolatile(this, h);
            if (fc4Var != null && fc4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ir6) {
                    long longVolatile = unsafe.getLongVolatile((ir6) objectVolatile, ir6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == q1e.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, ec4 ec4Var) {
        ug3.w.t(j, ec4Var);
    }

    @Override
    public void shutdown() {
        e36 e36Var;
        Unsafe unsafe;
        ec4 ec4Var;
        vbc.a.set(null);
        ez.a.putIntVolatile(this, n, 1);
        e36 e36Var2 = q1e.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                e36Var = e36Var2;
                if (objectVolatile instanceof ir6) {
                    ((ir6) objectVolatile).b();
                    break;
                } else if (objectVolatile == e36Var) {
                    break;
                } else {
                    ir6 ir6Var = new ir6(8, true);
                    ir6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, ir6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    e36Var2 = e36Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    e36Var = e36Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, e36Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        e36Var2 = e36Var;
                    }
                }
                e36Var2 = e36Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            fc4 fc4Var = (fc4) ez.a.getObjectVolatile(this, h);
            if (fc4Var != null) {
                synchronized (fc4Var) {
                    if (fc4Var.b() > 0) {
                        ec4Var = fc4Var.d(0);
                    } else {
                        ec4Var = null;
                    }
                }
                if (ec4Var != null) {
                    s(nanoTime, ec4Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, ec4 ec4Var) {
        gc4 gc4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ez.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            gc4Var = this;
            c = 1;
        } else {
            fc4 fc4Var = (fc4) unsafe2.getObjectVolatile(this, j2);
            if (fc4Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ez.a;
                    gc4Var = this;
                    if (unsafe.compareAndSwapObject(gc4Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(gc4Var, j2) != null) {
                        break;
                    }
                    this = gc4Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(gc4Var, j2);
                objectVolatile.getClass();
                fc4Var = (fc4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                gc4Var = this;
            }
            c = ec4Var.c(j, fc4Var, gc4Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    w5c.h("unexpected result");
                    return;
                }
                return;
            }
            gc4Var.s(j, ec4Var);
            return;
        }
        fc4 fc4Var2 = (fc4) unsafe2.getObjectVolatile(gc4Var, j2);
        ec4 ec4Var2 = null;
        if (fc4Var2 != null) {
            synchronized (fc4Var2) {
                ec4[] ec4VarArr = fc4Var2.a;
                if (ec4VarArr != null) {
                    ec4Var2 = ec4VarArr[0];
                }
            }
        }
        if (ec4Var2 == ec4Var && Thread.currentThread() != (q = gc4Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
