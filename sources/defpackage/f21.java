package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class f21 implements hg1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(f21.class, "sendersAndCloseStatus$volatile");
    public static final AtomicLongFieldUpdater c;
    public static final AtomicLongFieldUpdater d;
    public static final AtomicLongFieldUpdater e;
    public static final AtomicReferenceFieldUpdater f;
    public static final long h;
    public static final long n;
    public static final long r;
    public static final long s;
    public static final long w;
    public static final long x;
    public static final long y;
    private volatile Object _closeCause$volatile;
    public final int a;
    private volatile long bufferEnd$volatile;
    private volatile Object bufferEndSegment$volatile;
    private volatile Object closeHandler$volatile;
    private volatile long completedExpandBuffersAndPauseFlag$volatile;
    private volatile Object receiveSegment$volatile;
    private volatile long receivers$volatile;
    private volatile Object sendSegment$volatile;
    private volatile long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = cy.a;
        F = unsafe.objectFieldOffset(f21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(f21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(f21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(f21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(f21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(f21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(f21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(f21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(f21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(f21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(f21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(f21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(f21.class.getDeclaredField("closeHandler$volatile"));
    }

    public f21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            zk1 zk1Var = h21.a;
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    j = i;
                } else {
                    j = Long.MAX_VALUE;
                }
            } else {
                j = 0;
            }
            this.bufferEnd$volatile = j;
            this.completedExpandBuffersAndPauseFlag$volatile = j();
            zk1 zk1Var2 = new zk1(0L, null, this, 3);
            this.sendSegment$volatile = zk1Var2;
            this.receiveSegment$volatile = zk1Var2;
            if (v()) {
                zk1Var2 = h21.a;
                zk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = zk1Var2;
            this._closeCause$volatile = h21.s;
            return;
        }
        ila.j(ho4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof ec1) {
            ec1 ec1Var = (ec1) obj;
            zk1 zk1Var = h21.a;
            kf3 b2 = ec1Var.b(emc.a, null);
            if (b2 == null) {
                return false;
            }
            ec1Var.e(b2);
            return true;
        }
        ad5.i(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof e21) {
            e21 e21Var = (e21) obj;
            gc1 gc1Var = e21Var.b;
            gc1Var.getClass();
            e21Var.b = null;
            e21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            zk1 zk1Var = h21.a;
            kf3 b2 = gc1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            gc1Var.e(b2);
            return true;
        } else if (obj instanceof ec1) {
            ec1 ec1Var = (ec1) obj;
            zk1 zk1Var2 = h21.a;
            kf3 b3 = ec1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            ec1Var.e(b3);
            return true;
        } else {
            ad5.i(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(zk1 zk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = zk1Var.h;
        Object l = zk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (cy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return h21.n;
                }
                if (zk1Var.k(i, l, obj)) {
                    g();
                    return h21.m;
                }
            }
        } else if (l == h21.d && zk1Var.k(i, l, h21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            zk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = zk1Var.l(i);
            if (l2 != null && l2 != h21.e) {
                if (l2 == h21.d) {
                    if (zk1Var.k(i, l2, h21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        zk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    kf3 kf3Var = h21.j;
                    if (l2 == kf3Var) {
                        return h21.o;
                    }
                    if (l2 == h21.h) {
                        return h21.o;
                    }
                    if (l2 == h21.l) {
                        g();
                        return h21.o;
                    } else if (l2 != h21.g && zk1Var.k(i, l2, h21.f)) {
                        boolean z = l2 instanceof m2d;
                        if (z) {
                            l2 = ((m2d) l2).a;
                        }
                        if (B(l2)) {
                            zk1Var.o(i, h21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            zk1Var.n(i, null);
                            return obj4;
                        }
                        zk1Var.o(i, kf3Var);
                        zk1Var.i();
                        if (z) {
                            g();
                        }
                        return h21.o;
                    }
                }
            } else if (j < (cy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (zk1Var.k(i, l2, h21.h)) {
                    g();
                    return h21.o;
                }
            } else if (obj == null) {
                return h21.n;
            } else {
                if (zk1Var.k(i, l2, obj)) {
                    g();
                    return h21.m;
                }
            }
        }
    }

    public final int D(zk1 zk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        zk1Var.n(i, obj);
        if (z) {
            return E(zk1Var, i, obj, j, obj2, z);
        }
        Object l = zk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (zk1Var.k(i, null, h21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (zk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof l2d) {
            zk1Var.n(i, null);
            if (A(l, obj)) {
                zk1Var.o(i, h21.i);
                return 0;
            }
            kf3 kf3Var = h21.k;
            if (zk1Var.h.getAndSet((i << 1) + 1, kf3Var) != kf3Var) {
                zk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(zk1Var, i, obj, j, obj2, z);
    }

    public final int E(zk1 zk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = zk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (zk1Var.k(i, null, h21.d)) {
                        break;
                    }
                } else if (z) {
                    if (zk1Var.k(i, null, h21.j)) {
                        zk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (zk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == h21.e) {
                if (zk1Var.k(i, l, h21.d)) {
                    break;
                }
            } else {
                kf3 kf3Var = h21.k;
                if (l == kf3Var) {
                    zk1Var.n(i, null);
                    return 5;
                } else if (l == h21.h) {
                    zk1Var.n(i, null);
                    return 5;
                } else if (l == h21.l) {
                    zk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    zk1Var.n(i, null);
                    if (l instanceof m2d) {
                        l = ((m2d) l).a;
                    }
                    if (A(l, obj)) {
                        zk1Var.o(i, h21.i);
                        return 0;
                    }
                    if (zk1Var.h.getAndSet((i << 1) + 1, kf3Var) != kf3Var) {
                        zk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        f21 f21Var = this;
        if (!f21Var.v()) {
            while (f21Var.j() <= j) {
                f21Var = this;
            }
            int i = h21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = f21Var.j();
                    if (j3 != (cy.a.getLongVolatile(f21Var, j2) & 4611686018427387903L) || j3 != f21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long longVolatile = unsafe.getLongVolatile(f21Var, j2);
                        if (unsafe.compareAndSwapLong(f21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        f21Var = this;
                    }
                    while (true) {
                        long j4 = f21Var.j();
                        Unsafe unsafe2 = cy.a;
                        long longVolatile2 = unsafe2.getLongVolatile(f21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == f21Var.j()) {
                            break;
                        } else if (!z) {
                            f21Var = this;
                            unsafe2.compareAndSwapLong(f21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            f21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        long longVolatile3 = unsafe3.getLongVolatile(f21Var, j2);
                        if (unsafe3.compareAndSwapLong(f21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        f21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.nz2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.a(nz2, java.lang.Object):java.lang.Object");
    }

    public final boolean b(long j) {
        if (j >= j() && j >= m() + this.a) {
            return false;
        }
        return true;
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        kf3 kf3Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        f21 f21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = cy.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(f21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                zk1 zk1Var = h21.a;
                if (unsafe4.compareAndSwapLong(f21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                f21Var = this;
            }
        }
        kf3 kf3Var2 = h21.s;
        while (true) {
            Unsafe unsafe5 = cy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, kf3Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != kf3Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = cy.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = cy.a;
                j = F;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i != 0) {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                } else {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        t();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = cy.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    kf3Var = h21.q;
                } else {
                    kf3Var = h21.r;
                }
                kf3 kf3Var3 = kf3Var;
                do {
                    unsafe2 = cy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, kf3Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                nkc.a(1, objectVolatile);
                ((aw4) objectVolatile).invoke(k());
                return z2;
            }
        }
        return z2;
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    @Override
    public Object d(Object obj) {
        boolean z;
        f21 f21Var = this;
        Unsafe unsafe = cy.a;
        long longVolatile = unsafe.getLongVolatile(f21Var, F);
        long j = 1152921504606846975L;
        if (f21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !f21Var.b(longVolatile & 1152921504606846975L);
        }
        xk1 xk1Var = yk1.b;
        if (z) {
            return xk1Var;
        }
        kf3 kf3Var = h21.j;
        zk1 zk1Var = (zk1) unsafe.getObjectVolatile(f21Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(f21Var);
            long j2 = andIncrement & j;
            boolean r2 = f21Var.r(andIncrement, false);
            int i = h21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (zk1Var.d != j4) {
                zk1 i3 = f21Var.i(j4, zk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new wk1(f21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    zk1Var = i3;
                }
            }
            int D = f21Var.D(zk1Var, i2, obj, j2, kf3Var, r2);
            emc emcVar = emc.a;
            if (D != 0) {
                if (D != 1) {
                    l2d l2dVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    zk1Var.b();
                                }
                                j = 1152921504606846975L;
                                f21Var = this;
                            } else {
                                if (j2 < m()) {
                                    zk1Var.b();
                                }
                                return new wk1(n());
                            }
                        } else {
                            cub.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        zk1Var.i();
                        return new wk1(n());
                    } else {
                        if (kf3Var instanceof l2d) {
                            l2dVar = (l2d) kf3Var;
                        }
                        if (l2dVar != null) {
                            l2dVar.a(zk1Var, i2 + i);
                        }
                        zk1Var.i();
                        return xk1Var;
                    }
                } else {
                    return emcVar;
                }
            } else {
                zk1Var.b();
                return emcVar;
            }
        }
    }

    public final defpackage.zk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.e(long):zk1");
    }

    public final void f(long j) {
        zk1 zk1Var = (zk1) cy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = cy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            f21 f21Var = this;
            if (unsafe.compareAndSwapLong(f21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = h21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (zk1Var.d != j4) {
                    zk1 h2 = f21Var.h(j4, zk1Var);
                    if (h2 != null) {
                        zk1Var = h2;
                    }
                }
                zk1 zk1Var2 = zk1Var;
                if (f21Var.C(zk1Var2, i, longVolatile, null) == h21.o) {
                    if (longVolatile < f21Var.o()) {
                        zk1Var2.b();
                    }
                } else {
                    zk1Var2.b();
                }
                this = f21Var;
                zk1Var = zk1Var2;
            }
            this = f21Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = cy.a;
        long j = r;
        zk1 zk1Var = (zk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / h21.b;
            if (o() <= andIncrement) {
                if (zk1Var.d < j2 && zk1Var.c() != null) {
                    w(j2, zk1Var);
                }
                p(1L);
                return;
            }
            if (zk1Var.d != j2) {
                g21 g21Var = g21.a;
                while (true) {
                    b2 = mg3.b(zk1Var, j2, g21Var);
                    if (edf.b(b2)) {
                        break;
                    }
                    daa a = edf.a(b2);
                    while (true) {
                        daa daaVar = (daa) cy.a.getObjectVolatile(this, j);
                        if (daaVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = cy.a;
                                if (unsafe.compareAndSwapObject(this, r, daaVar, a)) {
                                    if (daaVar.f()) {
                                        daaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == daaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                zk1 zk1Var2 = null;
                if (edf.b(b2)) {
                    t();
                    w(j2, zk1Var);
                    p(1L);
                } else {
                    zk1 zk1Var3 = (zk1) edf.a(b2);
                    long j3 = zk1Var3.d;
                    if (j3 > j2) {
                        long j4 = h21.b * j3;
                        if (!cy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        zk1Var2 = zk1Var3;
                    }
                }
                if (zk1Var2 != null) {
                    zk1Var = zk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % h21.b);
            Object l = zk1Var.l(i);
            boolean z = l instanceof l2d;
            long j5 = y;
            if (!z || andIncrement < cy.a.getLongVolatile(this, j5) || !zk1Var.k(i, l, h21.g)) {
                while (true) {
                    Object l2 = zk1Var.l(i);
                    if (l2 instanceof l2d) {
                        if (andIncrement < cy.a.getLongVolatile(this, j5)) {
                            if (zk1Var.k(i, l2, new m2d((l2d) l2))) {
                                break loop0;
                            }
                        } else if (zk1Var.k(i, l2, h21.g)) {
                            if (B(l2)) {
                                zk1Var.o(i, h21.d);
                                break;
                            } else {
                                zk1Var.o(i, h21.j);
                                zk1Var.i();
                            }
                        }
                    } else if (l2 != h21.j) {
                        if (l2 == null) {
                            if (zk1Var.k(i, l2, h21.e)) {
                                break loop0;
                            }
                        } else if (l2 == h21.d || l2 == h21.h || l2 == h21.i || l2 == h21.k || l2 == h21.l) {
                            break loop0;
                        } else if (l2 != h21.f) {
                            ad5.i(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                zk1Var.o(i, h21.d);
                break;
            } else {
                zk1Var.o(i, h21.j);
                zk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.zk1 h(long r16, defpackage.zk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.h(long, zk1):zk1");
    }

    public final zk1 i(long j, zk1 zk1Var) {
        Object b2;
        zk1 zk1Var2;
        long j2;
        Unsafe unsafe;
        f21 f21Var = this;
        zk1 zk1Var3 = h21.a;
        g21 g21Var = g21.a;
        loop0: while (true) {
            b2 = mg3.b(zk1Var, j, g21Var);
            if (edf.b(b2)) {
                break;
            }
            daa a = edf.a(b2);
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j3 = E;
                daa daaVar = (daa) unsafe2.getObjectVolatile(f21Var, j3);
                if (daaVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(f21Var, E, daaVar, a)) {
                            if (daaVar.f()) {
                                daaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(f21Var, j3) == daaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        zk1 zk1Var4 = null;
        if (edf.b(b2)) {
            f21Var.t();
            if (zk1Var.d * h21.b >= f21Var.m()) {
                return null;
            }
            zk1Var.b();
            return null;
        }
        zk1 zk1Var5 = (zk1) edf.a(b2);
        long j4 = zk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * h21.b;
            while (true) {
                Unsafe unsafe3 = cy.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(f21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    zk1Var2 = zk1Var4;
                    j2 = j4;
                    break;
                }
                zk1Var2 = zk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(f21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                f21Var = this;
                zk1Var4 = zk1Var2;
                j4 = j2;
            }
            if (j2 * h21.b < m()) {
                zk1Var5.b();
                return zk1Var2;
            }
            return zk1Var2;
        }
        return zk1Var5;
    }

    public final long j() {
        return cy.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) cy.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return cy.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return cy.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((cy.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(cy.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(cy.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.toString():java.lang.String");
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j = j();
        if (j != 0 && j != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    public final void w(long r7, defpackage.zk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f21.w(long, zk1):void");
    }

    public final Object x(nz2 nz2Var, Object obj) {
        gc1 gc1Var = new gc1(1, m4f.a(nz2Var));
        gc1Var.s();
        gc1Var.resumeWith(new ap9(n()));
        Object q = gc1Var.q();
        if (q == j03.a) {
            return q;
        }
        return emc.a;
    }

    public final void y(Object obj, gc1 gc1Var) {
        gc1Var.resumeWith(new ap9(n()));
    }

    public final void z(l2d l2dVar, boolean z) {
        Throwable n2;
        if (l2dVar instanceof ec1) {
            nz2 nz2Var = (nz2) l2dVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            nz2Var.resumeWith(new ap9(n2));
        } else if (l2dVar instanceof e21) {
            e21 e21Var = (e21) l2dVar;
            gc1 gc1Var = e21Var.b;
            gc1Var.getClass();
            e21Var.b = null;
            e21Var.a = h21.l;
            Throwable k = e21Var.c.k();
            if (k == null) {
                gc1Var.resumeWith(Boolean.FALSE);
            } else {
                gc1Var.resumeWith(new ap9(k));
            }
        } else {
            ad5.i(l2dVar, "Unexpected waiter: ");
        }
    }
}
