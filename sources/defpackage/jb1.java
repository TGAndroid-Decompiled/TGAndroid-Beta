package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class jb1 extends hq3 implements hb1, az2, utc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final dy2 d;
    public final qy2 e;

    static {
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jb1(int i, dy2 dy2Var) {
        super(i);
        this.d = dy2Var;
        this.e = dy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(wq7 wq7Var, Object obj, int i, ju4 ju4Var) {
        fb1 fb1Var;
        if (obj instanceof br2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (ju4Var == null && !(wq7Var instanceof fb1)) {
            return obj;
        }
        if (wq7Var instanceof fb1) {
            fb1Var = (fb1) wq7Var;
        } else {
            fb1Var = null;
        }
        return new zq2(obj, fb1Var, ju4Var, (CancellationException) null, 16);
    }

    public static void x(wq7 wq7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + wq7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, ju4 ju4Var) {
        B(obj, this.c, ju4Var);
    }

    public final void B(Object obj, int i, ju4 ju4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof wq7) {
                Object D = D((wq7) objectVolatile, obj, i, ju4Var);
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    jb1Var = this;
                    if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, D)) {
                        if (!jb1Var.w()) {
                            jb1Var.n();
                        }
                        jb1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = jb1Var;
                    }
                }
            } else {
                jb1 jb1Var2 = this;
                if (objectVolatile instanceof lb1) {
                    lb1 lb1Var = (lb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(lb1Var, lb1.c, 0, 1)) {
                        if (ju4Var != null) {
                            jb1Var2.k(ju4Var, lb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                b95.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = jb1Var;
        }
    }

    public final void C(ty2 ty2Var) {
        fq3 fq3Var;
        ty2 ty2Var2;
        int i;
        dy2 dy2Var = this.d;
        if (dy2Var instanceof fq3) {
            fq3Var = (fq3) dy2Var;
        } else {
            fq3Var = null;
        }
        if (fq3Var != null) {
            ty2Var2 = fq3Var.d;
        } else {
            ty2Var2 = null;
        }
        if (ty2Var2 == ty2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(jec.a, i, null);
    }

    public final yd3 E(Object obj, ju4 ju4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof wq7) {
                Object D = D((wq7) objectVolatile, obj, this.c, ju4Var);
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    jb1Var = this;
                    if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, D)) {
                        boolean w = jb1Var.w();
                        yd3 yd3Var = t63.a;
                        if (!w) {
                            jb1Var.n();
                        }
                        return yd3Var;
                    } else if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = jb1Var;
                    }
                }
            } else {
                return null;
            }
            this = jb1Var;
        }
    }

    @Override
    public final void a(b4a b4aVar, int i) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                jb1 jb1Var = this;
                if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    jb1Var.v(b4aVar);
                    return;
                }
                this = jb1Var;
            } else {
                qmb.g("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final yd3 b(Object obj, ju4 ju4Var) {
        return E(obj, ju4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof wq7)) {
                if (!(objectVolatile instanceof br2)) {
                    if (objectVolatile instanceof zq2) {
                        zq2 zq2Var = (zq2) objectVolatile;
                        if (zq2Var.e == null) {
                            zq2 a = zq2.a(zq2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = dx.a;
                                jb1 jb1Var2 = this;
                                if (unsafe2.compareAndSwapObject(jb1Var2, n, objectVolatile, a)) {
                                    fb1 fb1Var = zq2Var.b;
                                    if (fb1Var != null) {
                                        jb1Var2.j(fb1Var, cancellationException);
                                    }
                                    ju4 ju4Var = zq2Var.c;
                                    if (ju4Var != null) {
                                        jb1Var2.k(ju4Var, cancellationException, zq2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(jb1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    jb1Var = jb1Var2;
                                    break;
                                } else {
                                    this = jb1Var2;
                                }
                            }
                        } else {
                            qmb.g("Must be called at most once");
                            return;
                        }
                    } else {
                        jb1 jb1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        zq2 zq2Var2 = new zq2(objectVolatile, (fb1) null, (ju4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            zq2 zq2Var3 = zq2Var2;
                            Unsafe unsafe3 = dx.a;
                            jb1Var = jb1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(jb1Var, n, objectVolatile, zq2Var3);
                            zq2Var2 = zq2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(jb1Var, j) != objectVolatile) {
                                break;
                            }
                            jb1Var3 = jb1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = jb1Var;
                } else {
                    return;
                }
            } else {
                qmb.g("Not completed");
                return;
            }
        }
    }

    @Override
    public final dy2 d() {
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
        if (obj instanceof zq2) {
            return ((zq2) obj).a;
        }
        return obj;
    }

    @Override
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.d;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override
    public final qy2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(fb1 fb1Var, Throwable th) {
        try {
            fb1Var.a(th);
        } catch (Throwable th2) {
            ake.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(ju4 ju4Var, Throwable th, Object obj) {
        qy2 qy2Var = this.e;
        try {
            ju4Var.a(th, obj, qy2Var);
        } catch (Throwable th2) {
            ake.a(qy2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(b4a b4aVar, Throwable th) {
        qy2 qy2Var = this.e;
        int intVolatile = dx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                b4aVar.h(intVolatile, qy2Var);
                return;
            } catch (Throwable th2) {
                ake.a(qy2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        qmb.g("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof wq7)) {
                return false;
            }
            if ((objectVolatile instanceof fb1) || (objectVolatile instanceof b4a)) {
                z = true;
            }
            lb1 lb1Var = new lb1(this, th, z);
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1Var = this;
                if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, lb1Var)) {
                    wq7 wq7Var = (wq7) objectVolatile;
                    if (wq7Var instanceof fb1) {
                        jb1Var.j((fb1) objectVolatile, th);
                    } else if (wq7Var instanceof b4a) {
                        jb1Var.l((b4a) objectVolatile, th);
                    }
                    if (!jb1Var.w()) {
                        jb1Var.n();
                    }
                    jb1Var.o(jb1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = jb1Var;
                }
            }
            this = jb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = dx.a;
        long j = h;
        lq3 lq3Var = (lq3) unsafe.getObjectVolatile(this, j);
        if (lq3Var == null) {
            return;
        }
        lq3Var.dispose();
        unsafe.putObjectVolatile(this, j, vq7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = dx.a;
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
                    dy2 dy2Var = this.d;
                    if (!z && (dy2Var instanceof fq3)) {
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
                            fq3 fq3Var = (fq3) dy2Var;
                            ty2 ty2Var = fq3Var.d;
                            qy2 context = fq3Var.e.getContext();
                            if (ty2Var.d(context)) {
                                ty2Var.c(context, this);
                                return;
                            }
                            g64 a = fwb.a();
                            if (a.c >= 4294967296L) {
                                js jsVar = a.e;
                                if (jsVar == null) {
                                    jsVar = new js();
                                    a.e = jsVar;
                                }
                                jsVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                toe.a(this, dy2Var, true);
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
                    toe.a(this, dy2Var, z);
                    return;
                }
                qmb.g("Already resumed");
                return;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = jb1Var;
        }
    }

    public Throwable p(vy5 vy5Var) {
        return vy5Var.getCancellationException();
    }

    public final Object q() {
        hy5 hy5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof br2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (hy5Var = (hy5) this.e.get(qi5.c)) != null && !hy5Var.isActive()) {
                            CancellationException cancellationException = hy5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((br2) r).a;
                }
                qmb.g("Already suspended");
                return null;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((lq3) unsafe.getObjectVolatile(jb1Var, h)) == null) {
                    jb1Var.t();
                }
                if (w) {
                    jb1Var.z();
                }
                return zy2.a;
            }
            this = jb1Var;
        }
    }

    public final Object r() {
        return dx.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            obj = new br2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        lq3 t = t();
        if (t != null && !(r() instanceof wq7)) {
            t.dispose();
            dx.a.putObjectVolatile(this, h, vq7.a);
        }
    }

    public final lq3 t() {
        hy5 hy5Var = (hy5) this.e.get(qi5.c);
        if (hy5Var == null) {
            return null;
        }
        lq3 c = ewe.c(hy5Var, true, new yh2(this));
        while (true) {
            Unsafe unsafe = dx.a;
            long j = h;
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapObject(jb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(jb1Var, j) != null) {
                break;
            }
            this = jb1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ra3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof wq7) {
            str = "Active";
        } else if (r instanceof lb1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(ra3.a(this));
        return sb.toString();
    }

    public final void u(tt4 tt4Var) {
        v(new eb1(tt4Var, (byte) 1));
    }

    public final void v(defpackage.wq7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb1.v(wq7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (dx.a.getObjectVolatile((fq3) this.d, fq3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb1.z():void");
    }
}
