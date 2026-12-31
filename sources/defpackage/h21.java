package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class h21 implements ag1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(h21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = jy.a;
        I = unsafe.objectFieldOffset(h21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(h21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(h21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(h21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(h21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(h21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(h21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(h21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(h21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(h21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(h21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(h21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(h21.class.getDeclaredField("closeHandler$volatile"));
    }

    public h21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            nk1 nk1Var = j21.a;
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
            nk1 nk1Var2 = new nk1(0L, null, this, 3);
            this.sendSegment$volatile = nk1Var2;
            this.receiveSegment$volatile = nk1Var2;
            if (v()) {
                nk1Var2 = j21.a;
                nk1Var2.getClass();
            }
            this.bufferEndSegment$volatile = nk1Var2;
            this._closeCause$volatile = j21.s;
            return;
        }
        qba.n(of4.q(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof vb1) {
            vb1 vb1Var = (vb1) obj;
            nk1 nk1Var = j21.a;
            xt2 b2 = vb1Var.b(fgf.a, null);
            if (b2 == null) {
                return false;
            }
            vb1Var.e(b2);
            return true;
        }
        c85.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof g21) {
            g21 g21Var = (g21) obj;
            xb1 xb1Var = g21Var.b;
            xb1Var.getClass();
            g21Var.b = null;
            g21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            nk1 nk1Var = j21.a;
            xt2 b2 = xb1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            xb1Var.e(b2);
            return true;
        } else if (obj instanceof vb1) {
            vb1 vb1Var = (vb1) obj;
            nk1 nk1Var2 = j21.a;
            xt2 b3 = vb1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            vb1Var.e(b3);
            return true;
        } else {
            c85.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(nk1 nk1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = nk1Var.h;
        Object l = nk1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (jy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return j21.n;
                }
                if (nk1Var.k(i, l, obj)) {
                    g();
                    return j21.m;
                }
            }
        } else if (l == j21.d && nk1Var.k(i, l, j21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            nk1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = nk1Var.l(i);
            if (l2 != null && l2 != j21.e) {
                if (l2 == j21.d) {
                    if (nk1Var.k(i, l2, j21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        nk1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    xt2 xt2Var = j21.j;
                    if (l2 == xt2Var) {
                        return j21.o;
                    }
                    if (l2 == j21.h) {
                        return j21.o;
                    }
                    if (l2 == j21.l) {
                        g();
                        return j21.o;
                    } else if (l2 != j21.g && nk1Var.k(i, l2, j21.f)) {
                        boolean z = l2 instanceof rxf;
                        if (z) {
                            l2 = ((rxf) l2).a;
                        }
                        if (B(l2)) {
                            nk1Var.o(i, j21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            nk1Var.n(i, null);
                            return obj4;
                        }
                        nk1Var.o(i, xt2Var);
                        nk1Var.i();
                        if (z) {
                            g();
                        }
                        return j21.o;
                    }
                }
            } else if (j < (jy.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (nk1Var.k(i, l2, j21.h)) {
                    g();
                    return j21.o;
                }
            } else if (obj == null) {
                return j21.n;
            } else {
                if (nk1Var.k(i, l2, obj)) {
                    g();
                    return j21.m;
                }
            }
        }
    }

    public final int D(nk1 nk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        nk1Var.n(i, obj);
        if (z) {
            return E(nk1Var, i, obj, j, obj2, z);
        }
        Object l = nk1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (nk1Var.k(i, null, j21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (nk1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof qxf) {
            nk1Var.n(i, null);
            if (A(l, obj)) {
                nk1Var.o(i, j21.i);
                return 0;
            }
            xt2 xt2Var = j21.k;
            if (nk1Var.h.getAndSet((i << 1) + 1, xt2Var) != xt2Var) {
                nk1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(nk1Var, i, obj, j, obj2, z);
    }

    public final int E(nk1 nk1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = nk1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (nk1Var.k(i, null, j21.d)) {
                        break;
                    }
                } else if (z) {
                    if (nk1Var.k(i, null, j21.j)) {
                        nk1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (nk1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == j21.e) {
                if (nk1Var.k(i, l, j21.d)) {
                    break;
                }
            } else {
                xt2 xt2Var = j21.k;
                if (l == xt2Var) {
                    nk1Var.n(i, null);
                    return 5;
                } else if (l == j21.h) {
                    nk1Var.n(i, null);
                    return 5;
                } else if (l == j21.l) {
                    nk1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    nk1Var.n(i, null);
                    if (l instanceof rxf) {
                        l = ((rxf) l).a;
                    }
                    if (A(l, obj)) {
                        nk1Var.o(i, j21.i);
                        return 0;
                    }
                    if (nk1Var.h.getAndSet((i << 1) + 1, xt2Var) != xt2Var) {
                        nk1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        h21 h21Var = this;
        if (!h21Var.v()) {
            while (h21Var.j() <= j) {
                h21Var = this;
            }
            int i = j21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = h21Var.j();
                    if (j3 != (jy.a.getLongVolatile(h21Var, j2) & 4611686018427387903L) || j3 != h21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long longVolatile = unsafe.getLongVolatile(h21Var, j2);
                        if (unsafe.compareAndSwapLong(h21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        h21Var = this;
                    }
                    while (true) {
                        long j4 = h21Var.j();
                        Unsafe unsafe2 = jy.a;
                        long longVolatile2 = unsafe2.getLongVolatile(h21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == h21Var.j()) {
                            break;
                        } else if (!z) {
                            h21Var = this;
                            unsafe2.compareAndSwapLong(h21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            h21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = jy.a;
                        long longVolatile3 = unsafe3.getLongVolatile(h21Var, j2);
                        if (unsafe3.compareAndSwapLong(h21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        h21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.hx2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.a(hx2, java.lang.Object):java.lang.Object");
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
        xt2 xt2Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        h21 h21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = jy.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(h21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                nk1 nk1Var = j21.a;
                if (unsafe4.compareAndSwapLong(h21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                h21Var = this;
            }
        }
        xt2 xt2Var2 = j21.s;
        while (true) {
            Unsafe unsafe5 = jy.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, xt2Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != xt2Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = jy.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = jy.a;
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
                Unsafe unsafe6 = jy.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    xt2Var = j21.q;
                } else {
                    xt2Var = j21.r;
                }
                xt2 xt2Var3 = xt2Var;
                do {
                    unsafe2 = jy.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, xt2Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                pef.a(1, objectVolatile);
                ((hu4) objectVolatile).invoke(k());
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
        h21 h21Var = this;
        Unsafe unsafe = jy.a;
        long longVolatile = unsafe.getLongVolatile(h21Var, I);
        long j = 1152921504606846975L;
        if (h21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !h21Var.b(longVolatile & 1152921504606846975L);
        }
        lk1 lk1Var = mk1.b;
        if (z) {
            return lk1Var;
        }
        xt2 xt2Var = j21.j;
        nk1 nk1Var = (nk1) unsafe.getObjectVolatile(h21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(h21Var);
            long j2 = andIncrement & j;
            boolean r2 = h21Var.r(andIncrement, false);
            int i = j21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (nk1Var.d != j4) {
                nk1 i3 = h21Var.i(j4, nk1Var);
                if (i3 == null) {
                    if (r2) {
                        return new kk1(h21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    nk1Var = i3;
                }
            }
            int D = h21Var.D(nk1Var, i2, obj, j2, xt2Var, r2);
            fgf fgfVar = fgf.a;
            if (D != 0) {
                if (D != 1) {
                    qxf qxfVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    nk1Var.b();
                                }
                                j = 1152921504606846975L;
                                h21Var = this;
                            } else {
                                if (j2 < m()) {
                                    nk1Var.b();
                                }
                                return new kk1(n());
                            }
                        } else {
                            une.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        nk1Var.i();
                        return new kk1(n());
                    } else {
                        if (xt2Var instanceof qxf) {
                            qxfVar = (qxf) xt2Var;
                        }
                        if (qxfVar != null) {
                            qxfVar.a(nk1Var, i2 + i);
                        }
                        nk1Var.i();
                        return lk1Var;
                    }
                } else {
                    return fgfVar;
                }
            } else {
                nk1Var.b();
                return fgfVar;
            }
        }
    }

    public final defpackage.nk1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.e(long):nk1");
    }

    public final void f(long j) {
        nk1 nk1Var = (nk1) jy.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = jy.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            h21 h21Var = this;
            if (unsafe.compareAndSwapLong(h21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = j21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (nk1Var.d != j4) {
                    nk1 h2 = h21Var.h(j4, nk1Var);
                    if (h2 != null) {
                        nk1Var = h2;
                    }
                }
                nk1 nk1Var2 = nk1Var;
                if (h21Var.C(nk1Var2, i, longVolatile, null) == j21.o) {
                    if (longVolatile < h21Var.o()) {
                        nk1Var2.b();
                    }
                } else {
                    nk1Var2.b();
                }
                this = h21Var;
                nk1Var = nk1Var2;
            }
            this = h21Var;
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = jy.a;
        long j = r;
        nk1 nk1Var = (nk1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / j21.b;
            if (o() <= andIncrement) {
                if (nk1Var.d < j2 && nk1Var.c() != null) {
                    w(j2, nk1Var);
                }
                p(1L);
                return;
            }
            if (nk1Var.d != j2) {
                i21 i21Var = i21.a;
                while (true) {
                    a = ps3.a(nk1Var, j2, i21Var);
                    if (w8i.b(a)) {
                        break;
                    }
                    j3a a2 = w8i.a(a);
                    while (true) {
                        j3a j3aVar = (j3a) jy.a.getObjectVolatile(this, j);
                        if (j3aVar.d >= a2.d) {
                            break;
                        } else if (a2.j()) {
                            do {
                                unsafe = jy.a;
                                if (unsafe.compareAndSwapObject(this, r, j3aVar, a2)) {
                                    if (j3aVar.f()) {
                                        j3aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == j3aVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                nk1 nk1Var2 = null;
                if (w8i.b(a)) {
                    t();
                    w(j2, nk1Var);
                    p(1L);
                } else {
                    nk1 nk1Var3 = (nk1) w8i.a(a);
                    long j3 = nk1Var3.d;
                    if (j3 > j2) {
                        long j4 = j21.b * j3;
                        if (!jy.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        nk1Var2 = nk1Var3;
                    }
                }
                if (nk1Var2 != null) {
                    nk1Var = nk1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % j21.b);
            Object l = nk1Var.l(i);
            boolean z = l instanceof qxf;
            long j5 = y;
            if (!z || andIncrement < jy.a.getLongVolatile(this, j5) || !nk1Var.k(i, l, j21.g)) {
                while (true) {
                    Object l2 = nk1Var.l(i);
                    if (l2 instanceof qxf) {
                        if (andIncrement < jy.a.getLongVolatile(this, j5)) {
                            if (nk1Var.k(i, l2, new rxf((qxf) l2))) {
                                break loop0;
                            }
                        } else if (nk1Var.k(i, l2, j21.g)) {
                            if (B(l2)) {
                                nk1Var.o(i, j21.d);
                                break;
                            } else {
                                nk1Var.o(i, j21.j);
                                nk1Var.i();
                            }
                        }
                    } else if (l2 != j21.j) {
                        if (l2 == null) {
                            if (nk1Var.k(i, l2, j21.e)) {
                                break loop0;
                            }
                        } else if (l2 == j21.d || l2 == j21.h || l2 == j21.i || l2 == j21.k || l2 == j21.l) {
                            break loop0;
                        } else if (l2 != j21.f) {
                            c85.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                nk1Var.o(i, j21.d);
                break;
            } else {
                nk1Var.o(i, j21.j);
                nk1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.nk1 h(long r16, defpackage.nk1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.h(long, nk1):nk1");
    }

    public final nk1 i(long j, nk1 nk1Var) {
        Object a;
        nk1 nk1Var2;
        long j2;
        Unsafe unsafe;
        h21 h21Var = this;
        nk1 nk1Var3 = j21.a;
        i21 i21Var = i21.a;
        loop0: while (true) {
            a = ps3.a(nk1Var, j, i21Var);
            if (w8i.b(a)) {
                break;
            }
            j3a a2 = w8i.a(a);
            while (true) {
                Unsafe unsafe2 = jy.a;
                long j3 = H;
                j3a j3aVar = (j3a) unsafe2.getObjectVolatile(h21Var, j3);
                if (j3aVar.d >= a2.d) {
                    break loop0;
                } else if (a2.j()) {
                    do {
                        unsafe = jy.a;
                        if (unsafe.compareAndSwapObject(h21Var, H, j3aVar, a2)) {
                            if (j3aVar.f()) {
                                j3aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(h21Var, j3) == j3aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        nk1 nk1Var4 = null;
        if (w8i.b(a)) {
            h21Var.t();
            if (nk1Var.d * j21.b >= h21Var.m()) {
                return null;
            }
            nk1Var.b();
            return null;
        }
        nk1 nk1Var5 = (nk1) w8i.a(a);
        long j4 = nk1Var5.d;
        if (j4 > j) {
            long j5 = j4 * j21.b;
            while (true) {
                Unsafe unsafe3 = jy.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(h21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    nk1Var2 = nk1Var4;
                    j2 = j4;
                    break;
                }
                nk1Var2 = nk1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(h21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                h21Var = this;
                nk1Var4 = nk1Var2;
                j4 = j2;
            }
            if (j2 * j21.b < m()) {
                nk1Var5.b();
                return nk1Var2;
            }
            return nk1Var2;
        }
        return nk1Var5;
    }

    public final long j() {
        return jy.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) jy.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return jy.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return jy.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((jy.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(jy.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(jy.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.toString():java.lang.String");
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

    public final void w(long r7, defpackage.nk1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h21.w(long, nk1):void");
    }

    public final Object x(hx2 hx2Var, Object obj) {
        xb1 xb1Var = new xb1(1, c1i.a(hx2Var));
        xb1Var.s();
        xb1Var.resumeWith(new oi9(n()));
        Object q = xb1Var.q();
        if (q == dy2.a) {
            return q;
        }
        return fgf.a;
    }

    public final void y(Object obj, xb1 xb1Var) {
        xb1Var.resumeWith(new oi9(n()));
    }

    public final void z(qxf qxfVar, boolean z) {
        Throwable n2;
        if (qxfVar instanceof vb1) {
            hx2 hx2Var = (hx2) qxfVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            hx2Var.resumeWith(new oi9(n2));
        } else if (qxfVar instanceof g21) {
            g21 g21Var = (g21) qxfVar;
            xb1 xb1Var = g21Var.b;
            xb1Var.getClass();
            g21Var.b = null;
            g21Var.a = j21.l;
            Throwable k = g21Var.c.k();
            if (k == null) {
                xb1Var.resumeWith(Boolean.FALSE);
            } else {
                xb1Var.resumeWith(new oi9(k));
            }
        } else {
            c85.j(qxfVar, "Unexpected waiter: ");
        }
    }
}
