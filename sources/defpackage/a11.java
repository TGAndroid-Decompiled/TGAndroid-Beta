package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class a11 implements ze1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ex.a;
        F = unsafe.objectFieldOffset(a11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(a11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a11.class.getDeclaredField("closeHandler$volatile"));
    }

    public a11(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            sj1 sj1Var = c11.a;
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
            sj1 sj1Var2 = new sj1(0L, null, this, 3);
            this.sendSegment$volatile = sj1Var2;
            this.receiveSegment$volatile = sj1Var2;
            if (v()) {
                sj1Var2 = c11.a;
                sj1Var2.getClass();
            }
            this.bufferEndSegment$volatile = sj1Var2;
            this._closeCause$volatile = c11.s;
            return;
        }
        qja.h(se4.o(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof va1) {
            va1 va1Var = (va1) obj;
            sj1 sj1Var = c11.a;
            sy5 b2 = va1Var.b(edc.a, null);
            if (b2 == null) {
                return false;
            }
            va1Var.e(b2);
            return true;
        }
        d85.h(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof z01) {
            z01 z01Var = (z01) obj;
            xa1 xa1Var = z01Var.b;
            xa1Var.getClass();
            z01Var.b = null;
            z01Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            sj1 sj1Var = c11.a;
            sy5 b2 = xa1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            xa1Var.e(b2);
            return true;
        } else if (obj instanceof va1) {
            va1 va1Var = (va1) obj;
            sj1 sj1Var2 = c11.a;
            sy5 b3 = va1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            va1Var.e(b3);
            return true;
        } else {
            d85.h(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(sj1 sj1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = sj1Var.h;
        Object l = sj1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (ex.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c11.n;
                }
                if (sj1Var.k(i, l, obj)) {
                    g();
                    return c11.m;
                }
            }
        } else if (l == c11.d && sj1Var.k(i, l, c11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            sj1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = sj1Var.l(i);
            if (l2 != null && l2 != c11.e) {
                if (l2 == c11.d) {
                    if (sj1Var.k(i, l2, c11.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        sj1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    sy5 sy5Var = c11.j;
                    if (l2 == sy5Var) {
                        return c11.o;
                    }
                    if (l2 == c11.h) {
                        return c11.o;
                    }
                    if (l2 == c11.l) {
                        g();
                        return c11.o;
                    } else if (l2 != c11.g && sj1Var.k(i, l2, c11.f)) {
                        boolean z = l2 instanceof ssc;
                        if (z) {
                            l2 = ((ssc) l2).a;
                        }
                        if (B(l2)) {
                            sj1Var.o(i, c11.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            sj1Var.n(i, null);
                            return obj4;
                        }
                        sj1Var.o(i, sy5Var);
                        sj1Var.i();
                        if (z) {
                            g();
                        }
                        return c11.o;
                    }
                }
            } else if (j < (ex.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (sj1Var.k(i, l2, c11.h)) {
                    g();
                    return c11.o;
                }
            } else if (obj == null) {
                return c11.n;
            } else {
                if (sj1Var.k(i, l2, obj)) {
                    g();
                    return c11.m;
                }
            }
        }
    }

    public final int D(sj1 sj1Var, int i, Object obj, long j, Object obj2, boolean z) {
        sj1Var.n(i, obj);
        if (z) {
            return E(sj1Var, i, obj, j, obj2, z);
        }
        Object l = sj1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (sj1Var.k(i, null, c11.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (sj1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof rsc) {
            sj1Var.n(i, null);
            if (A(l, obj)) {
                sj1Var.o(i, c11.i);
                return 0;
            }
            sy5 sy5Var = c11.k;
            if (sj1Var.h.getAndSet((i << 1) + 1, sy5Var) != sy5Var) {
                sj1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(sj1Var, i, obj, j, obj2, z);
    }

    public final int E(sj1 sj1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = sj1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (sj1Var.k(i, null, c11.d)) {
                        break;
                    }
                } else if (z) {
                    if (sj1Var.k(i, null, c11.j)) {
                        sj1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (sj1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == c11.e) {
                if (sj1Var.k(i, l, c11.d)) {
                    break;
                }
            } else {
                sy5 sy5Var = c11.k;
                if (l == sy5Var) {
                    sj1Var.n(i, null);
                    return 5;
                } else if (l == c11.h) {
                    sj1Var.n(i, null);
                    return 5;
                } else if (l == c11.l) {
                    sj1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    sj1Var.n(i, null);
                    if (l instanceof ssc) {
                        l = ((ssc) l).a;
                    }
                    if (A(l, obj)) {
                        sj1Var.o(i, c11.i);
                        return 0;
                    }
                    if (sj1Var.h.getAndSet((i << 1) + 1, sy5Var) != sy5Var) {
                        sj1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        a11 a11Var = this;
        if (!a11Var.v()) {
            while (a11Var.j() <= j) {
                a11Var = this;
            }
            int i = c11.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = a11Var.j();
                    if (j3 != (ex.a.getLongVolatile(a11Var, j2) & 4611686018427387903L) || j3 != a11Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long longVolatile = unsafe.getLongVolatile(a11Var, j2);
                        if (unsafe.compareAndSwapLong(a11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        a11Var = this;
                    }
                    while (true) {
                        long j4 = a11Var.j();
                        Unsafe unsafe2 = ex.a;
                        long longVolatile2 = unsafe2.getLongVolatile(a11Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == a11Var.j()) {
                            break;
                        } else if (!z) {
                            a11Var = this;
                            unsafe2.compareAndSwapLong(a11Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            a11Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ex.a;
                        long longVolatile3 = unsafe3.getLongVolatile(a11Var, j2);
                        if (unsafe3.compareAndSwapLong(a11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        a11Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.kx2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.a(kx2, java.lang.Object):java.lang.Object");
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
        sy5 sy5Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        a11 a11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ex.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(a11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                sj1 sj1Var = c11.a;
                if (unsafe4.compareAndSwapLong(a11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a11Var = this;
            }
        }
        sy5 sy5Var2 = c11.s;
        while (true) {
            Unsafe unsafe5 = ex.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, sy5Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != sy5Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ex.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ex.a;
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
                Unsafe unsafe6 = ex.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    sy5Var = c11.q;
                } else {
                    sy5Var = c11.r;
                }
                sy5 sy5Var3 = sy5Var;
                do {
                    unsafe2 = ex.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, sy5Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                pbc.a(1, objectVolatile);
                ((ws4) objectVolatile).invoke(k());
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
        a11 a11Var = this;
        Unsafe unsafe = ex.a;
        long longVolatile = unsafe.getLongVolatile(a11Var, F);
        long j = 1152921504606846975L;
        if (a11Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !a11Var.b(longVolatile & 1152921504606846975L);
        }
        qj1 qj1Var = rj1.b;
        if (z) {
            return qj1Var;
        }
        sy5 sy5Var = c11.j;
        sj1 sj1Var = (sj1) unsafe.getObjectVolatile(a11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(a11Var);
            long j2 = andIncrement & j;
            boolean r2 = a11Var.r(andIncrement, false);
            int i = c11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (sj1Var.d != j4) {
                sj1 i3 = a11Var.i(j4, sj1Var);
                if (i3 == null) {
                    if (r2) {
                        return new pj1(a11Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    sj1Var = i3;
                }
            }
            int D = a11Var.D(sj1Var, i2, obj, j2, sy5Var, r2);
            edc edcVar = edc.a;
            if (D != 0) {
                if (D != 1) {
                    rsc rscVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    sj1Var.b();
                                }
                                j = 1152921504606846975L;
                                a11Var = this;
                            } else {
                                if (j2 < m()) {
                                    sj1Var.b();
                                }
                                return new pj1(n());
                            }
                        } else {
                            llb.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        sj1Var.i();
                        return new pj1(n());
                    } else {
                        if (sy5Var instanceof rsc) {
                            rscVar = (rsc) sy5Var;
                        }
                        if (rscVar != null) {
                            rscVar.a(sj1Var, i2 + i);
                        }
                        sj1Var.i();
                        return qj1Var;
                    }
                } else {
                    return edcVar;
                }
            } else {
                sj1Var.b();
                return edcVar;
            }
        }
    }

    public final defpackage.sj1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.e(long):sj1");
    }

    public final void f(long j) {
        sj1 sj1Var = (sj1) ex.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ex.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a11 a11Var = this;
            if (unsafe.compareAndSwapLong(a11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (sj1Var.d != j4) {
                    sj1 h2 = a11Var.h(j4, sj1Var);
                    if (h2 != null) {
                        sj1Var = h2;
                    }
                }
                sj1 sj1Var2 = sj1Var;
                if (a11Var.C(sj1Var2, i, longVolatile, null) == c11.o) {
                    if (longVolatile < a11Var.o()) {
                        sj1Var2.b();
                    }
                } else {
                    sj1Var2.b();
                }
                this = a11Var;
                sj1Var = sj1Var2;
            }
            this = a11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ex.a;
        long j = r;
        sj1 sj1Var = (sj1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c11.b;
            if (o() <= andIncrement) {
                if (sj1Var.d < j2 && sj1Var.c() != null) {
                    w(j2, sj1Var);
                }
                p(1L);
                return;
            }
            if (sj1Var.d != j2) {
                b11 b11Var = b11.a;
                while (true) {
                    b2 = fe3.b(sj1Var, j2, b11Var);
                    if (e3f.b(b2)) {
                        break;
                    }
                    z2a a = e3f.a(b2);
                    while (true) {
                        z2a z2aVar = (z2a) ex.a.getObjectVolatile(this, j);
                        if (z2aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = ex.a;
                                if (unsafe.compareAndSwapObject(this, r, z2aVar, a)) {
                                    if (z2aVar.f()) {
                                        z2aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == z2aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                sj1 sj1Var2 = null;
                if (e3f.b(b2)) {
                    t();
                    w(j2, sj1Var);
                    p(1L);
                } else {
                    sj1 sj1Var3 = (sj1) e3f.a(b2);
                    long j3 = sj1Var3.d;
                    if (j3 > j2) {
                        long j4 = c11.b * j3;
                        if (!ex.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        sj1Var2 = sj1Var3;
                    }
                }
                if (sj1Var2 != null) {
                    sj1Var = sj1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c11.b);
            Object l = sj1Var.l(i);
            boolean z = l instanceof rsc;
            long j5 = y;
            if (!z || andIncrement < ex.a.getLongVolatile(this, j5) || !sj1Var.k(i, l, c11.g)) {
                while (true) {
                    Object l2 = sj1Var.l(i);
                    if (l2 instanceof rsc) {
                        if (andIncrement < ex.a.getLongVolatile(this, j5)) {
                            if (sj1Var.k(i, l2, new ssc((rsc) l2))) {
                                break loop0;
                            }
                        } else if (sj1Var.k(i, l2, c11.g)) {
                            if (B(l2)) {
                                sj1Var.o(i, c11.d);
                                break;
                            } else {
                                sj1Var.o(i, c11.j);
                                sj1Var.i();
                            }
                        }
                    } else if (l2 != c11.j) {
                        if (l2 == null) {
                            if (sj1Var.k(i, l2, c11.e)) {
                                break loop0;
                            }
                        } else if (l2 == c11.d || l2 == c11.h || l2 == c11.i || l2 == c11.k || l2 == c11.l) {
                            break loop0;
                        } else if (l2 != c11.f) {
                            d85.h(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                sj1Var.o(i, c11.d);
                break;
            } else {
                sj1Var.o(i, c11.j);
                sj1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.sj1 h(long r16, defpackage.sj1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.h(long, sj1):sj1");
    }

    public final sj1 i(long j, sj1 sj1Var) {
        Object b2;
        sj1 sj1Var2;
        long j2;
        Unsafe unsafe;
        a11 a11Var = this;
        sj1 sj1Var3 = c11.a;
        b11 b11Var = b11.a;
        loop0: while (true) {
            b2 = fe3.b(sj1Var, j, b11Var);
            if (e3f.b(b2)) {
                break;
            }
            z2a a = e3f.a(b2);
            while (true) {
                Unsafe unsafe2 = ex.a;
                long j3 = E;
                z2a z2aVar = (z2a) unsafe2.getObjectVolatile(a11Var, j3);
                if (z2aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = ex.a;
                        if (unsafe.compareAndSwapObject(a11Var, E, z2aVar, a)) {
                            if (z2aVar.f()) {
                                z2aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a11Var, j3) == z2aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        sj1 sj1Var4 = null;
        if (e3f.b(b2)) {
            a11Var.t();
            if (sj1Var.d * c11.b >= a11Var.m()) {
                return null;
            }
            sj1Var.b();
            return null;
        }
        sj1 sj1Var5 = (sj1) e3f.a(b2);
        long j4 = sj1Var5.d;
        if (j4 > j) {
            long j5 = j4 * c11.b;
            while (true) {
                Unsafe unsafe3 = ex.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(a11Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    sj1Var2 = sj1Var4;
                    j2 = j4;
                    break;
                }
                sj1Var2 = sj1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(a11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                a11Var = this;
                sj1Var4 = sj1Var2;
                j4 = j2;
            }
            if (j2 * c11.b < m()) {
                sj1Var5.b();
                return sj1Var2;
            }
            return sj1Var2;
        }
        return sj1Var5;
    }

    public final long j() {
        return ex.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ex.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return ex.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return ex.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((ex.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ex.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(ex.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.toString():java.lang.String");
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

    public final void w(long r7, defpackage.sj1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a11.w(long, sj1):void");
    }

    public final Object x(kx2 kx2Var, Object obj) {
        xa1 xa1Var = new xa1(1, pue.a(kx2Var));
        xa1Var.s();
        xa1Var.resumeWith(new xh9(n()));
        Object q = xa1Var.q();
        if (q == gy2.a) {
            return q;
        }
        return edc.a;
    }

    public final void y(Object obj, xa1 xa1Var) {
        xa1Var.resumeWith(new xh9(n()));
    }

    public final void z(rsc rscVar, boolean z) {
        Throwable n2;
        if (rscVar instanceof va1) {
            kx2 kx2Var = (kx2) rscVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            kx2Var.resumeWith(new xh9(n2));
        } else if (rscVar instanceof z01) {
            z01 z01Var = (z01) rscVar;
            xa1 xa1Var = z01Var.b;
            xa1Var.getClass();
            z01Var.b = null;
            z01Var.a = c11.l;
            Throwable k = z01Var.c.k();
            if (k == null) {
                xa1Var.resumeWith(Boolean.FALSE);
            } else {
                xa1Var.resumeWith(new xh9(k));
            }
        } else {
            d85.h(rscVar, "Unexpected waiter: ");
        }
    }
}
