package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class g74 extends b74 implements wf3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = rx.a;
        r = unsafe.objectFieldOffset(g74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(g74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(g74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public gr3 a(long j, kyb kybVar, kz2 kz2Var) {
        return bd3.a.a(j, kybVar, kz2Var);
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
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
            c74 c74Var = new c74(this, j2 + nanoTime, wb1Var);
            p(nanoTime, c74Var);
            wb1Var.v(new rb1(c74Var, (byte) 2));
        }
    }

    @Override
    public final void c(kz2 kz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        e74 e74Var;
        g74 g74Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        ju5 ju5Var = kkd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = rx.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                e74Var = null;
                if (objectVolatile == null) {
                    g74Var = this;
                    break;
                } else if (objectVolatile instanceof ai6) {
                    ai6 ai6Var = (ai6) objectVolatile;
                    Object d = ai6Var.d();
                    if (d != ai6.e) {
                        Runnable runnable2 = (Runnable) d;
                        g74Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    ai6 c = ai6Var.c();
                    while (true) {
                        Unsafe unsafe3 = rx.a;
                        g74Var = this;
                        if (!unsafe3.compareAndSwapObject(g74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(g74Var, j2) == objectVolatile) {
                            this = g74Var;
                        }
                    }
                    this = g74Var;
                } else {
                    g74Var = this;
                    if (objectVolatile == ju5Var) {
                        break;
                    }
                    do {
                        unsafe2 = rx.a;
                        if (unsafe2.compareAndSwapObject(g74Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(g74Var, j2) == objectVolatile);
                    this = g74Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            xs xsVar = g74Var.e;
            if (xsVar == null || xsVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(g74Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof ai6) {
                        long longVolatile = unsafe2.getLongVolatile((ai6) objectVolatile2, ai6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ju5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                f74 f74Var = (f74) unsafe.getObjectVolatile(g74Var, h);
                if (f74Var != null) {
                    synchronized (f74Var) {
                        e74[] e74VarArr = f74Var.a;
                        if (e74VarArr != null) {
                            e74Var = e74VarArr[0];
                        }
                    }
                    if (e74Var != null) {
                        long nanoTime = e74Var.a - System.nanoTime();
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
        ad3.w.j(runnable);
    }

    public final void k() {
        e74 e74Var;
        e74 e74Var2;
        boolean z;
        f74 f74Var = (f74) rx.a.getObjectVolatile(this, h);
        if (f74Var == null || f74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (f74Var) {
                e74[] e74VarArr = f74Var.a;
                e74Var = null;
                if (e74VarArr != null) {
                    e74Var2 = e74VarArr[0];
                } else {
                    e74Var2 = null;
                }
                if (e74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - e74Var2.a >= 0) {
                        z = l(e74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        e74Var = f74Var.d(0);
                    }
                    continue;
                }
            }
        } while (e74Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g74.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        xs xsVar = this.e;
        if (xsVar != null) {
            z = xsVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = rx.a;
            f74 f74Var = (f74) unsafe.getObjectVolatile(this, h);
            if (f74Var != null && f74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof ai6) {
                    long longVolatile = unsafe.getLongVolatile((ai6) objectVolatile, ai6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == kkd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, e74 e74Var) {
        ad3.w.p(j, e74Var);
    }

    public final void p(long j, e74 e74Var) {
        g74 g74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = rx.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            g74Var = this;
            c = 1;
        } else {
            f74 f74Var = (f74) unsafe2.getObjectVolatile(this, j2);
            if (f74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = rx.a;
                    g74Var = this;
                    if (unsafe.compareAndSwapObject(g74Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(g74Var, j2) != null) {
                        break;
                    }
                    this = g74Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(g74Var, j2);
                objectVolatile.getClass();
                f74Var = (f74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                g74Var = this;
            }
            c = e74Var.c(j, f74Var, g74Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    knb.g("unexpected result");
                    return;
                }
                return;
            }
            g74Var.o(j, e74Var);
            return;
        }
        f74 f74Var2 = (f74) unsafe2.getObjectVolatile(g74Var, j2);
        e74 e74Var2 = null;
        if (f74Var2 != null) {
            synchronized (f74Var2) {
                e74[] e74VarArr = f74Var2.a;
                if (e74VarArr != null) {
                    e74Var2 = e74VarArr[0];
                }
            }
        }
        if (e74Var2 == e74Var && Thread.currentThread() != (m = g74Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        ju5 ju5Var;
        Unsafe unsafe;
        e74 e74Var;
        zwb.a.set(null);
        rx.a.putIntVolatile(this, n, 1);
        ju5 ju5Var2 = kkd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                ju5Var = ju5Var2;
                if (objectVolatile instanceof ai6) {
                    ((ai6) objectVolatile).b();
                    break;
                } else if (objectVolatile == ju5Var) {
                    break;
                } else {
                    ai6 ai6Var = new ai6(8, true);
                    ai6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = rx.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, ai6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    ju5Var2 = ju5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = rx.a;
                    ju5Var = ju5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, ju5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        ju5Var2 = ju5Var;
                    }
                }
                ju5Var2 = ju5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            f74 f74Var = (f74) rx.a.getObjectVolatile(this, h);
            if (f74Var != null) {
                synchronized (f74Var) {
                    if (f74Var.b() > 0) {
                        e74Var = f74Var.d(0);
                    } else {
                        e74Var = null;
                    }
                }
                if (e74Var != null) {
                    o(nanoTime, e74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
