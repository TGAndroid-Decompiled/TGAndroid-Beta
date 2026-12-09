package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class gc1 extends kr3 implements ec1, d03, hxc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final gz2 d;
    public final tz2 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public gc1(int i, gz2 gz2Var) {
        super(i);
        this.d = gz2Var;
        this.e = gz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = j9.a;
    }

    public static Object D(mu7 mu7Var, Object obj, int i, vv4 vv4Var) {
        cc1 cc1Var;
        if (obj instanceof yr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (vv4Var == null && !(mu7Var instanceof cc1)) {
            return obj;
        }
        if (mu7Var instanceof cc1) {
            cc1Var = (cc1) mu7Var;
        } else {
            cc1Var = null;
        }
        return new wr2(obj, cc1Var, vv4Var, (CancellationException) null, 16);
    }

    public static void x(mu7 mu7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mu7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, vv4 vv4Var) {
        B(obj, this.c, vv4Var);
    }

    public final void B(Object obj, int i, vv4 vv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mu7) {
                Object D = D((mu7) objectVolatile, obj, i, vv4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gc1Var = this;
                    if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                        if (!gc1Var.w()) {
                            gc1Var.n();
                        }
                        gc1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = gc1Var;
                    }
                }
            } else {
                gc1 gc1Var2 = this;
                if (objectVolatile instanceof ic1) {
                    ic1 ic1Var = (ic1) objectVolatile;
                    if (unsafe.compareAndSwapInt(ic1Var, ic1.c, 0, 1)) {
                        if (vv4Var != null) {
                            gc1Var2.k(vv4Var, ic1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                pb5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = gc1Var;
        }
    }

    public final void C(wz2 wz2Var) {
        ir3 ir3Var;
        wz2 wz2Var2;
        int i;
        gz2 gz2Var = this.d;
        if (gz2Var instanceof ir3) {
            ir3Var = (ir3) gz2Var;
        } else {
            ir3Var = null;
        }
        if (ir3Var != null) {
            wz2Var2 = ir3Var.d;
        } else {
            wz2Var2 = null;
        }
        if (wz2Var2 == wz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(whc.a, i, null);
    }

    public final sv2 E(Object obj, vv4 vv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mu7) {
                Object D = D((mu7) objectVolatile, obj, this.c, vv4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gc1Var = this;
                    if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                        boolean w = gc1Var.w();
                        sv2 sv2Var = w73.a;
                        if (!w) {
                            gc1Var.n();
                        }
                        return sv2Var;
                    } else if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = gc1Var;
                    }
                }
            } else {
                return null;
            }
            this = gc1Var;
        }
    }

    @Override
    public final void a(e7a e7aVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                gc1 gc1Var = this;
                if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    gc1Var.v(e7aVar);
                    return;
                }
                this = gc1Var;
            } else {
                bqb.d("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final sv2 b(Object obj, vv4 vv4Var) {
        return E(obj, vv4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mu7)) {
                if (!(objectVolatile instanceof yr2)) {
                    if (objectVolatile instanceof wr2) {
                        wr2 wr2Var = (wr2) objectVolatile;
                        if (wr2Var.e == null) {
                            wr2 a = wr2.a(wr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = cy.a;
                                gc1 gc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(gc1Var2, n, objectVolatile, a)) {
                                    cc1 cc1Var = wr2Var.b;
                                    if (cc1Var != null) {
                                        gc1Var2.j(cc1Var, cancellationException);
                                    }
                                    vv4 vv4Var = wr2Var.c;
                                    if (vv4Var != null) {
                                        gc1Var2.k(vv4Var, cancellationException, wr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(gc1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    gc1Var = gc1Var2;
                                    break;
                                } else {
                                    this = gc1Var2;
                                }
                            }
                        } else {
                            bqb.d("Must be called at most once");
                            return;
                        }
                    } else {
                        gc1 gc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        wr2 wr2Var2 = new wr2(objectVolatile, (cc1) null, (vv4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            wr2 wr2Var3 = wr2Var2;
                            Unsafe unsafe3 = cy.a;
                            gc1Var = gc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(gc1Var, n, objectVolatile, wr2Var3);
                            wr2Var2 = wr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(gc1Var, j) != objectVolatile) {
                                break;
                            }
                            gc1Var3 = gc1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = gc1Var;
                } else {
                    return;
                }
            } else {
                bqb.d("Not completed");
                return;
            }
        }
    }

    @Override
    public final gz2 d() {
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
        if (obj instanceof wr2) {
            return ((wr2) obj).a;
        }
        return obj;
    }

    @Override
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.d;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override
    public final tz2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(cc1 cc1Var, Throwable th) {
        try {
            cc1Var.a(th);
        } catch (Throwable th2) {
            nne.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(vv4 vv4Var, Throwable th, Object obj) {
        tz2 tz2Var = this.e;
        try {
            vv4Var.a(th, obj, tz2Var);
        } catch (Throwable th2) {
            nne.a(tz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(e7a e7aVar, Throwable th) {
        tz2 tz2Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                e7aVar.h(intVolatile, tz2Var);
                return;
            } catch (Throwable th2) {
                nne.a(tz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        bqb.d("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof mu7)) {
                return false;
            }
            if ((objectVolatile instanceof cc1) || (objectVolatile instanceof e7a)) {
                z = true;
            }
            ic1 ic1Var = new ic1(this, th, z);
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, ic1Var)) {
                    mu7 mu7Var = (mu7) objectVolatile;
                    if (mu7Var instanceof cc1) {
                        gc1Var.j((cc1) objectVolatile, th);
                    } else if (mu7Var instanceof e7a) {
                        gc1Var.l((e7a) objectVolatile, th);
                    }
                    if (!gc1Var.w()) {
                        gc1Var.n();
                    }
                    gc1Var.o(gc1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = gc1Var;
                }
            }
            this = gc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cy.a;
        long j = h;
        or3 or3Var = (or3) unsafe.getObjectVolatile(this, j);
        if (or3Var == null) {
            return;
        }
        or3Var.dispose();
        unsafe.putObjectVolatile(this, j, lu7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = cy.a;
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
                    gz2 gz2Var = this.d;
                    if (!z && (gz2Var instanceof ir3)) {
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
                            ir3 ir3Var = (ir3) gz2Var;
                            wz2 wz2Var = ir3Var.d;
                            tz2 context = ir3Var.e.getContext();
                            if (wz2Var.d(context)) {
                                wz2Var.c(context, this);
                                return;
                            }
                            i74 a = rzb.a();
                            if (a.c >= 4294967296L) {
                                jt jtVar = a.e;
                                if (jtVar == null) {
                                    jtVar = new jt();
                                    a.e = jtVar;
                                }
                                jtVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                gse.a(this, gz2Var, true);
                                do {
                                } while (a.i());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    gse.a(this, gz2Var, z);
                    return;
                }
                bqb.d("Already resumed");
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = gc1Var;
        }
    }

    public Throwable p(j16 j16Var) {
        return j16Var.getCancellationException();
    }

    public final Object q() {
        v06 v06Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof yr2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (v06Var = (v06) this.e.get(dl5.c)) != null && !v06Var.isActive()) {
                            CancellationException cancellationException = v06Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((yr2) r).a;
                }
                bqb.d("Already suspended");
                return null;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((or3) unsafe.getObjectVolatile(gc1Var, h)) == null) {
                    gc1Var.t();
                }
                if (w) {
                    gc1Var.z();
                }
                return c03.a;
            }
            this = gc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            obj = new yr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        or3 t = t();
        if (t != null && !(r() instanceof mu7)) {
            t.dispose();
            cy.a.putObjectVolatile(this, h, lu7.a);
        }
    }

    public final or3 t() {
        v06 v06Var = (v06) this.e.get(dl5.c);
        if (v06Var == null) {
            return null;
        }
        or3 c = wze.c(v06Var, true, new ui2(this));
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapObject(gc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(gc1Var, j) != null) {
                break;
            }
            this = gc1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ub3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof mu7) {
            str = "Active";
        } else if (r instanceof ic1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(ub3.a(this));
        return sb.toString();
    }

    public final void u(fv4 fv4Var) {
        v(new bc1(fv4Var, (byte) 1));
    }

    public final void v(defpackage.mu7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc1.v(mu7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (cy.a.getObjectVolatile((ir3) this.d, ir3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc1.z():void");
    }
}
