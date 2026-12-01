package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class l11 implements lf1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(l11.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = dx.a;
        F = unsafe.objectFieldOffset(l11.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(l11.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(l11.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(l11.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(l11.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(l11.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(l11.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(l11.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(l11.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(l11.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(l11.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(l11.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(l11.class.getDeclaredField("closeHandler$volatile"));
    }

    public l11(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            ek1 ek1Var = n11.a;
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
            ek1 ek1Var2 = new ek1(0L, null, this, 3);
            this.sendSegment$volatile = ek1Var2;
            this.receiveSegment$volatile = ek1Var2;
            if (v()) {
                ek1Var2 = n11.a;
                ek1Var2.getClass();
            }
            this.bufferEndSegment$volatile = ek1Var2;
            this._closeCause$volatile = n11.s;
            return;
        }
        ska.i(nf4.o(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof hb1) {
            hb1 hb1Var = (hb1) obj;
            ek1 ek1Var = n11.a;
            yd3 b2 = hb1Var.b(gec.a, null);
            if (b2 == null) {
                return false;
            }
            hb1Var.e(b2);
            return true;
        }
        a95.h(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof k11) {
            k11 k11Var = (k11) obj;
            jb1 jb1Var = k11Var.b;
            jb1Var.getClass();
            k11Var.b = null;
            k11Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            ek1 ek1Var = n11.a;
            yd3 b2 = jb1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            jb1Var.e(b2);
            return true;
        } else if (obj instanceof hb1) {
            hb1 hb1Var = (hb1) obj;
            ek1 ek1Var2 = n11.a;
            yd3 b3 = hb1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            hb1Var.e(b3);
            return true;
        } else {
            a95.h(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(ek1 ek1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = ek1Var.h;
        Object l = ek1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (dx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return n11.n;
                }
                if (ek1Var.k(i, l, obj)) {
                    g();
                    return n11.m;
                }
            }
        } else if (l == n11.d && ek1Var.k(i, l, n11.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            ek1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = ek1Var.l(i);
            if (l2 != null && l2 != n11.e) {
                if (l2 == n11.d) {
                    if (ek1Var.k(i, l2, n11.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        ek1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    yd3 yd3Var = n11.j;
                    if (l2 == yd3Var) {
                        return n11.o;
                    }
                    if (l2 == n11.h) {
                        return n11.o;
                    }
                    if (l2 == n11.l) {
                        g();
                        return n11.o;
                    } else if (l2 != n11.g && ek1Var.k(i, l2, n11.f)) {
                        boolean z = l2 instanceof stc;
                        if (z) {
                            l2 = ((stc) l2).a;
                        }
                        if (B(l2)) {
                            ek1Var.o(i, n11.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            ek1Var.n(i, null);
                            return obj4;
                        }
                        ek1Var.o(i, yd3Var);
                        ek1Var.i();
                        if (z) {
                            g();
                        }
                        return n11.o;
                    }
                }
            } else if (j < (dx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (ek1Var.k(i, l2, n11.h)) {
                    g();
                    return n11.o;
                }
            } else if (obj == null) {
                return n11.n;
            } else {
                if (ek1Var.k(i, l2, obj)) {
                    g();
                    return n11.m;
                }
            }
        }
    }

    public final int D(ek1 ek1Var, int i, Object obj, long j, Object obj2, boolean z) {
        ek1Var.n(i, obj);
        if (z) {
            return E(ek1Var, i, obj, j, obj2, z);
        }
        Object l = ek1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (ek1Var.k(i, null, n11.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (ek1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof rtc) {
            ek1Var.n(i, null);
            if (A(l, obj)) {
                ek1Var.o(i, n11.i);
                return 0;
            }
            yd3 yd3Var = n11.k;
            if (ek1Var.h.getAndSet((i << 1) + 1, yd3Var) != yd3Var) {
                ek1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(ek1Var, i, obj, j, obj2, z);
    }

    public final int E(ek1 ek1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = ek1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (ek1Var.k(i, null, n11.d)) {
                        break;
                    }
                } else if (z) {
                    if (ek1Var.k(i, null, n11.j)) {
                        ek1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (ek1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == n11.e) {
                if (ek1Var.k(i, l, n11.d)) {
                    break;
                }
            } else {
                yd3 yd3Var = n11.k;
                if (l == yd3Var) {
                    ek1Var.n(i, null);
                    return 5;
                } else if (l == n11.h) {
                    ek1Var.n(i, null);
                    return 5;
                } else if (l == n11.l) {
                    ek1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    ek1Var.n(i, null);
                    if (l instanceof stc) {
                        l = ((stc) l).a;
                    }
                    if (A(l, obj)) {
                        ek1Var.o(i, n11.i);
                        return 0;
                    }
                    if (ek1Var.h.getAndSet((i << 1) + 1, yd3Var) != yd3Var) {
                        ek1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        l11 l11Var = this;
        if (!l11Var.v()) {
            while (l11Var.j() <= j) {
                l11Var = this;
            }
            int i = n11.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = l11Var.j();
                    if (j3 != (dx.a.getLongVolatile(l11Var, j2) & 4611686018427387903L) || j3 != l11Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long longVolatile = unsafe.getLongVolatile(l11Var, j2);
                        if (unsafe.compareAndSwapLong(l11Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        l11Var = this;
                    }
                    while (true) {
                        long j4 = l11Var.j();
                        Unsafe unsafe2 = dx.a;
                        long longVolatile2 = unsafe2.getLongVolatile(l11Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == l11Var.j()) {
                            break;
                        } else if (!z) {
                            l11Var = this;
                            unsafe2.compareAndSwapLong(l11Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            l11Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = dx.a;
                        long longVolatile3 = unsafe3.getLongVolatile(l11Var, j2);
                        if (unsafe3.compareAndSwapLong(l11Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        l11Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.dy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.a(dy2, java.lang.Object):java.lang.Object");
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
        yd3 yd3Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        l11 l11Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = dx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(l11Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                ek1 ek1Var = n11.a;
                if (unsafe4.compareAndSwapLong(l11Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                l11Var = this;
            }
        }
        yd3 yd3Var2 = n11.s;
        while (true) {
            Unsafe unsafe5 = dx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, yd3Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != yd3Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = dx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = dx.a;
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
                Unsafe unsafe6 = dx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    yd3Var = n11.q;
                } else {
                    yd3Var = n11.r;
                }
                yd3 yd3Var3 = yd3Var;
                do {
                    unsafe2 = dx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, yd3Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                rcc.a(1, objectVolatile);
                ((st4) objectVolatile).invoke(k());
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
        l11 l11Var = this;
        Unsafe unsafe = dx.a;
        long longVolatile = unsafe.getLongVolatile(l11Var, F);
        long j = 1152921504606846975L;
        if (l11Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !l11Var.b(longVolatile & 1152921504606846975L);
        }
        ck1 ck1Var = dk1.b;
        if (z) {
            return ck1Var;
        }
        yd3 yd3Var = n11.j;
        ek1 ek1Var = (ek1) unsafe.getObjectVolatile(l11Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(l11Var);
            long j2 = andIncrement & j;
            boolean r2 = l11Var.r(andIncrement, false);
            int i = n11.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (ek1Var.d != j4) {
                ek1 i3 = l11Var.i(j4, ek1Var);
                if (i3 == null) {
                    if (r2) {
                        return new bk1(l11Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    ek1Var = i3;
                }
            }
            int D = l11Var.D(ek1Var, i2, obj, j2, yd3Var, r2);
            gec gecVar = gec.a;
            if (D != 0) {
                if (D != 1) {
                    rtc rtcVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    ek1Var.b();
                                }
                                j = 1152921504606846975L;
                                l11Var = this;
                            } else {
                                if (j2 < m()) {
                                    ek1Var.b();
                                }
                                return new bk1(n());
                            }
                        } else {
                            nmb.g("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        ek1Var.i();
                        return new bk1(n());
                    } else {
                        if (yd3Var instanceof rtc) {
                            rtcVar = (rtc) yd3Var;
                        }
                        if (rtcVar != null) {
                            rtcVar.a(ek1Var, i2 + i);
                        }
                        ek1Var.i();
                        return ck1Var;
                    }
                } else {
                    return gecVar;
                }
            } else {
                ek1Var.b();
                return gecVar;
            }
        }
    }

    public final defpackage.ek1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.e(long):ek1");
    }

    public final void f(long j) {
        ek1 ek1Var = (ek1) dx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = dx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            l11 l11Var = this;
            if (unsafe.compareAndSwapLong(l11Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = n11.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (ek1Var.d != j4) {
                    ek1 h2 = l11Var.h(j4, ek1Var);
                    if (h2 != null) {
                        ek1Var = h2;
                    }
                }
                ek1 ek1Var2 = ek1Var;
                if (l11Var.C(ek1Var2, i, longVolatile, null) == n11.o) {
                    if (longVolatile < l11Var.o()) {
                        ek1Var2.b();
                    }
                } else {
                    ek1Var2.b();
                }
                this = l11Var;
                ek1Var = ek1Var2;
            }
            this = l11Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = dx.a;
        long j = r;
        ek1 ek1Var = (ek1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / n11.b;
            if (o() <= andIncrement) {
                if (ek1Var.d < j2 && ek1Var.c() != null) {
                    w(j2, ek1Var);
                }
                p(1L);
                return;
            }
            if (ek1Var.d != j2) {
                m11 m11Var = m11.a;
                while (true) {
                    b2 = af3.b(ek1Var, j2, m11Var);
                    if (f4f.b(b2)) {
                        break;
                    }
                    y3a a = f4f.a(b2);
                    while (true) {
                        y3a y3aVar = (y3a) dx.a.getObjectVolatile(this, j);
                        if (y3aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = dx.a;
                                if (unsafe.compareAndSwapObject(this, r, y3aVar, a)) {
                                    if (y3aVar.f()) {
                                        y3aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == y3aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                ek1 ek1Var2 = null;
                if (f4f.b(b2)) {
                    t();
                    w(j2, ek1Var);
                    p(1L);
                } else {
                    ek1 ek1Var3 = (ek1) f4f.a(b2);
                    long j3 = ek1Var3.d;
                    if (j3 > j2) {
                        long j4 = n11.b * j3;
                        if (!dx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        ek1Var2 = ek1Var3;
                    }
                }
                if (ek1Var2 != null) {
                    ek1Var = ek1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % n11.b);
            Object l = ek1Var.l(i);
            boolean z = l instanceof rtc;
            long j5 = y;
            if (!z || andIncrement < dx.a.getLongVolatile(this, j5) || !ek1Var.k(i, l, n11.g)) {
                while (true) {
                    Object l2 = ek1Var.l(i);
                    if (l2 instanceof rtc) {
                        if (andIncrement < dx.a.getLongVolatile(this, j5)) {
                            if (ek1Var.k(i, l2, new stc((rtc) l2))) {
                                break loop0;
                            }
                        } else if (ek1Var.k(i, l2, n11.g)) {
                            if (B(l2)) {
                                ek1Var.o(i, n11.d);
                                break;
                            } else {
                                ek1Var.o(i, n11.j);
                                ek1Var.i();
                            }
                        }
                    } else if (l2 != n11.j) {
                        if (l2 == null) {
                            if (ek1Var.k(i, l2, n11.e)) {
                                break loop0;
                            }
                        } else if (l2 == n11.d || l2 == n11.h || l2 == n11.i || l2 == n11.k || l2 == n11.l) {
                            break loop0;
                        } else if (l2 != n11.f) {
                            a95.h(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                ek1Var.o(i, n11.d);
                break;
            } else {
                ek1Var.o(i, n11.j);
                ek1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.ek1 h(long r16, defpackage.ek1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.h(long, ek1):ek1");
    }

    public final ek1 i(long j, ek1 ek1Var) {
        Object b2;
        ek1 ek1Var2;
        long j2;
        Unsafe unsafe;
        l11 l11Var = this;
        ek1 ek1Var3 = n11.a;
        m11 m11Var = m11.a;
        loop0: while (true) {
            b2 = af3.b(ek1Var, j, m11Var);
            if (f4f.b(b2)) {
                break;
            }
            y3a a = f4f.a(b2);
            while (true) {
                Unsafe unsafe2 = dx.a;
                long j3 = E;
                y3a y3aVar = (y3a) unsafe2.getObjectVolatile(l11Var, j3);
                if (y3aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(l11Var, E, y3aVar, a)) {
                            if (y3aVar.f()) {
                                y3aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(l11Var, j3) == y3aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        ek1 ek1Var4 = null;
        if (f4f.b(b2)) {
            l11Var.t();
            if (ek1Var.d * n11.b >= l11Var.m()) {
                return null;
            }
            ek1Var.b();
            return null;
        }
        ek1 ek1Var5 = (ek1) f4f.a(b2);
        long j4 = ek1Var5.d;
        if (j4 > j) {
            long j5 = j4 * n11.b;
            while (true) {
                Unsafe unsafe3 = dx.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(l11Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    ek1Var2 = ek1Var4;
                    j2 = j4;
                    break;
                }
                ek1Var2 = ek1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(l11Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                l11Var = this;
                ek1Var4 = ek1Var2;
                j4 = j2;
            }
            if (j2 * n11.b < m()) {
                ek1Var5.b();
                return ek1Var2;
            }
            return ek1Var2;
        }
        return ek1Var5;
    }

    public final long j() {
        return dx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) dx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return dx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return dx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((dx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(dx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(dx.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.toString():java.lang.String");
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

    public final void w(long r7, defpackage.ek1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l11.w(long, ek1):void");
    }

    public final Object x(dy2 dy2Var, Object obj) {
        jb1 jb1Var = new jb1(1, pve.a(dy2Var));
        jb1Var.s();
        jb1Var.resumeWith(new yi9(n()));
        Object q = jb1Var.q();
        if (q == zy2.a) {
            return q;
        }
        return gec.a;
    }

    public final void y(Object obj, jb1 jb1Var) {
        jb1Var.resumeWith(new yi9(n()));
    }

    public final void z(rtc rtcVar, boolean z) {
        Throwable n2;
        if (rtcVar instanceof hb1) {
            dy2 dy2Var = (dy2) rtcVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            dy2Var.resumeWith(new yi9(n2));
        } else if (rtcVar instanceof k11) {
            k11 k11Var = (k11) rtcVar;
            jb1 jb1Var = k11Var.b;
            jb1Var.getClass();
            k11Var.b = null;
            k11Var.a = n11.l;
            Throwable k = k11Var.c.k();
            if (k == null) {
                jb1Var.resumeWith(Boolean.FALSE);
            } else {
                jb1Var.resumeWith(new yi9(k));
            }
        } else {
            a95.h(rtcVar, "Unexpected waiter: ");
        }
    }
}
