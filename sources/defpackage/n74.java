package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;
public abstract class n74 extends i74 implements fg3 {
    public static final long h;
    public static final long n;
    public static final long r;
    public static final int s = 0;
    private volatile Object _delayed$volatile;
    private volatile int _isCompleted$volatile = 0;
    private volatile Object _queue$volatile;

    static {
        Unsafe unsafe = cy.a;
        r = unsafe.objectFieldOffset(n74.class.getDeclaredField("_queue$volatile"));
        h = unsafe.objectFieldOffset(n74.class.getDeclaredField("_delayed$volatile"));
        n = unsafe.objectFieldOffset(n74.class.getDeclaredField("_isCompleted$volatile"));
    }

    public or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        return ld3.a.a(j, b1cVar, tz2Var);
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
            j74 j74Var = new j74(this, j2 + nanoTime, gc1Var);
            p(nanoTime, j74Var);
            gc1Var.v(new bc1(j74Var, (byte) 2));
        }
    }

    @Override
    public final void c(tz2 tz2Var, Runnable runnable) {
        j(runnable);
    }

    @Override
    public final long h() {
        Unsafe unsafe;
        l74 l74Var;
        n74 n74Var;
        Unsafe unsafe2;
        Runnable runnable;
        long j;
        sv2 sv2Var = ymd.b;
        long j2 = r;
        if (!i()) {
            k();
            loop0: while (true) {
                unsafe = cy.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j2);
                l74Var = null;
                if (objectVolatile == null) {
                    n74Var = this;
                    break;
                } else if (objectVolatile instanceof uj6) {
                    uj6 uj6Var = (uj6) objectVolatile;
                    Object d = uj6Var.d();
                    if (d != uj6.e) {
                        Runnable runnable2 = (Runnable) d;
                        n74Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    uj6 c = uj6Var.c();
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        n74Var = this;
                        if (!unsafe3.compareAndSwapObject(n74Var, r, objectVolatile, c) && unsafe3.getObjectVolatile(n74Var, j2) == objectVolatile) {
                            this = n74Var;
                        }
                    }
                    this = n74Var;
                } else {
                    n74Var = this;
                    if (objectVolatile == sv2Var) {
                        break;
                    }
                    do {
                        unsafe2 = cy.a;
                        if (unsafe2.compareAndSwapObject(n74Var, r, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(n74Var, j2) == objectVolatile);
                    this = n74Var;
                }
            }
            unsafe2 = unsafe;
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            jt jtVar = n74Var.e;
            if (jtVar == null || jtVar.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(n74Var, j2);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof uj6) {
                        long longVolatile = unsafe2.getLongVolatile((uj6) objectVolatile2, uj6.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == sv2Var) {
                        return Long.MAX_VALUE;
                    }
                }
                m74 m74Var = (m74) unsafe.getObjectVolatile(n74Var, h);
                if (m74Var != null) {
                    synchronized (m74Var) {
                        l74[] l74VarArr = m74Var.a;
                        if (l74VarArr != null) {
                            l74Var = l74VarArr[0];
                        }
                    }
                    if (l74Var != null) {
                        long nanoTime = l74Var.a - System.nanoTime();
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
        kd3.w.j(runnable);
    }

    public final void k() {
        l74 l74Var;
        l74 l74Var2;
        boolean z;
        m74 m74Var = (m74) cy.a.getObjectVolatile(this, h);
        if (m74Var == null || m74Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (m74Var) {
                l74[] l74VarArr = m74Var.a;
                l74Var = null;
                if (l74VarArr != null) {
                    l74Var2 = l74VarArr[0];
                } else {
                    l74Var2 = null;
                }
                if (l74Var2 == null) {
                    continue;
                } else {
                    if (nanoTime - l74Var2.a >= 0) {
                        z = l(l74Var2);
                    } else {
                        z = false;
                    }
                    if (z) {
                        l74Var = m74Var.d(0);
                    }
                    continue;
                }
            }
        } while (l74Var != null);
    }

    public final boolean l(java.lang.Runnable r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n74.l(java.lang.Runnable):boolean");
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
            Unsafe unsafe = cy.a;
            m74 m74Var = (m74) unsafe.getObjectVolatile(this, h);
            if (m74Var != null && m74Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, r);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uj6) {
                    long longVolatile = unsafe.getLongVolatile((uj6) objectVolatile, uj6.g);
                    if (((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                } else if (objectVolatile == ymd.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void o(long j, l74 l74Var) {
        kd3.w.p(j, l74Var);
    }

    public final void p(long j, l74 l74Var) {
        n74 n74Var;
        int c;
        Unsafe unsafe;
        Thread m;
        long j2 = h;
        Unsafe unsafe2 = cy.a;
        if (unsafe2.getIntVolatile(this, n) != 0) {
            n74Var = this;
            c = 1;
        } else {
            m74 m74Var = (m74) unsafe2.getObjectVolatile(this, j2);
            if (m74Var == null) {
                ?? obj = new Object();
                obj.c = j;
                while (true) {
                    unsafe = cy.a;
                    n74Var = this;
                    if (unsafe.compareAndSwapObject(n74Var, h, (Object) null, (Object) obj) || unsafe.getObjectVolatile(n74Var, j2) != null) {
                        break;
                    }
                    this = n74Var;
                }
                Object objectVolatile = unsafe.getObjectVolatile(n74Var, j2);
                objectVolatile.getClass();
                m74Var = (m74) objectVolatile;
                unsafe2 = unsafe;
            } else {
                n74Var = this;
            }
            c = l74Var.c(j, m74Var, n74Var);
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    bqb.d("unexpected result");
                    return;
                }
                return;
            }
            n74Var.o(j, l74Var);
            return;
        }
        m74 m74Var2 = (m74) unsafe2.getObjectVolatile(n74Var, j2);
        l74 l74Var2 = null;
        if (m74Var2 != null) {
            synchronized (m74Var2) {
                l74[] l74VarArr = m74Var2.a;
                if (l74VarArr != null) {
                    l74Var2 = l74VarArr[0];
                }
            }
        }
        if (l74Var2 == l74Var && Thread.currentThread() != (m = n74Var.m())) {
            LockSupport.unpark(m);
        }
    }

    @Override
    public void shutdown() {
        sv2 sv2Var;
        Unsafe unsafe;
        l74 l74Var;
        rzb.a.set(null);
        cy.a.putIntVolatile(this, n, 1);
        sv2 sv2Var2 = ymd.b;
        long j = r;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                sv2Var = sv2Var2;
                if (objectVolatile instanceof uj6) {
                    ((uj6) objectVolatile).b();
                    break;
                } else if (objectVolatile == sv2Var) {
                    break;
                } else {
                    uj6 uj6Var = new uj6(8, true);
                    uj6Var.a((Runnable) objectVolatile);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(this, r, objectVolatile, uj6Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    sv2Var2 = sv2Var;
                }
            } else {
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    sv2Var = sv2Var2;
                    if (unsafe2.compareAndSwapObject(this, r, (Object) null, sv2Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) == null) {
                        sv2Var2 = sv2Var;
                    }
                }
                sv2Var2 = sv2Var;
            }
        }
        do {
        } while (h() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            m74 m74Var = (m74) cy.a.getObjectVolatile(this, h);
            if (m74Var != null) {
                synchronized (m74Var) {
                    if (m74Var.b() > 0) {
                        l74Var = m74Var.d(0);
                    } else {
                        l74Var = null;
                    }
                }
                if (l74Var != null) {
                    o(nanoTime, l74Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
