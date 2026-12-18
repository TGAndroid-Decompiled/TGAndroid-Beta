package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class ad1 extends pu3 implements yc1, s13, n9d {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final v03 d;
    public final i13 e;

    static {
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ad1(int i, v03 v03Var) {
        super(i);
        this.d = v03Var;
        this.e = v03Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(c18 c18Var, Object obj, int i, n05 n05Var) {
        wc1 wc1Var;
        if (obj instanceof ot2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (n05Var == null && !(c18Var instanceof wc1)) {
            return obj;
        }
        if (c18Var instanceof wc1) {
            wc1Var = (wc1) c18Var;
        } else {
            wc1Var = null;
        }
        return new mt2(obj, wc1Var, n05Var, (CancellationException) null, 16);
    }

    public static void x(c18 c18Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + c18Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, n05 n05Var) {
        B(obj, this.c, n05Var);
    }

    public final void B(Object obj, int i, n05 n05Var) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof c18) {
                Object D = D((c18) objectVolatile, obj, i, n05Var);
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    ad1Var = this;
                    if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, D)) {
                        if (!ad1Var.w()) {
                            ad1Var.n();
                        }
                        ad1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = ad1Var;
                    }
                }
            } else {
                ad1 ad1Var2 = this;
                if (objectVolatile instanceof cd1) {
                    cd1 cd1Var = (cd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(cd1Var, cd1.c, 0, 1)) {
                        if (n05Var != null) {
                            ad1Var2.k(n05Var, cd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                wd5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = ad1Var;
        }
    }

    public final void C(l13 l13Var) {
        nu3 nu3Var;
        l13 l13Var2;
        int i;
        v03 v03Var = this.d;
        if (v03Var instanceof nu3) {
            nu3Var = (nu3) v03Var;
        } else {
            nu3Var = null;
        }
        if (nu3Var != null) {
            l13Var2 = nu3Var.d;
        } else {
            l13Var2 = null;
        }
        if (l13Var2 == l13Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(fsc.a, i, null);
    }

    public final cv3 E(Object obj, n05 n05Var) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof c18) {
                Object D = D((c18) objectVolatile, obj, this.c, n05Var);
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    ad1Var = this;
                    if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, D)) {
                        boolean w = ad1Var.w();
                        cv3 cv3Var = l93.a;
                        if (!w) {
                            ad1Var.n();
                        }
                        return cv3Var;
                    } else if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = ad1Var;
                    }
                }
            } else {
                return null;
            }
            this = ad1Var;
        }
    }

    @Override
    public final void a(bga bgaVar, int i) {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                ad1 ad1Var = this;
                if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    ad1Var.v(bgaVar);
                    return;
                }
                this = ad1Var;
            } else {
                wzb.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final cv3 b(Object obj, n05 n05Var) {
        return E(obj, n05Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c18)) {
                if (!(objectVolatile instanceof ot2)) {
                    if (objectVolatile instanceof mt2) {
                        mt2 mt2Var = (mt2) objectVolatile;
                        if (mt2Var.e == null) {
                            mt2 a = mt2.a(mt2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ey.a;
                                ad1 ad1Var2 = this;
                                if (unsafe2.compareAndSwapObject(ad1Var2, n, objectVolatile, a)) {
                                    wc1 wc1Var = mt2Var.b;
                                    if (wc1Var != null) {
                                        ad1Var2.j(wc1Var, cancellationException);
                                    }
                                    n05 n05Var = mt2Var.c;
                                    if (n05Var != null) {
                                        ad1Var2.k(n05Var, cancellationException, mt2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(ad1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    ad1Var = ad1Var2;
                                    break;
                                } else {
                                    this = ad1Var2;
                                }
                            }
                        } else {
                            wzb.b("Must be called at most once");
                            return;
                        }
                    } else {
                        ad1 ad1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        mt2 mt2Var2 = new mt2(objectVolatile, (wc1) null, (n05) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            mt2 mt2Var3 = mt2Var2;
                            Unsafe unsafe3 = ey.a;
                            ad1Var = ad1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(ad1Var, n, objectVolatile, mt2Var3);
                            mt2Var2 = mt2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(ad1Var, j) != objectVolatile) {
                                break;
                            }
                            ad1Var3 = ad1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = ad1Var;
                } else {
                    return;
                }
            } else {
                wzb.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final v03 d() {
        return this.d;
    }

    @Override
    public final void e(Object obj) {
        o(this.c);
    }

    @Override
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override
    public final Object g(Object obj) {
        if (obj instanceof mt2) {
            return ((mt2) obj).a;
        }
        return obj;
    }

    @Override
    public final s13 getCallerFrame() {
        v03 v03Var = this.d;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override
    public final i13 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(wc1 wc1Var, Throwable th) {
        try {
            wc1Var.a(th);
        } catch (Throwable th2) {
            c1f.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(n05 n05Var, Throwable th, Object obj) {
        i13 i13Var = this.e;
        try {
            n05Var.a(th, obj, i13Var);
        } catch (Throwable th2) {
            c1f.a(i13Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(bga bgaVar, Throwable th) {
        i13 i13Var = this.e;
        int intVolatile = ey.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                bgaVar.h(intVolatile, i13Var);
                return;
            } catch (Throwable th2) {
                c1f.a(i13Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        wzb.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof c18)) {
                return false;
            }
            if ((objectVolatile instanceof wc1) || (objectVolatile instanceof bga)) {
                z = true;
            }
            cd1 cd1Var = new cd1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ey.a;
                ad1Var = this;
                if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, cd1Var)) {
                    c18 c18Var = (c18) objectVolatile;
                    if (c18Var instanceof wc1) {
                        ad1Var.j((wc1) objectVolatile, th);
                    } else if (c18Var instanceof bga) {
                        ad1Var.l((bga) objectVolatile, th);
                    }
                    if (!ad1Var.w()) {
                        ad1Var.n();
                    }
                    ad1Var.o(ad1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = ad1Var;
                }
            }
            this = ad1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ey.a;
        long j = h;
        tu3 tu3Var = (tu3) unsafe.getObjectVolatile(this, j);
        if (tu3Var == null) {
            return;
        }
        tu3Var.dispose();
        unsafe.putObjectVolatile(this, j, b18.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    boolean z3 = false;
                    if (i == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v03 v03Var = this.d;
                    if (!z && (v03Var instanceof nu3)) {
                        if (i != 1 && i != 2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        int i3 = this.c;
                        if (i3 == 1 || i3 == 2) {
                            z3 = true;
                        }
                        if (z2 == z3) {
                            nu3 nu3Var = (nu3) v03Var;
                            l13 l13Var = nu3Var.d;
                            i13 context = nu3Var.e.getContext();
                            if (l13Var.d(context)) {
                                l13Var.c(context, this);
                                return;
                            }
                            ua4 a = t9c.a();
                            if (a.c >= 4294967296L) {
                                lt ltVar = a.e;
                                if (ltVar == null) {
                                    ltVar = new lt();
                                    a.e = ltVar;
                                }
                                ltVar.addLast(this);
                                return;
                            }
                            a.i(true);
                            try {
                                b5f.a(this, v03Var, true);
                                do {
                                } while (a.l());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    b5f.a(this, v03Var, z);
                    return;
                }
                wzb.b("Already resumed");
                return;
            }
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = ad1Var;
        }
    }

    public Throwable p(n76 n76Var) {
        return n76Var.getCancellationException();
    }

    public final Object q() {
        z66 z66Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof ot2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (z66Var = (z66) this.e.get(bt7.b)) != null && !z66Var.isActive()) {
                            CancellationException cancellationException = z66Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((ot2) r).a;
                }
                wzb.b("Already suspended");
                return null;
            }
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((tu3) unsafe.getObjectVolatile(ad1Var, h)) == null) {
                    ad1Var.t();
                }
                if (w) {
                    ad1Var.z();
                }
                return r13.a;
            }
            this = ad1Var;
        }
    }

    public final Object r() {
        return ey.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            obj = new ot2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        tu3 t = t();
        if (t != null && !(r() instanceof c18)) {
            t.dispose();
            ey.a.putObjectVolatile(this, h, b18.a);
        }
    }

    public final tu3 t() {
        z66 z66Var = (z66) this.e.get(bt7.b);
        if (z66Var == null) {
            return null;
        }
        tu3 c = ddf.c(z66Var, true, new jk2(this));
        while (true) {
            Unsafe unsafe = ey.a;
            long j = h;
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapObject(ad1Var, j, (Object) null, c) || unsafe.getObjectVolatile(ad1Var, j) != null) {
                break;
            }
            this = ad1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(md3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof c18) {
            str = "Active";
        } else if (r instanceof cd1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(md3.a(this));
        return sb.toString();
    }

    public final void u(xz4 xz4Var) {
        v(new vc1(xz4Var, (byte) 1));
    }

    public final void v(defpackage.c18 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad1.v(c18):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ey.a.getObjectVolatile((nu3) this.d, nu3.n) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad1.z():void");
    }
}
