package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class s21 implements og1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(s21.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = ny.a;
        I = unsafe.objectFieldOffset(s21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(s21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(s21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(s21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(s21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(s21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(s21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(s21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(s21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(s21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(s21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(s21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(s21.class.getDeclaredField("closeHandler$volatile"));
    }

    public s21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            fl1 fl1Var = u21.a;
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
            fl1 fl1Var2 = new fl1(0L, null, this, 3);
            this.sendSegment$volatile = fl1Var2;
            this.receiveSegment$volatile = fl1Var2;
            if (v()) {
                fl1Var2 = u21.a;
                fl1Var2.getClass();
            }
            this.bufferEndSegment$volatile = fl1Var2;
            this._closeCause$volatile = u21.s;
            return;
        }
        t6a.o(rh4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof jc1) {
            jc1 jc1Var = (jc1) obj;
            fl1 fl1Var = u21.a;
            lv2 b2 = jc1Var.b(j4f.a, null);
            if (b2 == null) {
                return false;
            }
            jc1Var.e(b2);
            return true;
        }
        ua5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof r21) {
            r21 r21Var = (r21) obj;
            lc1 lc1Var = r21Var.b;
            lc1Var.getClass();
            r21Var.b = null;
            r21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            fl1 fl1Var = u21.a;
            lv2 b2 = lc1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            lc1Var.e(b2);
            return true;
        } else if (obj instanceof jc1) {
            jc1 jc1Var = (jc1) obj;
            fl1 fl1Var2 = u21.a;
            lv2 b3 = jc1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            jc1Var.e(b3);
            return true;
        } else {
            ua5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(fl1 fl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = fl1Var.h;
        Object l = fl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return u21.n;
                }
                if (fl1Var.k(i, l, obj)) {
                    g();
                    return u21.m;
                }
            }
        } else if (l == u21.d && fl1Var.k(i, l, u21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            fl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = fl1Var.l(i);
            if (l2 != null && l2 != u21.e) {
                if (l2 == u21.d) {
                    if (fl1Var.k(i, l2, u21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        fl1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    lv2 lv2Var = u21.j;
                    if (l2 == lv2Var) {
                        return u21.o;
                    }
                    if (l2 == u21.h) {
                        return u21.o;
                    }
                    if (l2 == u21.l) {
                        g();
                        return u21.o;
                    } else if (l2 != u21.g && fl1Var.k(i, l2, u21.f)) {
                        boolean z = l2 instanceof ulf;
                        if (z) {
                            l2 = ((ulf) l2).a;
                        }
                        if (B(l2)) {
                            fl1Var.o(i, u21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            fl1Var.n(i, null);
                            return obj4;
                        }
                        fl1Var.o(i, lv2Var);
                        fl1Var.i();
                        if (z) {
                            g();
                        }
                        return u21.o;
                    }
                }
            } else if (j < (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (fl1Var.k(i, l2, u21.h)) {
                    g();
                    return u21.o;
                }
            } else if (obj == null) {
                return u21.n;
            } else {
                if (fl1Var.k(i, l2, obj)) {
                    g();
                    return u21.m;
                }
            }
        }
    }

    public final int D(fl1 fl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        fl1Var.n(i, obj);
        if (z) {
            return E(fl1Var, i, obj, j, obj2, z);
        }
        Object l = fl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (fl1Var.k(i, null, u21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (fl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof tlf) {
            fl1Var.n(i, null);
            if (A(l, obj)) {
                fl1Var.o(i, u21.i);
                return 0;
            }
            lv2 lv2Var = u21.k;
            if (fl1Var.h.getAndSet((i << 1) + 1, lv2Var) != lv2Var) {
                fl1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(fl1Var, i, obj, j, obj2, z);
    }

    public final int E(fl1 fl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = fl1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (fl1Var.k(i, null, u21.d)) {
                        break;
                    }
                } else if (z) {
                    if (fl1Var.k(i, null, u21.j)) {
                        fl1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (fl1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == u21.e) {
                if (fl1Var.k(i, l, u21.d)) {
                    break;
                }
            } else {
                lv2 lv2Var = u21.k;
                if (l == lv2Var) {
                    fl1Var.n(i, null);
                    return 5;
                } else if (l == u21.h) {
                    fl1Var.n(i, null);
                    return 5;
                } else if (l == u21.l) {
                    fl1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    fl1Var.n(i, null);
                    if (l instanceof ulf) {
                        l = ((ulf) l).a;
                    }
                    if (A(l, obj)) {
                        fl1Var.o(i, u21.i);
                        return 0;
                    }
                    if (fl1Var.h.getAndSet((i << 1) + 1, lv2Var) != lv2Var) {
                        fl1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        s21 s21Var = this;
        if (!s21Var.v()) {
            while (s21Var.j() <= j) {
                s21Var = this;
            }
            int i = u21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = s21Var.j();
                    if (j3 != (ny.a.getLongVolatile(s21Var, j2) & 4611686018427387903L) || j3 != s21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long longVolatile = unsafe.getLongVolatile(s21Var, j2);
                        if (unsafe.compareAndSwapLong(s21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        s21Var = this;
                    }
                    while (true) {
                        long j4 = s21Var.j();
                        Unsafe unsafe2 = ny.a;
                        long longVolatile2 = unsafe2.getLongVolatile(s21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == s21Var.j()) {
                            break;
                        } else if (!z) {
                            s21Var = this;
                            unsafe2.compareAndSwapLong(s21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            s21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        long longVolatile3 = unsafe3.getLongVolatile(s21Var, j2);
                        if (unsafe3.compareAndSwapLong(s21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        s21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.uy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.a(uy2, java.lang.Object):java.lang.Object");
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
        lv2 lv2Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        s21 s21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ny.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(s21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                fl1 fl1Var = u21.a;
                if (unsafe4.compareAndSwapLong(s21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                s21Var = this;
            }
        }
        lv2 lv2Var2 = u21.s;
        while (true) {
            Unsafe unsafe5 = ny.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, lv2Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != lv2Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ny.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ny.a;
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
                Unsafe unsafe6 = ny.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    lv2Var = u21.q;
                } else {
                    lv2Var = u21.r;
                }
                lv2 lv2Var3 = lv2Var;
                do {
                    unsafe2 = ny.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, lv2Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                s2f.a(1, objectVolatile);
                ((ww4) objectVolatile).invoke(k());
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
        s21 s21Var = this;
        Unsafe unsafe = ny.a;
        long longVolatile = unsafe.getLongVolatile(s21Var, I);
        long j = 1152921504606846975L;
        if (s21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !s21Var.b(longVolatile & 1152921504606846975L);
        }
        dl1 dl1Var = el1.b;
        if (z) {
            return dl1Var;
        }
        lv2 lv2Var = u21.j;
        fl1 fl1Var = (fl1) unsafe.getObjectVolatile(s21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(s21Var);
            long j2 = andIncrement & j;
            boolean r2 = s21Var.r(andIncrement, false);
            int i = u21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (fl1Var.d != j4) {
                fl1 i3 = s21Var.i(j4, fl1Var);
                if (i3 == null) {
                    if (r2) {
                        return new cl1(s21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    fl1Var = i3;
                }
            }
            int D = s21Var.D(fl1Var, i2, obj, j2, lv2Var, r2);
            j4f j4fVar = j4f.a;
            if (D != 0) {
                if (D != 1) {
                    tlf tlfVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    fl1Var.b();
                                }
                                j = 1152921504606846975L;
                                s21Var = this;
                            } else {
                                if (j2 < m()) {
                                    fl1Var.b();
                                }
                                return new cl1(n());
                            }
                        } else {
                            vce.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        fl1Var.i();
                        return new cl1(n());
                    } else {
                        if (lv2Var instanceof tlf) {
                            tlfVar = (tlf) lv2Var;
                        }
                        if (tlfVar != null) {
                            tlfVar.a(fl1Var, i2 + i);
                        }
                        fl1Var.i();
                        return dl1Var;
                    }
                } else {
                    return j4fVar;
                }
            } else {
                fl1Var.b();
                return j4fVar;
            }
        }
    }

    public final defpackage.fl1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.e(long):fl1");
    }

    public final void f(long j) {
        fl1 fl1Var = (fl1) ny.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ny.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            s21 s21Var = this;
            if (unsafe.compareAndSwapLong(s21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = u21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (fl1Var.d != j4) {
                    fl1 h2 = s21Var.h(j4, fl1Var);
                    if (h2 != null) {
                        fl1Var = h2;
                    }
                }
                fl1 fl1Var2 = fl1Var;
                if (s21Var.C(fl1Var2, i, longVolatile, null) == u21.o) {
                    if (longVolatile < s21Var.o()) {
                        fl1Var2.b();
                    }
                } else {
                    fl1Var2.b();
                }
                this = s21Var;
                fl1Var = fl1Var2;
            }
            this = s21Var;
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = ny.a;
        long j = r;
        fl1 fl1Var = (fl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / u21.b;
            if (o() <= andIncrement) {
                if (fl1Var.d < j2 && fl1Var.c() != null) {
                    w(j2, fl1Var);
                }
                p(1L);
                return;
            }
            if (fl1Var.d != j2) {
                t21 t21Var = t21.a;
                while (true) {
                    a = eu3.a(fl1Var, j2, t21Var);
                    if (exh.b(a)) {
                        break;
                    }
                    p7a a2 = exh.a(a);
                    while (true) {
                        p7a p7aVar = (p7a) ny.a.getObjectVolatile(this, j);
                        if (p7aVar.d >= a2.d) {
                            break;
                        } else if (a2.j()) {
                            do {
                                unsafe = ny.a;
                                if (unsafe.compareAndSwapObject(this, r, p7aVar, a2)) {
                                    if (p7aVar.f()) {
                                        p7aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == p7aVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                fl1 fl1Var2 = null;
                if (exh.b(a)) {
                    t();
                    w(j2, fl1Var);
                    p(1L);
                } else {
                    fl1 fl1Var3 = (fl1) exh.a(a);
                    long j3 = fl1Var3.d;
                    if (j3 > j2) {
                        long j4 = u21.b * j3;
                        if (!ny.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        fl1Var2 = fl1Var3;
                    }
                }
                if (fl1Var2 != null) {
                    fl1Var = fl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % u21.b);
            Object l = fl1Var.l(i);
            boolean z = l instanceof tlf;
            long j5 = y;
            if (!z || andIncrement < ny.a.getLongVolatile(this, j5) || !fl1Var.k(i, l, u21.g)) {
                while (true) {
                    Object l2 = fl1Var.l(i);
                    if (l2 instanceof tlf) {
                        if (andIncrement < ny.a.getLongVolatile(this, j5)) {
                            if (fl1Var.k(i, l2, new ulf((tlf) l2))) {
                                break loop0;
                            }
                        } else if (fl1Var.k(i, l2, u21.g)) {
                            if (B(l2)) {
                                fl1Var.o(i, u21.d);
                                break;
                            } else {
                                fl1Var.o(i, u21.j);
                                fl1Var.i();
                            }
                        }
                    } else if (l2 != u21.j) {
                        if (l2 == null) {
                            if (fl1Var.k(i, l2, u21.e)) {
                                break loop0;
                            }
                        } else if (l2 == u21.d || l2 == u21.h || l2 == u21.i || l2 == u21.k || l2 == u21.l) {
                            break loop0;
                        } else if (l2 != u21.f) {
                            ua5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                fl1Var.o(i, u21.d);
                break;
            } else {
                fl1Var.o(i, u21.j);
                fl1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.fl1 h(long r16, defpackage.fl1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.h(long, fl1):fl1");
    }

    public final fl1 i(long j, fl1 fl1Var) {
        Object a;
        fl1 fl1Var2;
        long j2;
        Unsafe unsafe;
        s21 s21Var = this;
        fl1 fl1Var3 = u21.a;
        t21 t21Var = t21.a;
        loop0: while (true) {
            a = eu3.a(fl1Var, j, t21Var);
            if (exh.b(a)) {
                break;
            }
            p7a a2 = exh.a(a);
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j3 = H;
                p7a p7aVar = (p7a) unsafe2.getObjectVolatile(s21Var, j3);
                if (p7aVar.d >= a2.d) {
                    break loop0;
                } else if (a2.j()) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(s21Var, H, p7aVar, a2)) {
                            if (p7aVar.f()) {
                                p7aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(s21Var, j3) == p7aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        fl1 fl1Var4 = null;
        if (exh.b(a)) {
            s21Var.t();
            if (fl1Var.d * u21.b >= s21Var.m()) {
                return null;
            }
            fl1Var.b();
            return null;
        }
        fl1 fl1Var5 = (fl1) exh.a(a);
        long j4 = fl1Var5.d;
        if (j4 > j) {
            long j5 = j4 * u21.b;
            while (true) {
                Unsafe unsafe3 = ny.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(s21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    fl1Var2 = fl1Var4;
                    j2 = j4;
                    break;
                }
                fl1Var2 = fl1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(s21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                s21Var = this;
                fl1Var4 = fl1Var2;
                j4 = j2;
            }
            if (j2 * u21.b < m()) {
                fl1Var5.b();
                return fl1Var2;
            }
            return fl1Var2;
        }
        return fl1Var5;
    }

    public final long j() {
        return ny.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) ny.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return ny.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return ny.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((ny.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ny.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ny.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.toString():java.lang.String");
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

    public final void w(long r7, defpackage.fl1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.w(long, fl1):void");
    }

    public final Object x(uy2 uy2Var, Object obj) {
        lc1 lc1Var = new lc1(1, dph.a(uy2Var));
        lc1Var.s();
        lc1Var.resumeWith(new im9(n()));
        Object q = lc1Var.q();
        if (q == qz2.a) {
            return q;
        }
        return j4f.a;
    }

    public final void y(Object obj, lc1 lc1Var) {
        lc1Var.resumeWith(new im9(n()));
    }

    public final void z(tlf tlfVar, boolean z) {
        Throwable n2;
        if (tlfVar instanceof jc1) {
            uy2 uy2Var = (uy2) tlfVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            uy2Var.resumeWith(new im9(n2));
        } else if (tlfVar instanceof r21) {
            r21 r21Var = (r21) tlfVar;
            lc1 lc1Var = r21Var.b;
            lc1Var.getClass();
            r21Var.b = null;
            r21Var.a = u21.l;
            Throwable k = r21Var.c.k();
            if (k == null) {
                lc1Var.resumeWith(Boolean.FALSE);
            } else {
                lc1Var.resumeWith(new im9(k));
            }
        } else {
            ua5.j(tlfVar, "Unexpected waiter: ");
        }
    }
}
