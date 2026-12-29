package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;
public class t21 implements pg1 {
    public static final long H;
    public static final long I;
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(t21.class, "sendersAndCloseStatus$volatile");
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
        I = unsafe.objectFieldOffset(t21.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(t21.class, "receivers$volatile");
        y = unsafe.objectFieldOffset(t21.class.getDeclaredField("receivers$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(t21.class, "bufferEnd$volatile");
        n = unsafe.objectFieldOffset(t21.class.getDeclaredField("bufferEnd$volatile"));
        e = AtomicLongFieldUpdater.newUpdater(t21.class, "completedExpandBuffersAndPauseFlag$volatile");
        w = unsafe.objectFieldOffset(t21.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        H = unsafe.objectFieldOffset(t21.class.getDeclaredField("sendSegment$volatile"));
        f = AtomicReferenceFieldUpdater.newUpdater(t21.class, Object.class, "receiveSegment$volatile");
        x = unsafe.objectFieldOffset(t21.class.getDeclaredField("receiveSegment$volatile"));
        r = unsafe.objectFieldOffset(t21.class.getDeclaredField("bufferEndSegment$volatile"));
        h = unsafe.objectFieldOffset(t21.class.getDeclaredField("_closeCause$volatile"));
        s = unsafe.objectFieldOffset(t21.class.getDeclaredField("closeHandler$volatile"));
    }

    public t21(int i) {
        long j;
        this.a = i;
        if (i >= 0) {
            gl1 gl1Var = v21.a;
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
            gl1 gl1Var2 = new gl1(0L, null, this, 3);
            this.sendSegment$volatile = gl1Var2;
            this.receiveSegment$volatile = gl1Var2;
            if (v()) {
                gl1Var2 = v21.a;
                gl1Var2.getClass();
            }
            this.bufferEndSegment$volatile = gl1Var2;
            this._closeCause$volatile = v21.s;
            return;
        }
        xha.n(sh4.p(i, "Invalid channel capacity: ", ", should be >=0"));
        throw null;
    }

    public static boolean B(Object obj) {
        if (obj instanceof kc1) {
            kc1 kc1Var = (kc1) obj;
            gl1 gl1Var = v21.a;
            mv2 b2 = kc1Var.b(a8f.a, null);
            if (b2 == null) {
                return false;
            }
            kc1Var.e(b2);
            return true;
        }
        wa5.j(obj, "Unexpected waiter: ");
        return false;
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof s21) {
            s21 s21Var = (s21) obj;
            mc1 mc1Var = s21Var.b;
            mc1Var.getClass();
            s21Var.b = null;
            s21Var.a = obj2;
            Boolean bool = Boolean.TRUE;
            gl1 gl1Var = v21.a;
            mv2 b2 = mc1Var.b(bool, null);
            if (b2 == null) {
                return false;
            }
            mc1Var.e(b2);
            return true;
        } else if (obj instanceof kc1) {
            kc1 kc1Var = (kc1) obj;
            gl1 gl1Var2 = v21.a;
            mv2 b3 = kc1Var.b(obj2, null);
            if (b3 == null) {
                return false;
            }
            kc1Var.e(b3);
            return true;
        } else {
            wa5.j(obj, "Unexpected receiver type: ");
            return false;
        }
    }

    public final Object C(gl1 gl1Var, int i, long j, Object obj) {
        AtomicReferenceArray atomicReferenceArray = gl1Var.h;
        Object l = gl1Var.l(i);
        long j2 = I;
        if (l == null) {
            if (j >= (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return v21.n;
                }
                if (gl1Var.k(i, l, obj)) {
                    g();
                    return v21.m;
                }
            }
        } else if (l == v21.d && gl1Var.k(i, l, v21.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i << 1);
            gl1Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = gl1Var.l(i);
            if (l2 != null && l2 != v21.e) {
                if (l2 == v21.d) {
                    if (gl1Var.k(i, l2, v21.i)) {
                        g();
                        Object obj3 = atomicReferenceArray.get(i << 1);
                        gl1Var.n(i, null);
                        return obj3;
                    }
                } else {
                    mv2 mv2Var = v21.j;
                    if (l2 == mv2Var) {
                        return v21.o;
                    }
                    if (l2 == v21.h) {
                        return v21.o;
                    }
                    if (l2 == v21.l) {
                        g();
                        return v21.o;
                    } else if (l2 != v21.g && gl1Var.k(i, l2, v21.f)) {
                        boolean z = l2 instanceof opf;
                        if (z) {
                            l2 = ((opf) l2).a;
                        }
                        if (B(l2)) {
                            gl1Var.o(i, v21.i);
                            g();
                            Object obj4 = atomicReferenceArray.get(i << 1);
                            gl1Var.n(i, null);
                            return obj4;
                        }
                        gl1Var.o(i, mv2Var);
                        gl1Var.i();
                        if (z) {
                            g();
                        }
                        return v21.o;
                    }
                }
            } else if (j < (ny.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (gl1Var.k(i, l2, v21.h)) {
                    g();
                    return v21.o;
                }
            } else if (obj == null) {
                return v21.n;
            } else {
                if (gl1Var.k(i, l2, obj)) {
                    g();
                    return v21.m;
                }
            }
        }
    }

    public final int D(gl1 gl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        gl1Var.n(i, obj);
        if (z) {
            return E(gl1Var, i, obj, j, obj2, z);
        }
        Object l = gl1Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (gl1Var.k(i, null, v21.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (gl1Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof npf) {
            gl1Var.n(i, null);
            if (A(l, obj)) {
                gl1Var.o(i, v21.i);
                return 0;
            }
            mv2 mv2Var = v21.k;
            if (gl1Var.h.getAndSet((i << 1) + 1, mv2Var) != mv2Var) {
                gl1Var.m(i, true);
                return 5;
            }
            return 5;
        }
        return E(gl1Var, i, obj, j, obj2, z);
    }

    public final int E(gl1 gl1Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = gl1Var.l(i);
            if (l == null) {
                if (b(j) && !z) {
                    if (gl1Var.k(i, null, v21.d)) {
                        break;
                    }
                } else if (z) {
                    if (gl1Var.k(i, null, v21.j)) {
                        gl1Var.i();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (gl1Var.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l == v21.e) {
                if (gl1Var.k(i, l, v21.d)) {
                    break;
                }
            } else {
                mv2 mv2Var = v21.k;
                if (l == mv2Var) {
                    gl1Var.n(i, null);
                    return 5;
                } else if (l == v21.h) {
                    gl1Var.n(i, null);
                    return 5;
                } else if (l == v21.l) {
                    gl1Var.n(i, null);
                    t();
                    return 4;
                } else {
                    gl1Var.n(i, null);
                    if (l instanceof opf) {
                        l = ((opf) l).a;
                    }
                    if (A(l, obj)) {
                        gl1Var.o(i, v21.i);
                        return 0;
                    }
                    if (gl1Var.h.getAndSet((i << 1) + 1, mv2Var) != mv2Var) {
                        gl1Var.m(i, true);
                    }
                    return 5;
                }
            }
        }
        return 1;
    }

    public final void F(long j) {
        boolean z;
        t21 t21Var = this;
        if (!t21Var.v()) {
            while (t21Var.j() <= j) {
                t21Var = this;
            }
            int i = v21.c;
            int i2 = 0;
            while (true) {
                long j2 = w;
                if (i2 < i) {
                    long j3 = t21Var.j();
                    if (j3 != (ny.a.getLongVolatile(t21Var, j2) & 4611686018427387903L) || j3 != t21Var.j()) {
                        i2++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long longVolatile = unsafe.getLongVolatile(t21Var, j2);
                        if (unsafe.compareAndSwapLong(t21Var, w, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                            break;
                        }
                        t21Var = this;
                    }
                    while (true) {
                        long j4 = t21Var.j();
                        Unsafe unsafe2 = ny.a;
                        long longVolatile2 = unsafe2.getLongVolatile(t21Var, j2);
                        long j5 = longVolatile2 & 4611686018427387903L;
                        if ((longVolatile2 & 4611686018427387904L) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (j4 == j5 && j4 == t21Var.j()) {
                            break;
                        } else if (!z) {
                            t21Var = this;
                            unsafe2.compareAndSwapLong(t21Var, w, longVolatile2, j5 + 4611686018427387904L);
                        } else {
                            t21Var = this;
                        }
                    }
                    while (true) {
                        Unsafe unsafe3 = ny.a;
                        long longVolatile3 = unsafe3.getLongVolatile(t21Var, j2);
                        if (unsafe3.compareAndSwapLong(t21Var, w, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                            return;
                        }
                        t21Var = this;
                    }
                }
            }
        }
    }

    @Override
    public java.lang.Object a(defpackage.wy2 r27, java.lang.Object r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.a(wy2, java.lang.Object):java.lang.Object");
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
        mv2 mv2Var;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        t21 t21Var = this;
        if (z) {
            while (true) {
                Unsafe unsafe4 = ny.a;
                long j4 = I;
                long longVolatile3 = unsafe4.getLongVolatile(t21Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                gl1 gl1Var = v21.a;
                if (unsafe4.compareAndSwapLong(t21Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                t21Var = this;
            }
        }
        mv2 mv2Var2 = v21.s;
        while (true) {
            Unsafe unsafe5 = ny.a;
            long j5 = h;
            if (unsafe5.compareAndSwapObject(this, j5, mv2Var2, th)) {
                z2 = true;
                break;
            } else if (unsafe5.getObjectVolatile(this, j5) != mv2Var2) {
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
                    mv2Var = v21.q;
                } else {
                    mv2Var = v21.r;
                }
                mv2 mv2Var3 = mv2Var;
                do {
                    unsafe2 = ny.a;
                    if (unsafe2.compareAndSwapObject(this, s, objectVolatile, mv2Var3)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                k6f.a(1, objectVolatile);
                ((xw4) objectVolatile).invoke(k());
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
        t21 t21Var = this;
        Unsafe unsafe = ny.a;
        long longVolatile = unsafe.getLongVolatile(t21Var, I);
        long j = 1152921504606846975L;
        if (t21Var.r(longVolatile, false)) {
            z = false;
        } else {
            z = !t21Var.b(longVolatile & 1152921504606846975L);
        }
        el1 el1Var = fl1.b;
        if (z) {
            return el1Var;
        }
        mv2 mv2Var = v21.j;
        gl1 gl1Var = (gl1) unsafe.getObjectVolatile(t21Var, H);
        while (true) {
            long andIncrement = b.getAndIncrement(t21Var);
            long j2 = andIncrement & j;
            boolean r2 = t21Var.r(andIncrement, false);
            int i = v21.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (gl1Var.d != j4) {
                gl1 i3 = t21Var.i(j4, gl1Var);
                if (i3 == null) {
                    if (r2) {
                        return new dl1(t21Var.n());
                    }
                    j = 1152921504606846975L;
                } else {
                    gl1Var = i3;
                }
            }
            int D = t21Var.D(gl1Var, i2, obj, j2, mv2Var, r2);
            a8f a8fVar = a8f.a;
            if (D != 0) {
                if (D != 1) {
                    npf npfVar = null;
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    gl1Var.b();
                                }
                                j = 1152921504606846975L;
                                t21Var = this;
                            } else {
                                if (j2 < m()) {
                                    gl1Var.b();
                                }
                                return new dl1(n());
                            }
                        } else {
                            rfe.b("unexpected");
                            return null;
                        }
                    } else if (r2) {
                        gl1Var.i();
                        return new dl1(n());
                    } else {
                        if (mv2Var instanceof npf) {
                            npfVar = (npf) mv2Var;
                        }
                        if (npfVar != null) {
                            npfVar.a(gl1Var, i2 + i);
                        }
                        gl1Var.i();
                        return el1Var;
                    }
                } else {
                    return a8fVar;
                }
            } else {
                gl1Var.b();
                return a8fVar;
            }
        }
    }

    public final defpackage.gl1 e(long r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.e(long):gl1");
    }

    public final void f(long j) {
        gl1 gl1Var = (gl1) ny.a.getObjectVolatile(this, x);
        while (true) {
            Unsafe unsafe = ny.a;
            long j2 = y;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.a + longVolatile, this.j())) {
                return;
            }
            t21 t21Var = this;
            if (unsafe.compareAndSwapLong(t21Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = v21.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (gl1Var.d != j4) {
                    gl1 h2 = t21Var.h(j4, gl1Var);
                    if (h2 != null) {
                        gl1Var = h2;
                    }
                }
                gl1 gl1Var2 = gl1Var;
                if (t21Var.C(gl1Var2, i, longVolatile, null) == v21.o) {
                    if (longVolatile < t21Var.o()) {
                        gl1Var2.b();
                    }
                } else {
                    gl1Var2.b();
                }
                this = t21Var;
                gl1Var = gl1Var2;
            }
            this = t21Var;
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
        gl1 gl1Var = (gl1) unsafe2.getObjectVolatile(this, j);
        loop0: while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement / v21.b;
            if (o() <= andIncrement) {
                if (gl1Var.d < j2 && gl1Var.c() != null) {
                    w(j2, gl1Var);
                }
                p(1L);
                return;
            }
            if (gl1Var.d != j2) {
                u21 u21Var = u21.a;
                while (true) {
                    a = fu3.a(gl1Var, j2, u21Var);
                    if (w0i.b(a)) {
                        break;
                    }
                    k9a a2 = w0i.a(a);
                    while (true) {
                        k9a k9aVar = (k9a) ny.a.getObjectVolatile(this, j);
                        if (k9aVar.d >= a2.d) {
                            break;
                        } else if (a2.j()) {
                            do {
                                unsafe = ny.a;
                                if (unsafe.compareAndSwapObject(this, r, k9aVar, a2)) {
                                    if (k9aVar.f()) {
                                        k9aVar.e();
                                    }
                                }
                            } while (unsafe.getObjectVolatile(this, j) == k9aVar);
                            if (a2.f()) {
                                a2.e();
                            }
                        }
                    }
                }
                gl1 gl1Var2 = null;
                if (w0i.b(a)) {
                    t();
                    w(j2, gl1Var);
                    p(1L);
                } else {
                    gl1 gl1Var3 = (gl1) w0i.a(a);
                    long j3 = gl1Var3.d;
                    if (j3 > j2) {
                        long j4 = v21.b * j3;
                        if (!ny.a.compareAndSwapLong(this, n, 1 + andIncrement, j4)) {
                            p(1L);
                        } else {
                            p(j4 - andIncrement);
                        }
                    } else {
                        gl1Var2 = gl1Var3;
                    }
                }
                if (gl1Var2 != null) {
                    gl1Var = gl1Var2;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % v21.b);
            Object l = gl1Var.l(i);
            boolean z = l instanceof npf;
            long j5 = y;
            if (!z || andIncrement < ny.a.getLongVolatile(this, j5) || !gl1Var.k(i, l, v21.g)) {
                while (true) {
                    Object l2 = gl1Var.l(i);
                    if (l2 instanceof npf) {
                        if (andIncrement < ny.a.getLongVolatile(this, j5)) {
                            if (gl1Var.k(i, l2, new opf((npf) l2))) {
                                break loop0;
                            }
                        } else if (gl1Var.k(i, l2, v21.g)) {
                            if (B(l2)) {
                                gl1Var.o(i, v21.d);
                                break;
                            } else {
                                gl1Var.o(i, v21.j);
                                gl1Var.i();
                            }
                        }
                    } else if (l2 != v21.j) {
                        if (l2 == null) {
                            if (gl1Var.k(i, l2, v21.e)) {
                                break loop0;
                            }
                        } else if (l2 == v21.d || l2 == v21.h || l2 == v21.i || l2 == v21.k || l2 == v21.l) {
                            break loop0;
                        } else if (l2 != v21.f) {
                            wa5.j(l2, "Unexpected cell state: ");
                            return;
                        }
                    } else {
                        break;
                    }
                }
                p(1L);
            } else if (B(l)) {
                gl1Var.o(i, v21.d);
                break;
            } else {
                gl1Var.o(i, v21.j);
                gl1Var.i();
                p(1L);
            }
        }
        p(1L);
    }

    public final defpackage.gl1 h(long r16, defpackage.gl1 r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.h(long, gl1):gl1");
    }

    public final gl1 i(long j, gl1 gl1Var) {
        Object a;
        gl1 gl1Var2;
        long j2;
        Unsafe unsafe;
        t21 t21Var = this;
        gl1 gl1Var3 = v21.a;
        u21 u21Var = u21.a;
        loop0: while (true) {
            a = fu3.a(gl1Var, j, u21Var);
            if (w0i.b(a)) {
                break;
            }
            k9a a2 = w0i.a(a);
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j3 = H;
                k9a k9aVar = (k9a) unsafe2.getObjectVolatile(t21Var, j3);
                if (k9aVar.d >= a2.d) {
                    break loop0;
                } else if (a2.j()) {
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(t21Var, H, k9aVar, a2)) {
                            if (k9aVar.f()) {
                                k9aVar.e();
                            }
                        }
                    } while (unsafe.getObjectVolatile(t21Var, j3) == k9aVar);
                    if (a2.f()) {
                        a2.e();
                    }
                }
            }
        }
        gl1 gl1Var4 = null;
        if (w0i.b(a)) {
            t21Var.t();
            if (gl1Var.d * v21.b >= t21Var.m()) {
                return null;
            }
            gl1Var.b();
            return null;
        }
        gl1 gl1Var5 = (gl1) w0i.a(a);
        long j4 = gl1Var5.d;
        if (j4 > j) {
            long j5 = j4 * v21.b;
            while (true) {
                Unsafe unsafe3 = ny.a;
                long j6 = I;
                long longVolatile = unsafe3.getLongVolatile(t21Var, j6);
                long j7 = 1152921504606846975L & longVolatile;
                if (j7 >= j5) {
                    gl1Var2 = gl1Var4;
                    j2 = j4;
                    break;
                }
                gl1Var2 = gl1Var4;
                j2 = j4;
                if (unsafe3.compareAndSwapLong(t21Var, j6, longVolatile, j7 + (((int) (longVolatile >> 60)) << 60))) {
                    break;
                }
                t21Var = this;
                gl1Var4 = gl1Var2;
                j4 = j2;
            }
            if (j2 * v21.b < m()) {
                gl1Var5.b();
                return gl1Var2;
            }
            return gl1Var2;
        }
        return gl1Var5;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.r(long, boolean):boolean");
    }

    public final boolean s() {
        return r(ny.a.getLongVolatile(this, I), true);
    }

    public final void t() {
        r(ny.a.getLongVolatile(this, I), false);
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.toString():java.lang.String");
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

    public final void w(long r7, defpackage.gl1 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.w(long, gl1):void");
    }

    public final Object x(wy2 wy2Var, Object obj) {
        mc1 mc1Var = new mc1(1, ish.a(wy2Var));
        mc1Var.s();
        mc1Var.resumeWith(new bo9(n()));
        Object q = mc1Var.q();
        if (q == sz2.a) {
            return q;
        }
        return a8f.a;
    }

    public final void y(Object obj, mc1 mc1Var) {
        mc1Var.resumeWith(new bo9(n()));
    }

    public final void z(npf npfVar, boolean z) {
        Throwable n2;
        if (npfVar instanceof kc1) {
            wy2 wy2Var = (wy2) npfVar;
            if (z) {
                n2 = l();
            } else {
                n2 = n();
            }
            wy2Var.resumeWith(new bo9(n2));
        } else if (npfVar instanceof s21) {
            s21 s21Var = (s21) npfVar;
            mc1 mc1Var = s21Var.b;
            mc1Var.getClass();
            s21Var.b = null;
            s21Var.a = v21.l;
            Throwable k = s21Var.c.k();
            if (k == null) {
                mc1Var.resumeWith(Boolean.FALSE);
            } else {
                mc1Var.resumeWith(new bo9(k));
            }
        } else {
            wa5.j(npfVar, "Unexpected waiter: ");
        }
    }
}
