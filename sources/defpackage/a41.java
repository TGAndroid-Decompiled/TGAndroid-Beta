package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class a41 implements ci1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(a41.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ez.a;
        I = unsafe.objectFieldOffset(a41.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(a41.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(a41.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(a41.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(a41.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(a41.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(a41.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(a41.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(a41.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(a41.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(a41.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(a41.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(a41.class.getDeclaredField("closeHandler$volatile"));
    }

    public a41(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            wm1 wm1Var = c41.a;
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
            wm1 wm1Var2 = new wm1(0L, null, this, 3);
            this.sendSegment$volatile = wm1Var2;
            this.receiveSegment$volatile = wm1Var2;
            if (v()) {
                wm1Var2 = c41.a;
                wm1Var2.getClass();
            }
            this.bufferEndSegment$volatile = wm1Var2;
            this._closeCause$volatile = c41.s;
            return;
        }
        vga.n(rl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof xd1) {
            xd1 xd1Var = (xd1) obj;
            wm1 wm1Var = c41.a;
            e36 b2 = xd1Var.b(nuc.a, null);
            if (b2 == null) {
                return false;
            }
            xd1Var.e(b2);
            return true;
        }
        ff5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof z31) {
            z31 z31Var = (z31) obj;
            zd1 zd1Var = z31Var.b;
            zd1Var.getClass();
            z31Var.b = null;
            z31Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            wm1 wm1Var = c41.a;
            e36 b2 = zd1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            zd1Var.e(b2);
            return true;
        } else if (obj instanceof xd1) {
            xd1 xd1Var = (xd1) obj;
            wm1 wm1Var2 = c41.a;
            e36 b3 = xd1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            xd1Var.e(b3);
            return true;
        } else {
            ff5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(wm1 wm1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = wm1Var.h;
        Object l = wm1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return c41.n;
                }
                if (wm1Var.k(i, l, obj)) {
                    g();
                    return c41.m;
                }
            }
        } else if (l == c41.d && wm1Var.k(i, l, c41.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            wm1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = wm1Var.l(i);
            if (l2 != null && l2 != c41.e) {
                if (l2 == c41.d) {
                    if (wm1Var.k(i, l2, c41.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        wm1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    e36 e36Var = c41.j;
                    if (l2 == e36Var) {
                        return c41.o;
                    }
                    if (l2 == c41.h) {
                        return c41.o;
                    }
                    if (l2 == c41.l) {
                        g();
                        return c41.o;
                    } else if (l2 != c41.g && wm1Var.k(i, l2, c41.f)) {
                        boolean z = l2 instanceof acd;
                        if (z) {
                            l2 = ((acd) l2).a;
                        }
                        if (B(l2)) {
                            wm1Var.o(i, c41.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            wm1Var.n(i, null);
                            return obj4;
                        }
                        wm1Var.o(i, e36Var);
                        wm1Var.i();
                        if (z) {
                            g();
                        }
                        return c41.o;
                    }
                }
            } else if (j < (ez.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (wm1Var.k(i, l2, c41.h)) {
                    g();
                    return c41.o;
                }
            } else if (obj == null) {
                return c41.n;
            } else {
                if (wm1Var.k(i, l2, obj)) {
                    g();
                    return c41.m;
                }
            }
        }
    }

    public final int D(wm1 wm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        wm1Var.n(i, obj);
        if (z) {
            return E(wm1Var, i, obj, j, obj2, z);
        }
        Object l = wm1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (wm1Var.k(i, null, c41.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (wm1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof zbd) {
            wm1Var.n(i, null);
            if (A(l, obj)) {
                wm1Var.o(i, c41.i);
                return 0;
            }
            e36 e36Var = c41.k;
            if (wm1Var.h.getAndSet((i << 1) + 1, e36Var) != e36Var) {
                wm1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(wm1Var, i, obj, j, obj2, z);
    }

    public final int E(wm1 wm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = wm1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (wm1Var.k(i, null, c41.d)) {
                        break;
                    }
                } else if (z) {
                    if (wm1Var.k(i, null, c41.j)) {
                        wm1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (wm1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == c41.e) {
                if (wm1Var.k(i, l, c41.d)) {
                    break;
                }
            } else {
                e36 e36Var = c41.k;
                if (l == e36Var) {
                    wm1Var.n(i, null);
                    return 5;
                } else if (l == c41.h) {
                    wm1Var.n(i, null);
                    return 5;
                } else if (l == c41.l) {
                    wm1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    wm1Var.n(i, null);
                    if (l instanceof acd) {
                        l = ((acd) l).a;
                    }
                    if (A(l, obj)) {
                        wm1Var.o(i, c41.i);
                        return 0;
                    }
                    if (wm1Var.h.getAndSet((i << 1) + 1, e36Var) != e36Var) {
                        wm1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        a41 a41Var = this;
        if (!a41Var.v()) {
            while (a41Var.j() <= j) {
                a41Var = this;
            }
            int i = c41.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = a41Var.j();
                    if (j3 != (ez.a.getLongVolatile(a41Var, j2) & 4611686018427387903L) || j3 != a41Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long longVolatile = unsafe.getLongVolatile(a41Var, j2);
                        if (unsafe.compareAndSwapLong(a41Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        a41Var = this;
                    }
                    while (true) {
                        long j4 = a41Var.j();
                        Unsafe unsafe2 = ez.a;
                        long longVolatile2 = unsafe2.getLongVolatile(a41Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == a41Var.j()) {
                            break;
                        } else if (!z) {
                            a41Var = this;
                            unsafe2.compareAndSwapLong(a41Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            a41Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ez.a;
                        long longVolatile3 = unsafe3.getLongVolatile(a41Var, j2);
                        if (unsafe3.compareAndSwapLong(a41Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        a41Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.x13 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.a(x13, java.lang.Object):java.lang.Object");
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
        e36 e36Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        a41 a41Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ez.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(a41Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                wm1 wm1Var = c41.a;
                if (unsafe4.compareAndSwapLong(a41Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                a41Var = this;
            }
        }
        e36 e36Var2 = c41.s;
        while (true) {
            Unsafe unsafe5 = ez.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, e36Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != e36Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ez.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ez.a;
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
                Unsafe unsafe6 = ez.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    e36Var = c41.q;
                } else {
                    e36Var = c41.r;
                }
                e36 e36Var3 = e36Var;
                do {
                    unsafe2 = ez.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, e36Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                wsc.a(1, objectVolatile);
                ((c15) objectVolatile).invoke(k());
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
        a41 a41Var = this;
        Unsafe unsafe = ez.a;
        long longVolatile = unsafe.getLongVolatile(a41Var, I);
        long j = 1152921504606846975L;
        if (a41Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !a41Var.b(longVolatile & 1152921504606846975L);
        }
        um1 um1Var = vm1.b;
        if (z) {
            return um1Var;
        }
        e36 e36Var = c41.j;
        wm1 wm1Var = (wm1) unsafe.getObjectVolatile(a41Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(a41Var);
            long j2 = andIncrement & j;
            boolean r2 = a41Var.r(andIncrement, false);
            int i = c41.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (wm1Var.d != j4) {
                wm1 i3 = a41Var.i(j4, wm1Var);
                if (i3 == null) {
                    if (r2) {
                        return new tm1(a41Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    wm1Var = i3;
                }
            }
            int D = a41Var.D(wm1Var, i2, obj, j2, e36Var, r2);
            nuc nucVar = nuc.a;
            if (D != 0) {
                if (D != 1) {
                    zbd zbdVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    wm1Var.b();
                                }
                                j = 1152921504606846975L;
                                a41Var = this;
                            } else {
                                if (j2 < m()) {
                                    wm1Var.b();
                                }
                                return new tm1(n());
                            }
                        } else {
                            w5c.h("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        wm1Var.i();
                        return new tm1(n());
                    } else {
                        if (e36Var instanceof zbd) {
                            zbdVar = (zbd) e36Var;
                        }
                        if (zbdVar != null) {
                            zbdVar.a(wm1Var, i2 + i);
                        }
                        wm1Var.i();
                        return um1Var;
                    }
                } else {
                    return nucVar;
                }
            } else {
                wm1Var.b();
                return nucVar;
            }
        }
    }

    public final defpackage.wm1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.e(long):wm1");
    }

    public final void f(long j) {
        wm1 wm1Var = (wm1) ez.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ez.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            a41 a41Var = this;
            if (unsafe.compareAndSwapLong(a41Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = c41.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (wm1Var.d != j4) {
                    wm1 h2 = a41Var.h(j4, wm1Var);
                    if (h2 != null) {
                        wm1Var = h2;
                    }
                }
                wm1 wm1Var2 = wm1Var;
                if (a41Var.C(wm1Var2, i, longVolatile, null) == c41.o) {
                    if (longVolatile < a41Var.o()) {
                        wm1Var2.b();
                    }
                } else {
                    wm1Var2.b();
                }
                this = a41Var;
                wm1Var = wm1Var2;
            }
            this = a41Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ez.a;
        long j = r;
        wm1 wm1Var = (wm1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / c41.b;
            if (o() <= andIncrement) {
                if (wm1Var.d < j2 && wm1Var.c() != null) {
                    w(j2, wm1Var);
                }
                p(1L);
                return;
            }
            if (wm1Var.d != j2) {
                b41 b41Var = b41.a;
                while (true) {
                    b2 = ik3.b(wm1Var, j2, b41Var);
                    if (cnf.b(b2)) {
                        break;
                    }
                    rha a = cnf.a(b2);
                    while (true) {
                        rha rhaVar = (rha) ez.a.getObjectVolatile(this, j);
                        if (rhaVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = ez.a;
                                if (unsafe.compareAndSwapObject(this, r, rhaVar, a)) {
                                    if (rhaVar.f()) {
                                        rhaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == rhaVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                wm1 wm1Var2 = null;
                if (cnf.b(b2)) {
                    t();
                    w(j2, wm1Var);
                    p(1L);
                } else {
                    wm1 wm1Var3 = (wm1) cnf.a(b2);
                    long j3 = wm1Var3.d;
                    if (j3 > j2) {
                        long j4 = c41.b * j3;
                        if (!ez.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        wm1Var2 = wm1Var3;
                    }
                }
                if (wm1Var2 != null) {
                    wm1Var = wm1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % c41.b);
            Object l = wm1Var.l(i);
            boolean z = l instanceof zbd;
            long j5 = y;
            if (!z || andIncrement < ez.a.getLongVolatile(this, j5) || !wm1Var.k(i, l, c41.g)) {
                while (true) {
                    Object l2 = wm1Var.l(i);
                    if (l2 instanceof zbd) {
                        if (andIncrement < ez.a.getLongVolatile(this, j5)) {
                            if (wm1Var.k(i, l2, new acd((zbd) l2))) {
                                break loop0;
                            }
                        } else if (wm1Var.k(i, l2, c41.g)) {
                            if (B(l2)) {
                                wm1Var.o(i, c41.d);
                                break;
                            } else {
                                wm1Var.o(i, c41.j);
                                wm1Var.i();
                            }
                        }
                    } else if (l2 != c41.j) {
                        if (l2 == null) {
                            if (wm1Var.k(i, l2, c41.e)) {
                                break loop0;
                            }
                        } else if (l2 == c41.d || l2 == c41.h || l2 == c41.i || l2 == c41.k || l2 == c41.l) {
                            break loop0;
                        } else if (l2 != c41.f) {
                            ff5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                wm1Var.o(i, c41.d);
                break;
            } else {
                wm1Var.o(i, c41.j);
                wm1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.wm1 h(long r16, defpackage.wm1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.h(long, wm1):wm1");
    }

    public final wm1 i(long j, wm1 wm1Var) {
        Object b2;
        wm1 wm1Var2;
        long j2;
        Unsafe unsafe;
        a41 a41Var = this;
        wm1 wm1Var3 = c41.a;
        b41 b41Var = b41.a;
        loop0: while (true) {
            b2 = ik3.b(wm1Var, j, b41Var);
            if (cnf.b(b2)) {
                break;
            }
            rha a = cnf.a(b2);
            while (true) {
                Unsafe unsafe2 = ez.a;
                long j3 = H;
                rha rhaVar = (rha) unsafe2.getObjectVolatile(a41Var, j3);
                if (rhaVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = ez.a;
                        if (unsafe.compareAndSwapObject(a41Var, H, rhaVar, a)) {
                            if (rhaVar.f()) {
                                rhaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(a41Var, j3) == rhaVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        wm1 wm1Var4 = null;
        if (cnf.b(b2)) {
            a41Var.t();
            if (wm1Var.d * c41.b >= a41Var.m()) {
                return null;
            }
            wm1Var.b();
            return null;
        }
        wm1 wm1Var5 = (wm1) cnf.a(b2);
        long j4 = wm1Var5.d;
        if (j4 > j) {
            long j5 = j4 * c41.b;
            while (true) {
                Unsafe unsafe3 = ez.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(a41Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    wm1Var2 = wm1Var4;
                    j2 = j4;
                    break;
                }
                wm1Var2 = wm1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(a41Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                a41Var = this;
                wm1Var4 = wm1Var2;
                j4 = j2;
            }
            if (j2 * c41.b < m()) {
                wm1Var5.b();
                return wm1Var2;
            }
            return wm1Var2;
        }
        return wm1Var5;
    }

    public final long j() {
        return ez.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ez.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return ez.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return ez.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((ez.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ez.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ez.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.toString():java.lang.String");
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

    public final void w(long r7, defpackage.wm1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a41.w(long, wm1):void");
    }

    public final Object x(x13 x13Var, Object obj) {
        zd1 zd1Var = new zd1(1, jef.a(x13Var));
        zd1Var.s();
        zd1Var.resumeWith(new tv9(n()));
        Object q = zd1Var.q();
        if (q == t23.a) {
            return q;
        }
        return nuc.a;
    }

    public final void y(Object obj, zd1 zd1Var) {
        zd1Var.resumeWith(new tv9(n()));
    }

    public final void z(zbd zbdVar, boolean z) {
        Throwable n2;
        if (zbdVar instanceof xd1) {
            x13 x13Var = (x13) zbdVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            x13Var.resumeWith(new tv9(n2));
        } else if (zbdVar instanceof z31) {
            z31 z31Var = (z31) zbdVar;
            zd1 zd1Var = z31Var.b;
            zd1Var.getClass();
            z31Var.b = null;
            z31Var.a = c41.l;
            Throwable k = z31Var.c.k();
            if (k == null) {
                zd1Var.resumeWith(Boolean.FALSE);
            } else {
                zd1Var.resumeWith(new tv9(k));
            }
        } else {
            ff5.j(zbdVar, "Unexpected waiter: ");
        }
    }
}
