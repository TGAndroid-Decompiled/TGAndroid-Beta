package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class u31 implements wh1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(u31.class, "sendersAndCloseStatus$volatile");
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
        Unsafe unsafe = cz.a;
        I = unsafe.objectFieldOffset(u31.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(u31.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(u31.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(u31.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(u31.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(u31.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(u31.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(u31.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(u31.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(u31.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(u31.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(u31.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(u31.class.getDeclaredField("closeHandler$volatile"));
    }

    public u31(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            qm1 qm1Var = w31.a;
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
            qm1 qm1Var2 = new qm1(0L, null, this, 3);
            this.sendSegment$volatile = qm1Var2;
            this.receiveSegment$volatile = qm1Var2;
            if (v()) {
                qm1Var2 = w31.a;
                qm1Var2.getClass();
            }
            this.bufferEndSegment$volatile = qm1Var2;
            this._closeCause$volatile = w31.s;
            return;
        }
        oga.p(kl4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof rd1) {
            rd1 rd1Var = (rd1) obj;
            qm1 qm1Var = w31.a;
            dy2 b2 = rd1Var.b(rde.a, null);
            if (b2 == null) {
                return false;
            }
            rd1Var.e(b2);
            return true;
        }
        ye5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof t31) {
            t31 t31Var = (t31) obj;
            td1 td1Var = t31Var.b;
            td1Var.getClass();
            t31Var.b = null;
            t31Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            qm1 qm1Var = w31.a;
            dy2 b2 = td1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            td1Var.e(b2);
            return true;
        } else if (obj instanceof rd1) {
            rd1 rd1Var = (rd1) obj;
            qm1 qm1Var2 = w31.a;
            dy2 b3 = rd1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            rd1Var.e(b3);
            return true;
        } else {
            ye5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(qm1 qm1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = qm1Var.h;
        Object l = qm1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return w31.n;
                }
                if (qm1Var.k(i, l, obj)) {
                    g();
                    return w31.m;
                }
            }
        } else if (l == w31.d && qm1Var.k(i, l, w31.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            qm1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = qm1Var.l(i);
            if (l2 != null && l2 != w31.e) {
                if (l2 == w31.d) {
                    if (qm1Var.k(i, l2, w31.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        qm1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    dy2 dy2Var = w31.j;
                    if (l2 == dy2Var) {
                        return w31.o;
                    }
                    if (l2 == w31.h) {
                        return w31.o;
                    }
                    if (l2 == w31.l) {
                        g();
                        return w31.o;
                    } else if (l2 != w31.g && qm1Var.k(i, l2, w31.f)) {
                        boolean z = l2 instanceof hve;
                        if (z) {
                            l2 = ((hve) l2).a;
                        }
                        if (B(l2)) {
                            qm1Var.o(i, w31.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            qm1Var.n(i, null);
                            return obj4;
                        }
                        qm1Var.o(i, dy2Var);
                        qm1Var.i();
                        if (z) {
                            g();
                        }
                        return w31.o;
                    }
                }
            } else if (j < (cz.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (qm1Var.k(i, l2, w31.h)) {
                    g();
                    return w31.o;
                }
            } else if (obj == null) {
                return w31.n;
            } else {
                if (qm1Var.k(i, l2, obj)) {
                    g();
                    return w31.m;
                }
            }
        }
    }

    public final int D(qm1 qm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        qm1Var.n(i, obj);
        if (z) {
            return E(qm1Var, i, obj, j, obj2, z);
        }
        Object l = qm1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (qm1Var.k(i, null, w31.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (qm1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof gve) {
            qm1Var.n(i, null);
            if (A(l, obj)) {
                qm1Var.o(i, w31.i);
                return 0;
            }
            dy2 dy2Var = w31.k;
            if (qm1Var.h.getAndSet((i << 1) + 1, dy2Var) != dy2Var) {
                qm1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(qm1Var, i, obj, j, obj2, z);
    }

    public final int E(qm1 qm1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = qm1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (qm1Var.k(i, null, w31.d)) {
                        break;
                    }
                } else if (z) {
                    if (qm1Var.k(i, null, w31.j)) {
                        qm1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (qm1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == w31.e) {
                if (qm1Var.k(i, l, w31.d)) {
                    break;
                }
            } else {
                dy2 dy2Var = w31.k;
                if (l == dy2Var) {
                    qm1Var.n(i, null);
                    return 5;
                } else if (l == w31.h) {
                    qm1Var.n(i, null);
                    return 5;
                } else if (l == w31.l) {
                    qm1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    qm1Var.n(i, null);
                    if (l instanceof hve) {
                        l = ((hve) l).a;
                    }
                    if (A(l, obj)) {
                        qm1Var.o(i, w31.i);
                        return 0;
                    }
                    if (qm1Var.h.getAndSet((i << 1) + 1, dy2Var) != dy2Var) {
                        qm1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        u31 u31Var = this;
        if (!u31Var.v()) {
            while (u31Var.j() <= j) {
                u31Var = this;
            }
            int i = w31.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = u31Var.j();
                    if (j3 != (cz.a.getLongVolatile(u31Var, j2) & 4611686018427387903L) || j3 != u31Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long longVolatile = unsafe.getLongVolatile(u31Var, j2);
                        if (unsafe.compareAndSwapLong(u31Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        u31Var = this;
                    }
                    while (true) {
                        long j4 = u31Var.j();
                        Unsafe unsafe2 = cz.a;
                        long longVolatile2 = unsafe2.getLongVolatile(u31Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == u31Var.j()) {
                            break;
                        } else if (!z) {
                            u31Var = this;
                            unsafe2.compareAndSwapLong(u31Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            u31Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = cz.a;
                        long longVolatile3 = unsafe3.getLongVolatile(u31Var, j2);
                        if (unsafe3.compareAndSwapLong(u31Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        u31Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.p13 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.a(p13, java.lang.Object):java.lang.Object");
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
        dy2 dy2Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        u31 u31Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = cz.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(u31Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                qm1 qm1Var = w31.a;
                if (unsafe4.compareAndSwapLong(u31Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                u31Var = this;
            }
        }
        dy2 dy2Var2 = w31.s;
        while (true) {
            Unsafe unsafe5 = cz.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, dy2Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != dy2Var2) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = cz.a;
                j3 = I;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = cz.a;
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
                Unsafe unsafe6 = cz.a;
                long j6 = s;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                if (objectVolatile == null) {
                    dy2Var = w31.q;
                } else {
                    dy2Var = w31.r;
                }
                dy2 dy2Var3 = dy2Var;
                do {
                    unsafe2 = cz.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, dy2Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                ace.a(1, objectVolatile);
                ((w05) objectVolatile).invoke(k());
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
        u31 u31Var = this;
        Unsafe unsafe = cz.a;
        long longVolatile = unsafe.getLongVolatile(u31Var, I);
        long j = 1152921504606846975L;
        if (u31Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !u31Var.b(longVolatile & 1152921504606846975L);
        }
        om1 om1Var = pm1.b;
        if (z) {
            return om1Var;
        }
        dy2 dy2Var = w31.j;
        qm1 qm1Var = (qm1) unsafe.getObjectVolatile(u31Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(u31Var);
            long j2 = andIncrement & j;
            boolean r2 = u31Var.r(andIncrement, false);
            int i = w31.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (qm1Var.d != j4) {
                qm1 i3 = u31Var.i(j4, qm1Var);
                if (i3 == null) {
                    if (r2) {
                        return new nm1(u31Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    qm1Var = i3;
                }
            }
            int D = u31Var.D(qm1Var, i2, obj, j2, dy2Var, r2);
            rde rdeVar = rde.a;
            if (D != 0) {
                if (D != 1) {
                    gve gveVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    qm1Var.b();
                                }
                                j = 1152921504606846975L;
                                u31Var = this;
                            } else {
                                if (j2 < m()) {
                                    qm1Var.b();
                                }
                                return new nm1(n());
                            }
                        } else {
                            dld.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        qm1Var.i();
                        return new nm1(n());
                    } else {
                        if (dy2Var instanceof gve) {
                            gveVar = (gve) dy2Var;
                        }
                        if (gveVar != null) {
                            gveVar.a(qm1Var, i2 + i);
                        }
                        qm1Var.i();
                        return om1Var;
                    }
                } else {
                    return rdeVar;
                }
            } else {
                qm1Var.b();
                return rdeVar;
            }
        }
    }

    public final defpackage.qm1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.e(long):qm1");
    }

    public final void f(long j) {
        qm1 qm1Var = (qm1) cz.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = cz.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            u31 u31Var = this;
            if (unsafe.compareAndSwapLong(u31Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = w31.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (qm1Var.d != j4) {
                    qm1 h2 = u31Var.h(j4, qm1Var);
                    if (h2 != null) {
                        qm1Var = h2;
                    }
                }
                qm1 qm1Var2 = qm1Var;
                if (u31Var.C(qm1Var2, i, longVolatile, null) == w31.o) {
                    if (longVolatile < u31Var.o()) {
                        qm1Var2.b();
                    }
                } else {
                    qm1Var2.b();
                }
                this = u31Var;
                qm1Var = qm1Var2;
            }
            this = u31Var;
        }
    }

    public final void g() {
        Object a;
        Unsafe unsafe;
        if (v()) {
            return;
        }
        Unsafe unsafe2 = cz.a;
        long j = r;
        qm1 qm1Var = (qm1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / w31.b;
            if (o() <= andIncrement) {
                if (qm1Var.d < j2 && qm1Var.c() != null) {
                    w(j2, qm1Var);
                }
                p(1L);
                return;
            }
            if (qm1Var.d != j2) {
                v31 v31Var = v31.a;
                while (true) {
                    a = gx3.a(qm1Var, j2, v31Var);
                    if (p6h.b(a)) {
                        break;
                    }
                    jha a2 = p6h.a(a);
                    while (true) {
                        jha jhaVar = (jha) cz.a.getObjectVolatile(this, j);
                        if (jhaVar.d >= a2.d) {
                            break;
                        } else if (a2.j()) {
                            do {
                                unsafe = cz.a;
                                if (unsafe.compareAndSwapObject(this, r, jhaVar, a2)) {
                                    if (jhaVar.f()) {
                                        jhaVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == jhaVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                qm1 qm1Var2 = null;
                if (p6h.b(a)) {
                    t();
                    w(j2, qm1Var);
                    p(1L);
                } else {
                    qm1 qm1Var3 = (qm1) p6h.a(a);
                    long j3 = qm1Var3.d;
                    if (j3 > j2) {
                        long j4 = w31.b * j3;
                        if (!cz.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        qm1Var2 = qm1Var3;
                    }
                }
                if (qm1Var2 != null) {
                    qm1Var = qm1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % w31.b);
            Object l = qm1Var.l(i);
            boolean z = l instanceof gve;
            long j5 = y;
            if (!z || andIncrement < cz.a.getLongVolatile(this, j5) || !qm1Var.k(i, l, w31.g)) {
                while (true) {
                    Object l2 = qm1Var.l(i);
                    if (l2 instanceof gve) {
                        if (andIncrement < cz.a.getLongVolatile(this, j5)) {
                            if (qm1Var.k(i, l2, new hve((gve) l2))) {
                                break loop0;
                            }
                        } else if (qm1Var.k(i, l2, w31.g)) {
                            if (B(l2)) {
                                qm1Var.o(i, w31.d);
                                break;
                            } else {
                                qm1Var.o(i, w31.j);
                                qm1Var.i();
                            }
                        }
                    } else if (l2 != w31.j) {
                        if (l2 == null) {
                            if (qm1Var.k(i, l2, w31.e)) {
                                break loop0;
                            }
                        } else if (l2 == w31.d || l2 == w31.h || l2 == w31.i || l2 == w31.k || l2 == w31.l) {
                            break loop0;
                        } else if (l2 != w31.f) {
                            ye5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                qm1Var.o(i, w31.d);
                break;
            } else {
                qm1Var.o(i, w31.j);
                qm1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.qm1 h(long r16, defpackage.qm1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.h(long, qm1):qm1");
    }

    public final qm1 i(long j, qm1 qm1Var) {
        Object a;
        qm1 qm1Var2;
        long j2;
        Unsafe unsafe;
        u31 u31Var = this;
        qm1 qm1Var3 = w31.a;
        v31 v31Var = v31.a;
        loop0: while (true) {
            a = gx3.a(qm1Var, j, v31Var);
            if (p6h.b(a)) {
                break;
            }
            jha a2 = p6h.a(a);
            while (true) {
                Unsafe unsafe2 = cz.a;
                long j3 = H;
                jha jhaVar = (jha) unsafe2.getObjectVolatile(u31Var, j3);
                if (jhaVar.d >= a2.d) {
                    break loop0;
                } else if (a2.j()) {
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(u31Var, H, jhaVar, a2)) {
                            if (jhaVar.f()) {
                                jhaVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(u31Var, j3) == jhaVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        qm1 qm1Var4 = null;
        if (p6h.b(a)) {
            u31Var.t();
            if (qm1Var.d * w31.b >= u31Var.m()) {
                return null;
            }
            qm1Var.b();
            return null;
        }
        qm1 qm1Var5 = (qm1) p6h.a(a);
        long j4 = qm1Var5.d;
        if (j4 > j) {
            long j5 = j4 * w31.b;
            while (true) {
                Unsafe unsafe3 = cz.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(u31Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    qm1Var2 = qm1Var4;
                    j2 = j4;
                    break;
                }
                qm1Var2 = qm1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(u31Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                u31Var = this;
                qm1Var4 = qm1Var2;
                j4 = j2;
            }
            if (j2 * w31.b < m()) {
                qm1Var5.b();
                return qm1Var2;
            }
            return qm1Var2;
        }
        return qm1Var5;
    }

    public final long j() {
        return cz.a.getLongVolatile(this, n);
    }

    public final Throwable k() {
        return (Throwable) cz.a.getObjectVolatile(this, h);
    }

    public final Throwable l() {
        Throwable k = k();
        if (k == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return k;
    }

    public final long m() {
        return cz.a.getLongVolatile(this, y);
    }

    public final Throwable n() {
        Throwable k = k();
        if (k == null) {
            return new IllegalStateException("Channel was closed");
        }
        return k;
    }

    public final long o() {
        return cz.a.getLongVolatile(this, I) & 1152921504606846975L;
    }

    public final void p(long j) {
        if ((e.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((cz.a.getLongVolatile(this, w) & 4611686018427387904L) != 0);
        }
    }

    public final boolean r(long r12, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(cz.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(cz.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.toString():java.lang.String");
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

    public final void w(long r7, defpackage.qm1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u31.w(long, qm1):void");
    }

    public final Object x(p13 p13Var, Object obj) {
        td1 td1Var = new td1(1, uxg.a(p13Var));
        td1Var.s();
        td1Var.resumeWith(new ov9(n()));
        Object q = td1Var.q();
        if (q == l23.a) {
            return q;
        }
        return rde.a;
    }

    public final void y(Object obj, td1 td1Var) {
        td1Var.resumeWith(new ov9(n()));
    }

    public final void z(gve gveVar, boolean z) {
        Throwable n2;
        if (gveVar instanceof rd1) {
            p13 p13Var = (p13) gveVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            p13Var.resumeWith(new ov9(n2));
        } else if (gveVar instanceof t31) {
            t31 t31Var = (t31) gveVar;
            td1 td1Var = t31Var.b;
            td1Var.getClass();
            t31Var.b = null;
            t31Var.a = w31.l;
            Throwable k = t31Var.c.k();
            if (k == null) {
                td1Var.resumeWith(Boolean.FALSE);
            } else {
                td1Var.resumeWith(new ov9(k));
            }
        } else {
            ye5.j(gveVar, "Unexpected waiter: ");
        }
    }
}
