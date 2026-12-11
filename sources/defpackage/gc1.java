package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class gc1 extends jr3 implements ec1, a03, ywc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final dz2 d;
    public final qz2 e;

    static {
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public gc1(int i, dz2 dz2Var) {
        super(i);
        this.d = dz2Var;
        this.e = dz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = j9.a;
    }

    public static Object D(au7 au7Var, Object obj, int i, tv4 tv4Var) {
        cc1 cc1Var;
        if (obj instanceof xr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (tv4Var == null && !(au7Var instanceof cc1)) {
            return obj;
        }
        if (au7Var instanceof cc1) {
            cc1Var = (cc1) au7Var;
        } else {
            cc1Var = null;
        }
        return new vr2(obj, cc1Var, tv4Var, (CancellationException) null, 16);
    }

    public static void x(au7 au7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + au7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, tv4 tv4Var) {
        B(obj, this.c, tv4Var);
    }

    public final void B(Object obj, int i, tv4 tv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof au7) {
                Object D = D((au7) objectVolatile, obj, i, tv4Var);
                while (true) {
                    Unsafe unsafe2 = ay.a;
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
                        if (tv4Var != null) {
                            gc1Var2.k(tv4Var, ic1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                pb5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = gc1Var;
        }
    }

    public final void C(tz2 tz2Var) {
        hr3 hr3Var;
        tz2 tz2Var2;
        int i;
        dz2 dz2Var = this.d;
        if (dz2Var instanceof hr3) {
            hr3Var = (hr3) dz2Var;
        } else {
            hr3Var = null;
        }
        if (hr3Var != null) {
            tz2Var2 = hr3Var.d;
        } else {
            tz2Var2 = null;
        }
        if (tz2Var2 == tz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(mhc.a, i, null);
    }

    public final qv2 E(Object obj, tv4 tv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof au7) {
                Object D = D((au7) objectVolatile, obj, this.c, tv4Var);
                while (true) {
                    Unsafe unsafe2 = ay.a;
                    gc1Var = this;
                    if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                        boolean w = gc1Var.w();
                        qv2 qv2Var = u73.a;
                        if (!w) {
                            gc1Var.n();
                        }
                        return qv2Var;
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
    public final void a(y6a y6aVar, int i) {
        while (true) {
            Unsafe unsafe = ay.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                gc1 gc1Var = this;
                if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    gc1Var.v(y6aVar);
                    return;
                }
                this = gc1Var;
            } else {
                xpb.d("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final qv2 b(Object obj, tv4 tv4Var) {
        return E(obj, tv4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof au7)) {
                if (!(objectVolatile instanceof xr2)) {
                    if (objectVolatile instanceof vr2) {
                        vr2 vr2Var = (vr2) objectVolatile;
                        if (vr2Var.e == null) {
                            vr2 a = vr2.a(vr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ay.a;
                                gc1 gc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(gc1Var2, n, objectVolatile, a)) {
                                    cc1 cc1Var = vr2Var.b;
                                    if (cc1Var != null) {
                                        gc1Var2.j(cc1Var, cancellationException);
                                    }
                                    tv4 tv4Var = vr2Var.c;
                                    if (tv4Var != null) {
                                        gc1Var2.k(tv4Var, cancellationException, vr2Var.a);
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
                            xpb.d("Must be called at most once");
                            return;
                        }
                    } else {
                        gc1 gc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        vr2 vr2Var2 = new vr2(objectVolatile, (cc1) null, (tv4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            vr2 vr2Var3 = vr2Var2;
                            Unsafe unsafe3 = ay.a;
                            gc1Var = gc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(gc1Var, n, objectVolatile, vr2Var3);
                            vr2Var2 = vr2Var3;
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
                xpb.d("Not completed");
                return;
            }
        }
    }

    @Override
    public final dz2 d() {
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
        if (obj instanceof vr2) {
            return ((vr2) obj).a;
        }
        return obj;
    }

    @Override
    public final a03 getCallerFrame() {
        dz2 dz2Var = this.d;
        if (dz2Var instanceof a03) {
            return (a03) dz2Var;
        }
        return null;
    }

    @Override
    public final qz2 getContext() {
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
            fne.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(tv4 tv4Var, Throwable th, Object obj) {
        qz2 qz2Var = this.e;
        try {
            tv4Var.a(th, obj, qz2Var);
        } catch (Throwable th2) {
            fne.a(qz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(y6a y6aVar, Throwable th) {
        qz2 qz2Var = this.e;
        int intVolatile = ay.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                y6aVar.h(intVolatile, qz2Var);
                return;
            } catch (Throwable th2) {
                fne.a(qz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        xpb.d("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof au7)) {
                return false;
            }
            if ((objectVolatile instanceof cc1) || (objectVolatile instanceof y6a)) {
                z = true;
            }
            ic1 ic1Var = new ic1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ay.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, ic1Var)) {
                    au7 au7Var = (au7) objectVolatile;
                    if (au7Var instanceof cc1) {
                        gc1Var.j((cc1) objectVolatile, th);
                    } else if (au7Var instanceof y6a) {
                        gc1Var.l((y6a) objectVolatile, th);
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
        Unsafe unsafe = ay.a;
        long j = h;
        nr3 nr3Var = (nr3) unsafe.getObjectVolatile(this, j);
        if (nr3Var == null) {
            return;
        }
        nr3Var.dispose();
        unsafe.putObjectVolatile(this, j, zt7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = ay.a;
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
                    dz2 dz2Var = this.d;
                    if (!z && (dz2Var instanceof hr3)) {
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
                            hr3 hr3Var = (hr3) dz2Var;
                            tz2 tz2Var = hr3Var.d;
                            qz2 context = hr3Var.e.getContext();
                            if (tz2Var.d(context)) {
                                tz2Var.c(context, this);
                                return;
                            }
                            h74 a = mzb.a();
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
                                yre.a(this, dz2Var, true);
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
                    yre.a(this, dz2Var, z);
                    return;
                }
                xpb.d("Already resumed");
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = gc1Var;
        }
    }

    public Throwable p(h16 h16Var) {
        return h16Var.getCancellationException();
    }

    public final Object q() {
        t06 t06Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ay.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof xr2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (t06Var = (t06) this.e.get(cl5.c)) != null && !t06Var.isActive()) {
                            CancellationException cancellationException = t06Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((xr2) r).a;
                }
                xpb.d("Already suspended");
                return null;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((nr3) unsafe.getObjectVolatile(gc1Var, h)) == null) {
                    gc1Var.t();
                }
                if (w) {
                    gc1Var.z();
                }
                return zz2.a;
            }
            this = gc1Var;
        }
    }

    public final Object r() {
        return ay.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = vl9.a(obj);
        if (a != null) {
            obj = new xr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        nr3 t = t();
        if (t != null && !(r() instanceof au7)) {
            t.dispose();
            ay.a.putObjectVolatile(this, h, zt7.a);
        }
    }

    public final nr3 t() {
        t06 t06Var = (t06) this.e.get(cl5.c);
        if (t06Var == null) {
            return null;
        }
        nr3 c = nze.c(t06Var, true, new ui2(this));
        while (true) {
            Unsafe unsafe = ay.a;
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
        sb.append(sb3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof au7) {
            str = "Active";
        } else if (r instanceof ic1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(sb3.a(this));
        return sb.toString();
    }

    public final void u(dv4 dv4Var) {
        v(new bc1(dv4Var, (byte) 1));
    }

    public final void v(defpackage.au7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc1.v(au7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ay.a.getObjectVolatile((hr3) this.d, hr3.n) != null) {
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
