package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class a31 implements eh1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a31.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ey.a;
        I = unsafe.objectFieldOffset(a31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(a31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a31.class.getDeclaredField("closeHandler$volatile"));
    }

    public a31(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            yl1 yl1Var = c31.a;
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
            yl1 yl1Var2 = new yl1(0L, null, this, 3);
            this.sendSegment$volatile = yl1Var2;
            this.receiveSegment$volatile = yl1Var2;
            if (v()) {
                yl1Var2 = c31.a;
                yl1Var2.getClass();
            }
            this.bufferEndSegment$volatile = yl1Var2;
            this._closeCause$volatile = c31.s;
            return;
        }
        ffa.l(nk4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof yc1) {
            yc1 yc1Var = (yc1) obj;
            yl1 yl1Var = c31.a;
            cv3 b2 = yc1Var.b(fsc.a, null);
            if (b2 == null) {
                return false;
            }
            yc1Var.e(b2);
            return true;
        }
        wd5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof z21) {
            z21 z21Var = (z21) obj;
            ad1 ad1Var = z21Var.b;
            ad1Var.getClass();
            z21Var.b = null;
            z21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            yl1 yl1Var = c31.a;
            cv3 b2 = ad1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            ad1Var.e(b2);
            return true;
        } else if (obj instanceof yc1) {
            yc1 yc1Var = (yc1) obj;
            yl1 yl1Var2 = c31.a;
            cv3 b3 = yc1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            yc1Var.e(b3);
            return true;
        } else {
            wd5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(yl1 yl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = yl1Var.h;
        Object l = yl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ey.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c31.n;
                }
                if (yl1Var.k(i, l, obj)) {
                    g();
                    return c31.m;
                }
            }
        } else if (l == c31.d && yl1Var.k(i, l, c31.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            yl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = yl1Var.l(i);
            if (l2 != null && l2 != c31.e) {
                if (l2 == c31.d) {
                    if (yl1Var.k(i, l2, c31.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        yl1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    cv3 cv3Var = c31.j;
                    if (l2 == cv3Var) {
                        return c31.o;
                    }
                    if (l2 == c31.h) {
                        return c31.o;
                    }
                    if (l2 == c31.l) {
                        g();
                        return c31.o;
                    } else if (l2 != c31.g && yl1Var.k(i, l2, c31.f)) {
                        boolean z = l2 instanceof o9d;
                        if (z) {
                            l2 = ((o9d) l2).a;
                        }
                        if (B(l2)) {
                            yl1Var.o(i, c31.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            yl1Var.n(i, null);
                            return obj4;
                        }
                        yl1Var.o(i, cv3Var);
                        yl1Var.i();
                        if (z) {
                            g();
                        }
                        return c31.o;
                    }
                }
            } else if (j < (ey.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (yl1Var.k(i, l2, c31.h)) {
                    g();
                    return c31.o;
                }
            } else if (obj == null) {
                return c31.n;
            } else {
                if (yl1Var.k(i, l2, obj)) {
                    g();
                    return c31.m;
                }
            }
        }
    }

    public final int D(yl1 yl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        yl1Var.n(i, obj);
        if (z) {
            return E(yl1Var, i, obj, j, obj2, z);
        }
        Object l = yl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (yl1Var.k(i, null, c31.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (yl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof n9d) {
            yl1Var.n(i, null);
            if (A(l, obj)) {
                yl1Var.o(i, c31.i);
                return 0;
            }
            cv3 cv3Var = c31.k;
            if (yl1Var.h.getAndSet((i << 1) + 1, cv3Var) != cv3Var) {
                yl1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(yl1Var, i, obj, j, obj2, z);
    }

    public final int E(yl1 yl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = yl1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (yl1Var.k(i, null, c31.d)) {
                        break;
                    }
                } else if (z) {
                    if (yl1Var.k(i, null, c31.j)) {
                        yl1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (yl1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == c31.e) {
                if (yl1Var.k(i, l, c31.d)) {
                    break;
                }
            } else {
                cv3 cv3Var = c31.k;
                if (l == cv3Var) {
                    yl1Var.n(i, null);
                    return 5;
                } else if (l == c31.h) {
                    yl1Var.n(i, null);
                    return 5;
                } else if (l == c31.l) {
                    yl1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    yl1Var.n(i, null);
                    if (l instanceof o9d) {
                        l = ((o9d) l).a;
                    }
                    if (A(l, obj)) {
                        yl1Var.o(i, c31.i);
                        return 0;
                    }
                    if (yl1Var.h.getAndSet((i << 1) + 1, cv3Var) != cv3Var) {
                        yl1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        a31 a31Var = this;
        if (!a31Var.v()) {
            while (a31Var.j() <= j) {
                a31Var = this;
            }
            int i = c31.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = a31Var.j();
                    if (j3 != (ey.a.getLongVolatile(a31Var, j2) & 4611686018427387903L) || j3 != a31Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long longVolatile = unsafe.getLongVolatile(a31Var, j2);
                        if (unsafe.compareAndSwapLong(a31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        a31Var = this;
                    }
                    while (true) {
                        long j4 = a31Var.j();
                        Unsafe unsafe2 = ey.a;
                        long longVolatile2 = unsafe2.getLongVolatile(a31Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == a31Var.j()) {
                            break;
                        } else if (!z) {
                            a31Var = this;
                            unsafe2.compareAndSwapLong(a31Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            a31Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ey.a;
                        long longVolatile3 = unsafe3.getLongVolatile(a31Var, j2);
                        if (unsafe3.compareAndSwapLong(a31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        a31Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.v03 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.a(v03, java.lang.Object):java.lang.Object");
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
        cv3 cv3Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        a31 a31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ey.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(a31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                yl1 yl1Var = c31.a;
                if (unsafe4.compareAndSwapLong(a31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a31Var = this;
            }
        }
        cv3 cv3Var2 = c31.s;
        while (true) {
            Unsafe unsafe5 = ey.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, cv3Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != cv3Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ey.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ey.a;
                j = I;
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
                Unsafe unsafe6 = ey.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    cv3Var = c31.q;
                } else {
                    cv3Var = c31.r;
                }
                cv3 cv3Var3 = cv3Var;
                do {
                    unsafe2 = ey.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, cv3Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                oqc.a(1, objectVolatile);
                ((xz4) objectVolatile).invoke(k());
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
        a31 a31Var = this;
        Unsafe unsafe = ey.a;
        long longVolatile = unsafe.getLongVolatile(a31Var, I);
        long j = 1152921504606846975L;
        if (a31Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !a31Var.b(longVolatile & 1152921504606846975L);
        }
        wl1 wl1Var = xl1.b;
        if (z) {
            return wl1Var;
        }
        cv3 cv3Var = c31.j;
        yl1 yl1Var = (yl1) unsafe.getObjectVolatile(a31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(a31Var);
            long j2 = andIncrement & j;
            boolean r2 = a31Var.r(andIncrement, false);
            int i = c31.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (yl1Var.d != j4) {
                yl1 i3 = a31Var.i(j4, yl1Var);
                if (i3 == null) {
                    if (r2) {
                        return new vl1(a31Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    yl1Var = i3;
                }
            }
            int D = a31Var.D(yl1Var, i2, obj, j2, cv3Var, r2);
            fsc fscVar = fsc.a;
            if (D != 0) {
                if (D != 1) {
                    n9d n9dVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    yl1Var.b();
                                }
                                j = 1152921504606846975L;
                                a31Var = this;
                            } else {
                                if (j2 < m()) {
                                    yl1Var.b();
                                }
                                return new vl1(n());
                            }
                        } else {
                            wzb.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        yl1Var.i();
                        return new vl1(n());
                    } else {
                        if (cv3Var instanceof n9d) {
                            n9dVar = (n9d) cv3Var;
                        }
                        if (n9dVar != null) {
                            n9dVar.a(yl1Var, i2 + i);
                        }
                        yl1Var.i();
                        return wl1Var;
                    }
                } else {
                    return fscVar;
                }
            } else {
                yl1Var.b();
                return fscVar;
            }
        }
    }

    public final defpackage.yl1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.e(long):yl1");
    }

    public final void f(long j) {
        yl1 yl1Var = (yl1) ey.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ey.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a31 a31Var = this;
            if (unsafe.compareAndSwapLong(a31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c31.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (yl1Var.d != j4) {
                    yl1 h2 = a31Var.h(j4, yl1Var);
                    if (h2 != null) {
                        yl1Var = h2;
                    }
                }
                yl1 yl1Var2 = yl1Var;
                if (a31Var.C(yl1Var2, i, longVolatile, null) == c31.o) {
                    if (longVolatile < a31Var.o()) {
                        yl1Var2.b();
                    }
                } else {
                    yl1Var2.b();
                }
                this = a31Var;
                yl1Var = yl1Var2;
            }
            this = a31Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ey.a;
        long j = r;
        yl1 yl1Var = (yl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c31.b;
            if (o() <= andIncrement) {
                if (yl1Var.d < j2 && yl1Var.c() != null) {
                    w(j2, yl1Var);
                }
                p(1L);
                return;
            }
            if (yl1Var.d != j2) {
                b31 b31Var = b31.a;
                while (true) {
                    b2 = dj3.b(yl1Var, j2, b31Var);
                    if (pkf.b(b2)) {
                        break;
                    }
                    bga a = pkf.a(b2);
                    while (true) {
                        bga bgaVar = (bga) ey.a.getObjectVolatile(this, j);
                        if (bgaVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = ey.a;
                                if (unsafe.compareAndSwapObject(this, r, bgaVar, a)) {
                                    if (bgaVar.f()) {
                                        bgaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == bgaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                yl1 yl1Var2 = null;
                if (pkf.b(b2)) {
                    t();
                    w(j2, yl1Var);
                    p(1L);
                } else {
                    yl1 yl1Var3 = (yl1) pkf.a(b2);
                    long j3 = yl1Var3.d;
                    if (j3 > j2) {
                        long j4 = c31.b * j3;
                        if (!ey.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        yl1Var2 = yl1Var3;
                    }
                }
                if (yl1Var2 != null) {
                    yl1Var = yl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c31.b);
            Object l = yl1Var.l(i);
            boolean z = l instanceof n9d;
            long j5 = y;
            if (!z || andIncrement < ey.a.getLongVolatile(this, j5) || !yl1Var.k(i, l, c31.g)) {
                while (true) {
                    Object l2 = yl1Var.l(i);
                    if (l2 instanceof n9d) {
                        if (andIncrement < ey.a.getLongVolatile(this, j5)) {
                            if (yl1Var.k(i, l2, new o9d((n9d) l2))) {
                                break loop0;
                            }
                        } else if (yl1Var.k(i, l2, c31.g)) {
                            if (B(l2)) {
                                yl1Var.o(i, c31.d);
                                break;
                            } else {
                                yl1Var.o(i, c31.j);
                                yl1Var.i();
                            }
                        }
                    } else if (l2 != c31.j) {
                        if (l2 == null) {
                            if (yl1Var.k(i, l2, c31.e)) {
                                break loop0;
                            }
                        } else if (l2 == c31.d || l2 == c31.h || l2 == c31.i || l2 == c31.k || l2 == c31.l) {
                            break loop0;
                        } else if (l2 != c31.f) {
                            wd5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                yl1Var.o(i, c31.d);
                break;
            } else {
                yl1Var.o(i, c31.j);
                yl1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.yl1 h(long r16, defpackage.yl1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.h(long, yl1):yl1");
    }

    public final yl1 i(long j, yl1 yl1Var) {
        Object b2;
        yl1 yl1Var2;
        long j2;
        Unsafe unsafe;
        a31 a31Var = this;
        yl1 yl1Var3 = c31.a;
        b31 b31Var = b31.a;
        loop0: while (true) {
            b2 = dj3.b(yl1Var, j, b31Var);
            if (pkf.b(b2)) {
                break;
            }
            bga a = pkf.a(b2);
            while (true) {
                Unsafe unsafe2 = ey.a;
                long j3 = H;
                bga bgaVar = (bga) unsafe2.getObjectVolatile(a31Var, j3);
                if (bgaVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(a31Var, H, bgaVar, a)) {
                            if (bgaVar.f()) {
                                bgaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a31Var, j3) == bgaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        yl1 yl1Var4 = null;
        if (pkf.b(b2)) {
            a31Var.t();
            if (yl1Var.d * c31.b >= a31Var.m()) {
                return null;
            }
            yl1Var.b();
            return null;
        }
        yl1 yl1Var5 = (yl1) pkf.a(b2);
        long j4 = yl1Var5.d;
        if (j4 > j) {
            long j5 = j4 * c31.b;
            while (true) {
                Unsafe unsafe3 = ey.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(a31Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    yl1Var2 = yl1Var4;
                    j2 = j4;
                    break;
                }
                yl1Var2 = yl1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(a31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                a31Var = this;
                yl1Var4 = yl1Var2;
                j4 = j2;
            }
            if (j2 * c31.b < m()) {
                yl1Var5.b();
                return yl1Var2;
            }
            return yl1Var2;
        }
        return yl1Var5;
    }

    public final long j() {
        return ey.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ey.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return ey.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return ey.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((ey.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ey.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ey.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.toString():java.lang.String");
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

    public final void w(long r7, defpackage.yl1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a31.w(long, yl1):void");
    }

    public final Object x(v03 v03Var, Object obj) {
        ad1 ad1Var = new ad1(1, wbf.a(v03Var));
        ad1Var.s();
        ad1Var.resumeWith(new cu9(n()));
        Object q = ad1Var.q();
        if (q == r13.a) {
            return q;
        }
        return fsc.a;
    }

    public final void y(Object obj, ad1 ad1Var) {
        ad1Var.resumeWith(new cu9(n()));
    }

    public final void z(n9d n9dVar, boolean z) {
        Throwable n2;
        if (n9dVar instanceof yc1) {
            v03 v03Var = (v03) n9dVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            v03Var.resumeWith(new cu9(n2));
        } else if (n9dVar instanceof z21) {
            z21 z21Var = (z21) n9dVar;
            ad1 ad1Var = z21Var.b;
            ad1Var.getClass();
            z21Var.b = null;
            z21Var.a = c31.l;
            Throwable k = z21Var.c.k();
            if (k == null) {
                ad1Var.resumeWith(Boolean.FALSE);
            } else {
                ad1Var.resumeWith(new cu9(k));
            }
        } else {
            wd5.j(n9dVar, "Unexpected waiter: ");
        }
    }
}
