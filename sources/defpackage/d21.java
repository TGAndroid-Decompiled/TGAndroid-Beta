package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class d21 implements eg1 {
    public static final long E;
    public static final long F;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(d21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = wx.a;
        F = unsafe.objectFieldOffset(d21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(d21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(d21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(d21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(d21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(d21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(d21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        E = unsafe.objectFieldOffset(d21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(d21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(d21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(d21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(d21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(d21.class.getDeclaredField("closeHandler$volatile"));
    }

    public d21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            xk1 xk1Var = f21.a;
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
            xk1 xk1Var2 = new xk1(0L, null, this, 3);
            this.sendSegment$volatile = xk1Var2;
            this.receiveSegment$volatile = xk1Var2;
            if (v()) {
                xk1Var2 = f21.a;
                xk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = xk1Var2;
            this._closeCause$volatile = f21.s;
            return;
        }
        dma.i(xg4.n(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof zb1) {
            zb1 zb1Var = (zb1) obj;
            xk1 xk1Var = f21.a;
            xu5 b2 = zb1Var.b(chc.a, null);
            if (b2 == null) {
                return false;
            }
            zb1Var.e(b2);
            return true;
        }
        ka5.i(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof c21) {
            c21 c21Var = (c21) obj;
            bc1 bc1Var = c21Var.b;
            bc1Var.getClass();
            c21Var.b = null;
            c21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            xk1 xk1Var = f21.a;
            xu5 b2 = bc1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            bc1Var.e(b2);
            return true;
        } else if (obj instanceof zb1) {
            zb1 zb1Var = (zb1) obj;
            xk1 xk1Var2 = f21.a;
            xu5 b3 = zb1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            zb1Var.e(b3);
            return true;
        } else {
            ka5.i(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(xk1 xk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = xk1Var.h;
        Object l = xk1Var.l(i);
        long j2 = F;
        if (l == null) {
            if (j >= (wx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return f21.n;
                }
                if (xk1Var.k(i, l, obj)) {
                    g();
                    return f21.m;
                }
            }
        } else if (l == f21.d && xk1Var.k(i, l, f21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            xk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = xk1Var.l(i);
            if (l2 != null && l2 != f21.e) {
                if (l2 == f21.d) {
                    if (xk1Var.k(i, l2, f21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        xk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    xu5 xu5Var = f21.j;
                    if (l2 == xu5Var) {
                        return f21.o;
                    }
                    if (l2 == f21.h) {
                        return f21.o;
                    }
                    if (l2 == f21.l) {
                        g();
                        return f21.o;
                    } else if (l2 != f21.g && xk1Var.k(i, l2, f21.f)) {
                        boolean z = l2 instanceof owc;
                        if (z) {
                            l2 = ((owc) l2).a;
                        }
                        if (B(l2)) {
                            xk1Var.o(i, f21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            xk1Var.n(i, null);
                            return obj4;
                        }
                        xk1Var.o(i, xu5Var);
                        xk1Var.i();
                        if (z) {
                            g();
                        }
                        return f21.o;
                    }
                }
            } else if (j < (wx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (xk1Var.k(i, l2, f21.h)) {
                    g();
                    return f21.o;
                }
            } else if (obj == null) {
                return f21.n;
            } else {
                if (xk1Var.k(i, l2, obj)) {
                    g();
                    return f21.m;
                }
            }
        }
    }

    public final int D(xk1 xk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        xk1Var.n(i, obj);
        if (z) {
            return E(xk1Var, i, obj, j, obj2, z);
        }
        Object l = xk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (xk1Var.k(i, null, f21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (xk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof nwc) {
            xk1Var.n(i, null);
            if (A(l, obj)) {
                xk1Var.o(i, f21.i);
                return 0;
            }
            xu5 xu5Var = f21.k;
            if (xk1Var.h.getAndSet((i << 1) + 1, xu5Var) != xu5Var) {
                xk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(xk1Var, i, obj, j, obj2, z);
    }

    public final int E(xk1 xk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = xk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (xk1Var.k(i, null, f21.d)) {
                        break;
                    }
                } else if (z) {
                    if (xk1Var.k(i, null, f21.j)) {
                        xk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (xk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == f21.e) {
                if (xk1Var.k(i, l, f21.d)) {
                    break;
                }
            } else {
                xu5 xu5Var = f21.k;
                if (l == xu5Var) {
                    xk1Var.n(i, null);
                    return 5;
                } else if (l == f21.h) {
                    xk1Var.n(i, null);
                    return 5;
                } else if (l == f21.l) {
                    xk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    xk1Var.n(i, null);
                    if (l instanceof owc) {
                        l = ((owc) l).a;
                    }
                    if (A(l, obj)) {
                        xk1Var.o(i, f21.i);
                        return 0;
                    }
                    if (xk1Var.h.getAndSet((i << 1) + 1, xu5Var) != xu5Var) {
                        xk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        d21 d21Var = this;
        if (!d21Var.v()) {
            while (d21Var.j() <= j) {
                d21Var = this;
            }
            int i = f21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = d21Var.j();
                    if (j3 != (wx.a.getLongVolatile(d21Var, j2) & 4611686018427387903L) || j3 != d21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long longVolatile = unsafe.getLongVolatile(d21Var, j2);
                        if (unsafe.compareAndSwapLong(d21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        d21Var = this;
                    }
                    while (true) {
                        long j4 = d21Var.j();
                        Unsafe unsafe2 = wx.a;
                        long longVolatile2 = unsafe2.getLongVolatile(d21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == d21Var.j()) {
                            break;
                        } else if (!z) {
                            d21Var = this;
                            unsafe2.compareAndSwapLong(d21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            d21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = wx.a;
                        long longVolatile3 = unsafe3.getLongVolatile(d21Var, j2);
                        if (unsafe3.compareAndSwapLong(d21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        d21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.bz2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.a(bz2, java.lang.Object):java.lang.Object");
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
        xu5 xu5Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        d21 d21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = wx.a;
                long j4 = F;
                long longVolatile3 = unsafe4.getLongVolatile(d21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                xk1 xk1Var = f21.a;
                if (unsafe4.compareAndSwapLong(d21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                d21Var = this;
            }
        }
        xu5 xu5Var2 = f21.s;
        while (true) {
            Unsafe unsafe5 = wx.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, xu5Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != xu5Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = wx.a;
                j3 = F;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = wx.a;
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
                Unsafe unsafe6 = wx.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    xu5Var = f21.q;
                } else {
                    xu5Var = f21.r;
                }
                xu5 xu5Var3 = xu5Var;
                do {
                    unsafe2 = wx.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, xu5Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                nfc.a(1, objectVolatile);
                ((av4) objectVolatile).invoke(k());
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
        d21 d21Var = this;
        Unsafe unsafe = wx.a;
        long longVolatile = unsafe.getLongVolatile(d21Var, F);
        long j = 1152921504606846975L;
        if (d21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !d21Var.b(longVolatile & 1152921504606846975L);
        }
        vk1 vk1Var = wk1.b;
        if (z) {
            return vk1Var;
        }
        xu5 xu5Var = f21.j;
        xk1 xk1Var = (xk1) unsafe.getObjectVolatile(d21Var, E);
        while (true) {
            long andIncrement = b.getAndIncrement(d21Var);
            long j2 = andIncrement & j;
            boolean r2 = d21Var.r(andIncrement, false);
            int i = f21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (xk1Var.d != j4) {
                xk1 i3 = d21Var.i(j4, xk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new uk1(d21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    xk1Var = i3;
                }
            }
            int D = d21Var.D(xk1Var, i2, obj, j2, xu5Var, r2);
            chc chcVar = chc.a;
            if (D != 0) {
                if (D != 1) {
                    nwc nwcVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    xk1Var.b();
                                }
                                j = 1152921504606846975L;
                                d21Var = this;
                            } else {
                                if (j2 < m()) {
                                    xk1Var.b();
                                }
                                return new uk1(n());
                            }
                        } else {
                            fpb.c("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        xk1Var.i();
                        return new uk1(n());
                    } else {
                        if (xu5Var instanceof nwc) {
                            nwcVar = (nwc) xu5Var;
                        }
                        if (nwcVar != null) {
                            nwcVar.a(xk1Var, i2 + i);
                        }
                        xk1Var.i();
                        return vk1Var;
                    }
                } else {
                    return chcVar;
                }
            } else {
                xk1Var.b();
                return chcVar;
            }
        }
    }

    public final defpackage.xk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.e(long):xk1");
    }

    public final void f(long j) {
        xk1 xk1Var = (xk1) wx.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = wx.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            d21 d21Var = this;
            if (unsafe.compareAndSwapLong(d21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = f21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (xk1Var.d != j4) {
                    xk1 h2 = d21Var.h(j4, xk1Var);
                    if (h2 != null) {
                        xk1Var = h2;
                    }
                }
                xk1 xk1Var2 = xk1Var;
                if (d21Var.C(xk1Var2, i, longVolatile, null) == f21.o) {
                    if (longVolatile < d21Var.o()) {
                        xk1Var2.b();
                    }
                } else {
                    xk1Var2.b();
                }
                this = d21Var;
                xk1Var = xk1Var2;
            }
            this = d21Var;
        }
    }

    public final void g() {
        Object b2;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = wx.a;
        long j = r;
        xk1 xk1Var = (xk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / f21.b;
            if (o() <= andIncrement) {
                if (xk1Var.d < j2 && xk1Var.c() != null) {
                    w(j2, xk1Var);
                }
                p(1L);
                return;
            }
            if (xk1Var.d != j2) {
                e21 e21Var = e21.a;
                while (true) {
                    b2 = zf3.b(xk1Var, j2, e21Var);
                    if (d7f.b(b2)) {
                        break;
                    }
                    k6a a = d7f.a(b2);
                    while (true) {
                        k6a k6aVar = (k6a) wx.a.getObjectVolatile(this, j);
                        if (k6aVar.d >= a.d) {
                            break;
                        } else if (a.j()) {
                            do {
                                unsafe = wx.a;
                                if (unsafe.compareAndSwapObject(this, r, k6aVar, a)) {
                                    if (k6aVar.f()) {
                                        k6aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == k6aVar);
                            if (a.f()) {
                                a.e();
                            }
                        }
                    }
                }
                xk1 xk1Var2 = null;
                if (d7f.b(b2)) {
                    t();
                    w(j2, xk1Var);
                    p(1L);
                } else {
                    xk1 xk1Var3 = (xk1) d7f.a(b2);
                    long j3 = xk1Var3.d;
                    if (j3 > j2) {
                        long j4 = f21.b * j3;
                        if (!wx.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        xk1Var2 = xk1Var3;
                    }
                }
                if (xk1Var2 != null) {
                    xk1Var = xk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % f21.b);
            Object l = xk1Var.l(i);
            boolean z = l instanceof nwc;
            long j5 = y;
            if (!z || andIncrement < wx.a.getLongVolatile(this, j5) || !xk1Var.k(i, l, f21.g)) {
                while (true) {
                    Object l2 = xk1Var.l(i);
                    if (l2 instanceof nwc) {
                        if (andIncrement < wx.a.getLongVolatile(this, j5)) {
                            if (xk1Var.k(i, l2, new owc((nwc) l2))) {
                                break loop0;
                            }
                        } else if (xk1Var.k(i, l2, f21.g)) {
                            if (B(l2)) {
                                xk1Var.o(i, f21.d);
                                break;
                            } else {
                                xk1Var.o(i, f21.j);
                                xk1Var.i();
                            }
                        }
                    } else if (l2 != f21.j) {
                        if (l2 == null) {
                            if (xk1Var.k(i, l2, f21.e)) {
                                break loop0;
                            }
                        } else if (l2 == f21.d || l2 == f21.h || l2 == f21.i || l2 == f21.k || l2 == f21.l) {
                            break loop0;
                        } else if (l2 != f21.f) {
                            ka5.i(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                xk1Var.o(i, f21.d);
                break;
            } else {
                xk1Var.o(i, f21.j);
                xk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.xk1 h(long r16, defpackage.xk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.h(long, xk1):xk1");
    }

    public final xk1 i(long j, xk1 xk1Var) {
        Object b2;
        xk1 xk1Var2;
        long j2;
        Unsafe unsafe;
        d21 d21Var = this;
        xk1 xk1Var3 = f21.a;
        e21 e21Var = e21.a;
        loop0: while (true) {
            b2 = zf3.b(xk1Var, j, e21Var);
            if (d7f.b(b2)) {
                break;
            }
            k6a a = d7f.a(b2);
            while (true) {
                Unsafe unsafe2 = wx.a;
                long j3 = E;
                k6a k6aVar = (k6a) unsafe2.getObjectVolatile(d21Var, j3);
                if (k6aVar.d >= a.d) {
                    break loop0;
                } else if (a.j()) {
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(d21Var, E, k6aVar, a)) {
                            if (k6aVar.f()) {
                                k6aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(d21Var, j3) == k6aVar);
                    if (a.f()) {
                        a.e();
                    }
                }
            }
        }
        xk1 xk1Var4 = null;
        if (d7f.b(b2)) {
            d21Var.t();
            if (xk1Var.d * f21.b >= d21Var.m()) {
                return null;
            }
            xk1Var.b();
            return null;
        }
        xk1 xk1Var5 = (xk1) d7f.a(b2);
        long j4 = xk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * f21.b;
            while (true) {
                Unsafe unsafe3 = wx.a;
                long j6 = F;
                long longVolatile = unsafe3.getLongVolatile(d21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    xk1Var2 = xk1Var4;
                    j2 = j4;
                    break;
                }
                xk1Var2 = xk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(d21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                d21Var = this;
                xk1Var4 = xk1Var2;
                j4 = j2;
            }
            if (j2 * f21.b < m()) {
                xk1Var5.b();
                return xk1Var2;
            }
            return xk1Var2;
        }
        return xk1Var5;
    }

    public final long j() {
        return wx.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) wx.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return wx.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return wx.a.getLongVolatile(this, F) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((wx.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(wx.a.getLongVolatile(this, F), true);
    }

    public final void t() {
        r(wx.a.getLongVolatile(this, F), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.toString():java.lang.String");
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

    public final void w(long r7, defpackage.xk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d21.w(long, xk1):void");
    }

    public final Object x(bz2 bz2Var, Object obj) {
        bc1 bc1Var = new bc1(1, lye.a(bz2Var));
        bc1Var.s();
        bc1Var.resumeWith(new il9(n()));
        Object q = bc1Var.q();
        if (q == xz2.a) {
            return q;
        }
        return chc.a;
    }

    public final void y(Object obj, bc1 bc1Var) {
        bc1Var.resumeWith(new il9(n()));
    }

    public final void z(nwc nwcVar, boolean z) {
        Throwable n2;
        if (nwcVar instanceof zb1) {
            bz2 bz2Var = (bz2) nwcVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            bz2Var.resumeWith(new il9(n2));
        } else if (nwcVar instanceof c21) {
            c21 c21Var = (c21) nwcVar;
            bc1 bc1Var = c21Var.b;
            bc1Var.getClass();
            c21Var.b = null;
            c21Var.a = f21.l;
            Throwable k = c21Var.c.k();
            if (k == null) {
                bc1Var.resumeWith(Boolean.FALSE);
            } else {
                bc1Var.resumeWith(new il9(k));
            }
        } else {
            ka5.i(nwcVar, "Unexpected waiter: ");
        }
    }
}
