package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class i21 implements kg1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(i21.class, "sendersAndCloseStatus$volatile");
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
        F = unsafe.objectFieldOffset(i21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(i21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(i21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(i21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(i21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(i21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(i21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(i21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(i21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(i21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(i21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(i21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(i21.class.getDeclaredField("closeHandler$volatile"));
    }

    public i21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            cl1 cl1Var = k21.a;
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
            cl1 cl1Var2 = new cl1(0L, null, this, 3);
            this.sendSegment$volatile = cl1Var2;
            this.receiveSegment$volatile = cl1Var2;
            if (v()) {
                cl1Var2 = k21.a;
                cl1Var2.getClass();
            }
            this.bufferEndSegment$volatile = cl1Var2;
            this._closeCause$volatile = k21.s;
            return;
        }
        jja.j(io4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof hc1) {
            hc1 hc1Var = (hc1) obj;
            cl1 cl1Var = k21.a;
            yk9 b2 = hc1Var.b(mjc.a, null);
            if (b2 == null) {
                return false;
            }
            hc1Var.e(b2);
            return true;
        }
        g95.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof h21) {
            h21 h21Var = (h21) obj;
            jc1 jc1Var = h21Var.b;
            jc1Var.getClass();
            h21Var.b = null;
            h21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            cl1 cl1Var = k21.a;
            yk9 b2 = jc1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            jc1Var.e(b2);
            return true;
        } else if (obj instanceof hc1) {
            hc1 hc1Var = (hc1) obj;
            cl1 cl1Var2 = k21.a;
            yk9 b3 = hc1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            hc1Var.e(b3);
            return true;
        } else {
            g95.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(cl1 cl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = cl1Var.h;
        Object l = cl1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (cy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return k21.n;
                }
                if (cl1Var.k(i, l, obj)) {
                    g();
                    return k21.m;
                }
            }
        } else if (l == k21.d && cl1Var.k(i, l, k21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            cl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = cl1Var.l(i);
            if (l2 != null && l2 != k21.e) {
                if (l2 == k21.d) {
                    if (cl1Var.k(i, l2, k21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        cl1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    yk9 yk9Var = k21.j;
                    if (l2 == yk9Var) {
                        return k21.o;
                    }
                    if (l2 == k21.h) {
                        return k21.o;
                    }
                    if (l2 == k21.l) {
                        g();
                        return k21.o;
                    } else if (l2 != k21.g && cl1Var.k(i, l2, k21.f)) {
                        boolean z = l2 instanceof bzc;
                        if (z) {
                            l2 = ((bzc) l2).a;
                        }
                        if (B(l2)) {
                            cl1Var.o(i, k21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            cl1Var.n(i, null);
                            return obj4;
                        }
                        cl1Var.o(i, yk9Var);
                        cl1Var.i();
                        if (z) {
                            g();
                        }
                        return k21.o;
                    }
                }
            } else if (j < (cy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (cl1Var.k(i, l2, k21.h)) {
                    g();
                    return k21.o;
                }
            } else if (obj == null) {
                return k21.n;
            } else {
                if (cl1Var.k(i, l2, obj)) {
                    g();
                    return k21.m;
                }
            }
        }
    }

    public final int D(cl1 cl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        cl1Var.n(i, obj);
        if (z) {
            return E(cl1Var, i, obj, j, obj2, z);
        }
        Object l = cl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (cl1Var.k(i, null, k21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (cl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof azc) {
            cl1Var.n(i, null);
            if (A(l, obj)) {
                cl1Var.o(i, k21.i);
                return 0;
            }
            yk9 yk9Var = k21.k;
            if (cl1Var.h.getAndSet((i << 1) + 1, yk9Var) != yk9Var) {
                cl1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(cl1Var, i, obj, j, obj2, z);
    }

    public final int E(cl1 cl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = cl1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (cl1Var.k(i, null, k21.d)) {
                        break;
                    }
                } else if (z) {
                    if (cl1Var.k(i, null, k21.j)) {
                        cl1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (cl1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == k21.e) {
                if (cl1Var.k(i, l, k21.d)) {
                    break;
                }
            } else {
                yk9 yk9Var = k21.k;
                if (l == yk9Var) {
                    cl1Var.n(i, null);
                    return 5;
                } else if (l == k21.h) {
                    cl1Var.n(i, null);
                    return 5;
                } else if (l == k21.l) {
                    cl1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    cl1Var.n(i, null);
                    if (l instanceof bzc) {
                        l = ((bzc) l).a;
                    }
                    if (A(l, obj)) {
                        cl1Var.o(i, k21.i);
                        return 0;
                    }
                    if (cl1Var.h.getAndSet((i << 1) + 1, yk9Var) != yk9Var) {
                        cl1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        i21 i21Var = this;
        if (!i21Var.v()) {
            while (i21Var.j() <= j) {
                i21Var = this;
            }
            int i = k21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = i21Var.j();
                    if (j3 != (cy.a.getLongVolatile(i21Var, j2) & 4611686018427387903L) || j3 != i21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long longVolatile = unsafe.getLongVolatile(i21Var, j2);
                        if (unsafe.compareAndSwapLong(i21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        i21Var = this;
                    }
                    while (true) {
                        long j4 = i21Var.j();
                        Unsafe unsafe2 = cy.a;
                        long longVolatile2 = unsafe2.getLongVolatile(i21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == i21Var.j()) {
                            break;
                        } else if (!z) {
                            i21Var = this;
                            unsafe2.compareAndSwapLong(i21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            i21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = cy.a;
                        long longVolatile3 = unsafe3.getLongVolatile(i21Var, j2);
                        if (unsafe3.compareAndSwapLong(i21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        i21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.qz2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.a(qz2, java.lang.Object):java.lang.Object");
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
        yk9 yk9Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        i21 i21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = cy.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(i21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                cl1 cl1Var = k21.a;
                if (unsafe4.compareAndSwapLong(i21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                i21Var = this;
            }
        }
        yk9 yk9Var2 = k21.s;
        while (true) {
            Unsafe unsafe5 = cy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, yk9Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != yk9Var2) {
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
                    yk9Var = k21.q;
                } else {
                    yk9Var = k21.r;
                }
                yk9 yk9Var3 = yk9Var;
                do {
                    unsafe2 = cy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, yk9Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                vhc.a(1, objectVolatile);
                ((sv4) objectVolatile).invoke(k());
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
        i21 i21Var = this;
        Unsafe unsafe = cy.a;
        long longVolatile = unsafe.getLongVolatile(i21Var, F);
        long j = 1152921504606846975L;
        if (i21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !i21Var.b(longVolatile & 1152921504606846975L);
        }
        al1 al1Var = bl1.b;
        if (z) {
            return al1Var;
        }
        yk9 yk9Var = k21.j;
        cl1 cl1Var = (cl1) unsafe.getObjectVolatile(i21Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(i21Var);
            long j2 = andIncrement & j;
            boolean r2 = i21Var.r(andIncrement, false);
            int i = k21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (cl1Var.d != j4) {
                cl1 i3 = i21Var.i(j4, cl1Var);
                if (i3 == null) {
                    if (r2) {
                        return new zk1(i21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    cl1Var = i3;
                }
            }
            int D = i21Var.D(cl1Var, i2, obj, j2, yk9Var, r2);
            mjc mjcVar = mjc.a;
            if (D != 0) {
                if (D != 1) {
                    azc azcVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    cl1Var.b();
                                }
                                j = 1152921504606846975L;
                                i21Var = this;
                            } else {
                                if (j2 < m()) {
                                    cl1Var.b();
                                }
                                return new zk1(n());
                            }
                        } else {
                            prb.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        cl1Var.i();
                        return new zk1(n());
                    } else {
                        if (yk9Var instanceof azc) {
                            azcVar = (azc) yk9Var;
                        }
                        if (azcVar != null) {
                            azcVar.a(cl1Var, i2 + i);
                        }
                        cl1Var.i();
                        return al1Var;
                    }
                } else {
                    return mjcVar;
                }
            } else {
                cl1Var.b();
                return mjcVar;
            }
        }
    }

    public final defpackage.cl1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.e(long):cl1");
    }

    public final void f(long j) {
        cl1 cl1Var = (cl1) cy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = cy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            i21 i21Var = this;
            if (unsafe.compareAndSwapLong(i21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = k21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (cl1Var.d != j4) {
                    cl1 h2 = i21Var.h(j4, cl1Var);
                    if (h2 != null) {
                        cl1Var = h2;
                    }
                }
                cl1 cl1Var2 = cl1Var;
                if (i21Var.C(cl1Var2, i, longVolatile, null) == k21.o) {
                    if (longVolatile < i21Var.o()) {
                        cl1Var2.b();
                    }
                } else {
                    cl1Var2.b();
                }
                this = i21Var;
                cl1Var = cl1Var2;
            }
            this = i21Var;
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
        cl1 cl1Var = (cl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / k21.b;
            if (o() <= andIncrement) {
                if (cl1Var.d < j2 && cl1Var.c() != null) {
                    w(j2, cl1Var);
                }
                p(1L);
                return;
            }
            if (cl1Var.d != j2) {
                j21 j21Var = j21.a;
                while (true) {
                    b2 = pg3.b(cl1Var, j2, j21Var);
                    if (v9f.b(b2)) {
                        break;
                    }
                    f8a a = v9f.a(b2);
                    while (true) {
                        f8a f8aVar = (f8a) cy.a.getObjectVolatile(this, j);
                        if (f8aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = cy.a;
                                if (unsafe.compareAndSwapObject(this, r, f8aVar, a)) {
                                    if (f8aVar.f()) {
                                        f8aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == f8aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                cl1 cl1Var2 = null;
                if (v9f.b(b2)) {
                    t();
                    w(j2, cl1Var);
                    p(1L);
                } else {
                    cl1 cl1Var3 = (cl1) v9f.a(b2);
                    long j3 = cl1Var3.d;
                    if (j3 > j2) {
                        long j4 = k21.b * j3;
                        if (!cy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        cl1Var2 = cl1Var3;
                    }
                }
                if (cl1Var2 != null) {
                    cl1Var = cl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % k21.b);
            Object l = cl1Var.l(i);
            boolean z = l instanceof azc;
            long j5 = y;
            if (!z || andIncrement < cy.a.getLongVolatile(this, j5) || !cl1Var.k(i, l, k21.g)) {
                while (true) {
                    Object l2 = cl1Var.l(i);
                    if (l2 instanceof azc) {
                        if (andIncrement < cy.a.getLongVolatile(this, j5)) {
                            if (cl1Var.k(i, l2, new bzc((azc) l2))) {
                                break loop0;
                            }
                        } else if (cl1Var.k(i, l2, k21.g)) {
                            if (B(l2)) {
                                cl1Var.o(i, k21.d);
                                break;
                            } else {
                                cl1Var.o(i, k21.j);
                                cl1Var.i();
                            }
                        }
                    } else if (l2 != k21.j) {
                        if (l2 == null) {
                            if (cl1Var.k(i, l2, k21.e)) {
                                break loop0;
                            }
                        } else if (l2 == k21.d || l2 == k21.h || l2 == k21.i || l2 == k21.k || l2 == k21.l) {
                            break loop0;
                        } else if (l2 != k21.f) {
                            g95.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                cl1Var.o(i, k21.d);
                break;
            } else {
                cl1Var.o(i, k21.j);
                cl1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.cl1 h(long r16, defpackage.cl1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.h(long, cl1):cl1");
    }

    public final cl1 i(long j, cl1 cl1Var) {
        Object b2;
        cl1 cl1Var2;
        long j2;
        Unsafe unsafe;
        i21 i21Var = this;
        cl1 cl1Var3 = k21.a;
        j21 j21Var = j21.a;
        loop0: while (true) {
            b2 = pg3.b(cl1Var, j, j21Var);
            if (v9f.b(b2)) {
                break;
            }
            f8a a = v9f.a(b2);
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j3 = E;
                f8a f8aVar = (f8a) unsafe2.getObjectVolatile(i21Var, j3);
                if (f8aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(i21Var, E, f8aVar, a)) {
                            if (f8aVar.f()) {
                                f8aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(i21Var, j3) == f8aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        cl1 cl1Var4 = null;
        if (v9f.b(b2)) {
            i21Var.t();
            if (cl1Var.d * k21.b >= i21Var.m()) {
                return null;
            }
            cl1Var.b();
            return null;
        }
        cl1 cl1Var5 = (cl1) v9f.a(b2);
        long j4 = cl1Var5.d;
        if (j4 > j) {
            long j5 = j4 * k21.b;
            while (true) {
                Unsafe unsafe3 = cy.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(i21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    cl1Var2 = cl1Var4;
                    j2 = j4;
                    break;
                }
                cl1Var2 = cl1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(i21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                i21Var = this;
                cl1Var4 = cl1Var2;
                j4 = j2;
            }
            if (j2 * k21.b < m()) {
                cl1Var5.b();
                return cl1Var2;
            }
            return cl1Var2;
        }
        return cl1Var5;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(cy.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(cy.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.toString():java.lang.String");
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

    public final void w(long r7, defpackage.cl1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i21.w(long, cl1):void");
    }

    public final Object x(qz2 qz2Var, Object obj) {
        jc1 jc1Var = new jc1(1, d1f.a(qz2Var));
        jc1Var.s();
        jc1Var.resumeWith(new an9(n()));
        Object q = jc1Var.q();
        if (q == m03.a) {
            return q;
        }
        return mjc.a;
    }

    public final void y(Object obj, jc1 jc1Var) {
        jc1Var.resumeWith(new an9(n()));
    }

    public final void z(azc azcVar, boolean z) {
        Throwable n2;
        if (azcVar instanceof hc1) {
            qz2 qz2Var = (qz2) azcVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            qz2Var.resumeWith(new an9(n2));
        } else if (azcVar instanceof h21) {
            h21 h21Var = (h21) azcVar;
            jc1 jc1Var = h21Var.b;
            jc1Var.getClass();
            h21Var.b = null;
            h21Var.a = k21.l;
            Throwable k = h21Var.c.k();
            if (k == null) {
                jc1Var.resumeWith(Boolean.FALSE);
            } else {
                jc1Var.resumeWith(new an9(k));
            }
        } else {
            g95.j(azcVar, "Unexpected waiter: ");
        }
    }
}
