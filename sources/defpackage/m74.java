package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class m74 extends h74 implements eg3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = ay.a;
        r = unsafe.objectFieldOffset(m74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(m74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(m74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public nr3 a(long j, w0c w0cVar, qz2 qz2Var) {
        return jd3.a.a(j, w0cVar, qz2Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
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
            i74 i74Var = new i74(this, j2 + nanoTime, gc1Var);
            p(nanoTime, i74Var);
            gc1Var.v(new bc1(i74Var, (byte) 2));
        }
    }

    @Override
    public final void c(qz2 qz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        k74 k74Var;
        m74 m74Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        qv2 qv2Var = rmd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = ay.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                k74Var = null;
                if (objectVolatile == null) {
                    m74Var = this;
                    break;
                } else if (objectVolatile instanceof tj6) {
                    tj6 tj6Var = (tj6) objectVolatile;
                    Object d = tj6Var.d();
                    if (d != tj6.e) {
                        Runnable runnable2 = (Runnable) d;
                        m74Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    tj6 c = tj6Var.c();
                    while (true) {
                        Unsafe unsafe3 = ay.a;
                        m74Var = this;
                        if (!unsafe3.compareAndSwapObject(m74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(m74Var, j2) == objectVolatile) {
                            this = m74Var;
                        }
                    }
                    this = m74Var;
                } else {
                    m74Var = this;
                    if (objectVolatile == qv2Var) {
                        break;
                    }
                    do {
                        unsafe2 = ay.a;
                        if (unsafe2.compareAndSwapObject(m74Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(m74Var, j2) == objectVolatile);
                    this = m74Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            jt jtVar = m74Var.e;
            if (jtVar == null || jtVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(m74Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof tj6) {
                        long longVolatile = unsafe2.getLongVolatile((tj6) objectVolatile2, tj6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == qv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                l74 l74Var = (l74) unsafe.getObjectVolatile(m74Var, h);
                if (l74Var != null) {
                    synchronized (l74Var) {
                        k74[] k74VarArr = l74Var.a;
                        if (k74VarArr != null) {
                            k74Var = k74VarArr[0];
                        }
                    }
                    if (k74Var != null) {
                        long nanoTime = k74Var.a - System.nanoTime();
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
        id3.w.j(runnable);
    }

    public final void k() {
        k74 k74Var;
        k74 k74Var2;
        boolean z;
        l74 l74Var = (l74) ay.a.getObjectVolatile(this, h);
        if (l74Var == null || l74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (l74Var) {
                k74[] k74VarArr = l74Var.a;
                k74Var = null;
                if (k74VarArr != null) {
                    k74Var2 = k74VarArr[0];
                } else {
                    k74Var2 = null;
                }
                if (k74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - k74Var2.a >= 0) {
                        z = l(k74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        k74Var = l74Var.d(0);
                    }
                    continue;
                }
            }
        } while (k74Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m74.l(java.lang.Runnable):boolean");
    }

    public abstract Thread m();

    public final boolean n() {
        boolean z;
        jt jtVar = this.e;
        if (jtVar != null) {
            z = jtVar.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Unsafe unsafe = ay.a;
            l74 l74Var = (l74) unsafe.getObjectVolatile(this, h);
            if (l74Var != null && l74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof tj6) {
                    long longVolatile = unsafe.getLongVolatile((tj6) objectVolatile, tj6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == rmd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, k74 k74Var) {
        id3.w.p(j, k74Var);
    }

    public final void p(long j, k74 k74Var) {
        m74 m74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = ay.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            m74Var = this;
            c = 1;
        } else {
            l74 l74Var = (l74) unsafe2.getObjectVolatile(this, j2);
            if (l74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = ay.a;
                    m74Var = this;
                    if (unsafe.compareAndSwapObject(m74Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(m74Var, j2) != null) {
                        break;
                    }
                    this = m74Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(m74Var, j2);
                objectVolatile.getClass();
                l74Var = (l74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                m74Var = this;
            }
            c = k74Var.c(j, l74Var, m74Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    xpb.d("unexpected result");
                    return;
                }
                return;
            }
            m74Var.o(j, k74Var);
            return;
        }
        l74 l74Var2 = (l74) unsafe2.getObjectVolatile(m74Var, j2);
        k74 k74Var2 = null;
        if (l74Var2 != null) {
            synchronized (l74Var2) {
                k74[] k74VarArr = l74Var2.a;
                if (k74VarArr != null) {
                    k74Var2 = k74VarArr[0];
                }
            }
        }
        if (k74Var2 == k74Var && Thread.currentThread() != (m = m74Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        qv2 qv2Var;
        Unsafe unsafe;
        k74 k74Var;
        mzb.a.set(null);
        ay.a.putIntVolatile(this, n, 1);
        qv2 qv2Var2 = rmd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = ay.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                qv2Var = qv2Var2;
                if (objectVolatile instanceof tj6) {
                    ((tj6) objectVolatile).b();
                    break;
                } else if (objectVolatile == qv2Var) {
                    break;
                } else {
                    tj6 tj6Var = new tj6(8, true);
                    tj6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = ay.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, tj6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    qv2Var2 = qv2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    qv2Var = qv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, qv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        qv2Var2 = qv2Var;
                    }
                }
                qv2Var2 = qv2Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            l74 l74Var = (l74) ay.a.getObjectVolatile(this, h);
            if (l74Var != null) {
                synchronized (l74Var) {
                    if (l74Var.b() > 0) {
                        k74Var = l74Var.d(0);
                    } else {
                        k74Var = null;
                    }
                }
                if (k74Var != null) {
                    o(nanoTime, k74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
