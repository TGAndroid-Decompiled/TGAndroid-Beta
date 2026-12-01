package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class jb1 extends gq3 implements hb1, az2, wtc {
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

    public static Object D(xq7 xq7Var, Object obj, int i, iu4 iu4Var) {
        fb1 fb1Var;
        if (obj instanceof br2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (iu4Var == null && !(xq7Var instanceof fb1)) {
            return obj;
        }
        if (xq7Var instanceof fb1) {
            fb1Var = (fb1) xq7Var;
        } else {
            fb1Var = null;
        }
        return new zq2(obj, fb1Var, iu4Var, (CancellationException) null, 16);
    }

    public static void x(xq7 xq7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + xq7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, iu4 iu4Var) {
        B(obj, this.c, iu4Var);
    }

    public final void B(Object obj, int i, iu4 iu4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xq7) {
                Object D = D((xq7) objectVolatile, obj, i, iu4Var);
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
                        if (iu4Var != null) {
                            jb1Var2.k(iu4Var, lb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                a95.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = jb1Var;
        }
    }

    public final void C(ty2 ty2Var) {
        eq3 eq3Var;
        ty2 ty2Var2;
        int i;
        dy2 dy2Var = this.d;
        if (dy2Var instanceof eq3) {
            eq3Var = (eq3) dy2Var;
        } else {
            eq3Var = null;
        }
        if (eq3Var != null) {
            ty2Var2 = eq3Var.d;
        } else {
            ty2Var2 = null;
        }
        if (ty2Var2 == ty2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(lec.a, i, null);
    }

    public final yd3 E(Object obj, iu4 iu4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xq7) {
                Object D = D((xq7) objectVolatile, obj, this.c, iu4Var);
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
    public final void a(c4a c4aVar, int i) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                jb1 jb1Var = this;
                if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    jb1Var.v(c4aVar);
                    return;
                }
                this = jb1Var;
            } else {
                rmb.g("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final yd3 b(Object obj, iu4 iu4Var) {
        return E(obj, iu4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xq7)) {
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
                                    iu4 iu4Var = zq2Var.c;
                                    if (iu4Var != null) {
                                        jb1Var2.k(iu4Var, cancellationException, zq2Var.a);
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
                            rmb.g("Must be called at most once");
                            return;
                        }
                    } else {
                        jb1 jb1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        zq2 zq2Var2 = new zq2(objectVolatile, (fb1) null, (iu4) null, cancellationException3, 14);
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
                rmb.g("Not completed");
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
            bke.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(iu4 iu4Var, Throwable th, Object obj) {
        qy2 qy2Var = this.e;
        try {
            iu4Var.a(th, obj, qy2Var);
        } catch (Throwable th2) {
            bke.a(qy2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(c4a c4aVar, Throwable th) {
        qy2 qy2Var = this.e;
        int intVolatile = dx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                c4aVar.h(intVolatile, qy2Var);
                return;
            } catch (Throwable th2) {
                bke.a(qy2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        rmb.g("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof xq7)) {
                return false;
            }
            if ((objectVolatile instanceof fb1) || (objectVolatile instanceof c4a)) {
                z = true;
            }
            lb1 lb1Var = new lb1(this, th, z);
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1Var = this;
                if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, lb1Var)) {
                    xq7 xq7Var = (xq7) objectVolatile;
                    if (xq7Var instanceof fb1) {
                        jb1Var.j((fb1) objectVolatile, th);
                    } else if (xq7Var instanceof c4a) {
                        jb1Var.l((c4a) objectVolatile, th);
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
        kq3 kq3Var = (kq3) unsafe.getObjectVolatile(this, j);
        if (kq3Var == null) {
            return;
        }
        kq3Var.dispose();
        unsafe.putObjectVolatile(this, j, wq7.a);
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
                    if (!z && (dy2Var instanceof eq3)) {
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
                            eq3 eq3Var = (eq3) dy2Var;
                            ty2 ty2Var = eq3Var.d;
                            qy2 context = eq3Var.e.getContext();
                            if (ty2Var.d(context)) {
                                ty2Var.c(context, this);
                                return;
                            }
                            f64 a = hwb.a();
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
                                uoe.a(this, dy2Var, true);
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
                    uoe.a(this, dy2Var, z);
                    return;
                }
                rmb.g("Already resumed");
                return;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = jb1Var;
        }
    }

    public Throwable p(uy5 uy5Var) {
        return uy5Var.getCancellationException();
    }

    public final Object q() {
        gy5 gy5Var;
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
                        if ((i2 == 1 || i2 == 2) && (gy5Var = (gy5) this.e.get(pi5.c)) != null && !gy5Var.isActive()) {
                            CancellationException cancellationException = gy5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((br2) r).a;
                }
                rmb.g("Already suspended");
                return null;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((kq3) unsafe.getObjectVolatile(jb1Var, h)) == null) {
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
        kq3 t = t();
        if (t != null && !(r() instanceof xq7)) {
            t.dispose();
            dx.a.putObjectVolatile(this, h, wq7.a);
        }
    }

    public final kq3 t() {
        gy5 gy5Var = (gy5) this.e.get(pi5.c);
        if (gy5Var == null) {
            return null;
        }
        kq3 c = fwe.c(gy5Var, true, new yh2(this));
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
        if (r instanceof xq7) {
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

    public final void u(st4 st4Var) {
        v(new eb1(st4Var, (byte) 1));
    }

    public final void v(defpackage.xq7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb1.v(xq7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (dx.a.getObjectVolatile((eq3) this.d, eq3.n) != null) {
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
