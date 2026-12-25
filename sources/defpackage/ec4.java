package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class ec4 extends zb4 implements ik3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ez.a;
        r = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(ec4.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override
    public yv3 a(long j, dcc dccVar, i23 i23Var) {
        return tg3.a.a(j, dccVar, i23Var);
    }

    @Override
    public final void b(long j, xd1 xd1Var) {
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
            ac4 ac4Var = new ac4(this, j2 + nanoTime, xd1Var);
            t(nanoTime, ac4Var);
            xd1Var.v(new sd1(ac4Var, (byte) 2));
        }
    }

    @Override
    public final void d(i23 i23Var, Runnable runnable) {
        n(runnable);
    }

    @Override
    public final long l() {
        Unsafe unsafe;
        cc4 cc4Var;
        ec4 ec4Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        a36 a36Var = k0e.b;
        long j2 = r;
        if (!m()) {
            o();
            loop0: while (true) {
                unsafe = ez.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                cc4Var = null;
                if (objectVolatile == null) {
                    ec4Var = this;
                    break;
                } else if (objectVolatile instanceof fr6) {
                    fr6 fr6Var = (fr6) objectVolatile;
                    Object d = fr6Var.d();
                    if (d != fr6.e) {
                        Runnable runnable2 = (Runnable) d;
                        ec4Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    fr6 c = fr6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        ec4Var = this;
                        if (!unsafe3.compareAndSwapObject(ec4Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(ec4Var, j2) == objectVolatile) {
                            this = ec4Var;
                        }
                    }
                    this = ec4Var;
                } else {
                    ec4Var = this;
                    if (objectVolatile == a36Var) {
                        break;
                    }
                    do {
                        unsafe2 = ez.a;
                        if (unsafe2.compareAndSwapObject(ec4Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(ec4Var, j2) == objectVolatile);
                    this = ec4Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            lu luVar = ec4Var.e;
            if (luVar == null || luVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(ec4Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof fr6) {
                        long longVolatile = unsafe2.getLongVolatile((fr6) objectVolatile2, fr6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == a36Var) {
                        return Long.MAX_VALUE;
                    }
                }
                dc4 dc4Var = (dc4) unsafe.getObjectVolatile(ec4Var, h);
                if (dc4Var != null) {
                    synchronized (dc4Var) {
                        cc4[] cc4VarArr = dc4Var.a;
                        if (cc4VarArr != null) {
                            cc4Var = cc4VarArr[0];
                        }
                    }
                    if (cc4Var != null) {
                        long nanoTime = cc4Var.a - System.nanoTime();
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
        sg3.w.n(runnable);
    }

    public final void o() {
        cc4 cc4Var;
        cc4 cc4Var2;
        boolean z;
        dc4 dc4Var = (dc4) ez.a.getObjectVolatile(this, h);
        if (dc4Var == null || dc4Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (dc4Var) {
                cc4[] cc4VarArr = dc4Var.a;
                cc4Var = null;
                if (cc4VarArr != null) {
                    cc4Var2 = cc4VarArr[0];
                } else {
                    cc4Var2 = null;
                }
                if (cc4Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - cc4Var2.a >= 0) {
                        z = p(cc4Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        cc4Var = dc4Var.d(0);
                    }
                    continue;
                }
            }
        } while (cc4Var != null);
    }

    public final boolean p(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec4.p(java.lang.Runnable):boolean");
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
            dc4 dc4Var = (dc4) unsafe.getObjectVolatile(this, h);
            if (dc4Var != null && dc4Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fr6) {
                    long longVolatile = unsafe.getLongVolatile((fr6) objectVolatile, fr6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == k0e.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void s(long j, cc4 cc4Var) {
        sg3.w.t(j, cc4Var);
    }

    @Override
    public void shutdown() {
        a36 a36Var;
        Unsafe unsafe;
        cc4 cc4Var;
        mac.a.set(null);
        ez.a.putIntVolatile(this, n, 1);
        a36 a36Var2 = k0e.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ez.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                a36Var = a36Var2;
                if (objectVolatile instanceof fr6) {
                    ((fr6) objectVolatile).b();
                    break;
                } else if (objectVolatile == a36Var) {
                    break;
                } else {
                    fr6 fr6Var = new fr6(8, true);
                    fr6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, fr6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    a36Var2 = a36Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ez.a;
                    a36Var = a36Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, a36Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        a36Var2 = a36Var;
                    }
                }
                a36Var2 = a36Var;
            }
        }
        do {
        } while (l() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            dc4 dc4Var = (dc4) ez.a.getObjectVolatile(this, h);
            if (dc4Var != null) {
                synchronized (dc4Var) {
                    if (dc4Var.b() > 0) {
                        cc4Var = dc4Var.d(0);
                    } else {
                        cc4Var = null;
                    }
                }
                if (cc4Var != null) {
                    s(nanoTime, cc4Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void t(long j, cc4 cc4Var) {
        ec4 ec4Var;
        int c;
        Unsafe unsafe;
        Thread q;
        long j2 = h;
        Unsafe unsafe2 = ez.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            ec4Var = this;
            c = 1;
        } else {
            dc4 dc4Var = (dc4) unsafe2.getObjectVolatile(this, j2);
            if (dc4Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ez.a;
                    ec4Var = this;
                    if (unsafe.compareAndSwapObject(ec4Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(ec4Var, j2) != null) {
                        break;
                    }
                    this = ec4Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(ec4Var, j2);
                objectVolatile.getClass();
                dc4Var = (dc4) objectVolatile;
                unsafe2 = unsafe;
            } else {
                ec4Var = this;
            }
            c = cc4Var.c(j, dc4Var, ec4Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    qac.g("unexpected result");
                    return;
                }
                return;
            }
            ec4Var.s(j, cc4Var);
            return;
        }
        dc4 dc4Var2 = (dc4) unsafe2.getObjectVolatile(ec4Var, j2);
        cc4 cc4Var2 = null;
        if (dc4Var2 != null) {
            synchronized (dc4Var2) {
                cc4[] cc4VarArr = dc4Var2.a;
                if (cc4VarArr != null) {
                    cc4Var2 = cc4VarArr[0];
                }
            }
        }
        if (cc4Var2 == cc4Var && Thread.currentThread() != (q = ec4Var.q())) {
            LockSupport.unpark(q);
        }
    }
}
