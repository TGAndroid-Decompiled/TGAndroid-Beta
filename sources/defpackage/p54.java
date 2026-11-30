package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class p54 extends k54 implements he3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ex.a;
        r = unsafe.objectFieldOffset(p54.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(p54.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(p54.class.getDeclaredField("_isCompleted$volatile"));
    }

    public rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        return nb3.a.a(j, kwbVar, xx2Var);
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
            l54 l54Var = new l54(this, j2 + nanoTime, xa1Var);
            p(nanoTime, l54Var);
            xa1Var.v(new sa1(l54Var, (byte) 2));
        }
    }

    @Override
    public final void c(xx2 xx2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        n54 n54Var;
        p54 p54Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        sy5 sy5Var = hid.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ex.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                n54Var = null;
                if (objectVolatile == null) {
                    p54Var = this;
                    break;
                } else if (objectVolatile instanceof hg6) {
                    hg6 hg6Var = (hg6) objectVolatile;
                    Object d = hg6Var.d();
                    if (d != hg6.e) {
                        Runnable runnable2 = (Runnable) d;
                        p54Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    hg6 c = hg6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        p54Var = this;
                        if (!unsafe3.compareAndSwapObject(p54Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(p54Var, j2) == objectVolatile) {
                            this = p54Var;
                        }
                    }
                    this = p54Var;
                } else {
                    p54Var = this;
                    if (objectVolatile == sy5Var) {
                        break;
                    }
                    do {
                        unsafe2 = ex.a;
                        if (unsafe2.compareAndSwapObject(p54Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(p54Var, j2) == objectVolatile);
                    this = p54Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            ks ksVar = p54Var.e;
            if (ksVar == null || ksVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(p54Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof hg6) {
                        long longVolatile = unsafe2.getLongVolatile((hg6) objectVolatile2, hg6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == sy5Var) {
                        return Long.MAX_VALUE;
                    }
                }
                o54 o54Var = (o54) unsafe.getObjectVolatile(p54Var, h);
                if (o54Var != null) {
                    synchronized (o54Var) {
                        n54[] n54VarArr = o54Var.a;
                        if (n54VarArr != null) {
                            n54Var = n54VarArr[0];
                        }
                    }
                    if (n54Var != null) {
                        long nanoTime = n54Var.a - System.nanoTime();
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
        mb3.w.j(runnable);
    }

    public final void k() {
        n54 n54Var;
        n54 n54Var2;
        boolean z;
        o54 o54Var = (o54) ex.a.getObjectVolatile(this, h);
        if (o54Var == null || o54Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (o54Var) {
                n54[] n54VarArr = o54Var.a;
                n54Var = null;
                if (n54VarArr != null) {
                    n54Var2 = n54VarArr[0];
                } else {
                    n54Var2 = null;
                }
                if (n54Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - n54Var2.a >= 0) {
                        z = l(n54Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        n54Var = o54Var.d(0);
                    }
                    continue;
                }
            }
        } while (n54Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p54.l(java.lang.Runnable):boolean");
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
            o54 o54Var = (o54) unsafe.getObjectVolatile(this, h);
            if (o54Var != null && o54Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof hg6) {
                    long longVolatile = unsafe.getLongVolatile((hg6) objectVolatile, hg6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == hid.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, n54 n54Var) {
        mb3.w.p(j, n54Var);
    }

    public final void p(long j, n54 n54Var) {
        p54 p54Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ex.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            p54Var = this;
            c = 1;
        } else {
            o54 o54Var = (o54) unsafe2.getObjectVolatile(this, j2);
            if (o54Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ex.a;
                    p54Var = this;
                    if (unsafe.compareAndSwapObject(p54Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(p54Var, j2) != null) {
                        break;
                    }
                    this = p54Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(p54Var, j2);
                objectVolatile.getClass();
                o54Var = (o54) objectVolatile;
                unsafe2 = unsafe;
            } else {
                p54Var = this;
            }
            c = n54Var.c(j, o54Var, p54Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    llb.g("unexpected result");
                    return;
                }
                return;
            }
            p54Var.o(j, n54Var);
            return;
        }
        o54 o54Var2 = (o54) unsafe2.getObjectVolatile(p54Var, j2);
        n54 n54Var2 = null;
        if (o54Var2 != null) {
            synchronized (o54Var2) {
                n54[] n54VarArr = o54Var2.a;
                if (n54VarArr != null) {
                    n54Var2 = n54VarArr[0];
                }
            }
        }
        if (n54Var2 == n54Var && Thread.currentThread() != (m = p54Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        sy5 sy5Var;
        Unsafe unsafe;
        n54 n54Var;
        avb.a.set(null);
        ex.a.putIntVolatile(this, n, 1);
        sy5 sy5Var2 = hid.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                sy5Var = sy5Var2;
                if (objectVolatile instanceof hg6) {
                    ((hg6) objectVolatile).b();
                    break;
                } else if (objectVolatile == sy5Var) {
                    break;
                } else {
                    hg6 hg6Var = new hg6(8, true);
                    hg6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, hg6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    sy5Var2 = sy5Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ex.a;
                    sy5Var = sy5Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, sy5Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        sy5Var2 = sy5Var;
                    }
                }
                sy5Var2 = sy5Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            o54 o54Var = (o54) ex.a.getObjectVolatile(this, h);
            if (o54Var != null) {
                synchronized (o54Var) {
                    if (o54Var.b() > 0) {
                        n54Var = o54Var.d(0);
                    } else {
                        n54Var = null;
                    }
                }
                if (n54Var != null) {
                    o(nanoTime, n54Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
