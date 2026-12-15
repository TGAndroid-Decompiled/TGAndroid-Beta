package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class jc1 extends zr3 implements hc1, n03, azc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final qz2 d;
    public final d03 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jc1(int i, qz2 qz2Var) {
        super(i);
        this.d = qz2Var;
        this.e = qz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(zu7 zu7Var, Object obj, int i, iw4 iw4Var) {
        fc1 fc1Var;
        if (obj instanceof js2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (iw4Var == null && !(zu7Var instanceof fc1)) {
            return obj;
        }
        if (zu7Var instanceof fc1) {
            fc1Var = (fc1) zu7Var;
        } else {
            fc1Var = null;
        }
        return new hs2(obj, fc1Var, iw4Var, (CancellationException) null, 16);
    }

    public static void x(zu7 zu7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + zu7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, iw4 iw4Var) {
        B(obj, this.c, iw4Var);
    }

    public final void B(Object obj, int i, iw4 iw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof zu7) {
                Object D = D((zu7) objectVolatile, obj, i, iw4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    jc1Var = this;
                    if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, D)) {
                        if (!jc1Var.w()) {
                            jc1Var.n();
                        }
                        jc1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = jc1Var;
                    }
                }
            } else {
                jc1 jc1Var2 = this;
                if (objectVolatile instanceof lc1) {
                    lc1 lc1Var = (lc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(lc1Var, lc1.c, 0, 1)) {
                        if (iw4Var != null) {
                            jc1Var2.k(iw4Var, lc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                g95.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = jc1Var;
        }
    }

    public final void C(g03 g03Var) {
        xr3 xr3Var;
        g03 g03Var2;
        int i;
        qz2 qz2Var = this.d;
        if (qz2Var instanceof xr3) {
            xr3Var = (xr3) qz2Var;
        } else {
            xr3Var = null;
        }
        if (xr3Var != null) {
            g03Var2 = xr3Var.d;
        } else {
            g03Var2 = null;
        }
        if (g03Var2 == g03Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(mjc.a, i, null);
    }

    public final yk9 E(Object obj, iw4 iw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof zu7) {
                Object D = D((zu7) objectVolatile, obj, this.c, iw4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    jc1Var = this;
                    if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, D)) {
                        boolean w = jc1Var.w();
                        yk9 yk9Var = i83.a;
                        if (!w) {
                            jc1Var.n();
                        }
                        return yk9Var;
                    } else if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = jc1Var;
                    }
                }
            } else {
                return null;
            }
            this = jc1Var;
        }
    }

    @Override
    public final void a(f8a f8aVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                jc1 jc1Var = this;
                if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    jc1Var.v(f8aVar);
                    return;
                }
                this = jc1Var;
            } else {
                prb.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final yk9 b(Object obj, iw4 iw4Var) {
        return E(obj, iw4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof zu7)) {
                if (!(objectVolatile instanceof js2)) {
                    if (objectVolatile instanceof hs2) {
                        hs2 hs2Var = (hs2) objectVolatile;
                        if (hs2Var.e == null) {
                            hs2 a = hs2.a(hs2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = cy.a;
                                jc1 jc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(jc1Var2, n, objectVolatile, a)) {
                                    fc1 fc1Var = hs2Var.b;
                                    if (fc1Var != null) {
                                        jc1Var2.j(fc1Var, cancellationException);
                                    }
                                    iw4 iw4Var = hs2Var.c;
                                    if (iw4Var != null) {
                                        jc1Var2.k(iw4Var, cancellationException, hs2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(jc1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    jc1Var = jc1Var2;
                                    break;
                                } else {
                                    this = jc1Var2;
                                }
                            }
                        } else {
                            prb.b("Must be called at most once");
                            return;
                        }
                    } else {
                        jc1 jc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        hs2 hs2Var2 = new hs2(objectVolatile, (fc1) null, (iw4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            hs2 hs2Var3 = hs2Var2;
                            Unsafe unsafe3 = cy.a;
                            jc1Var = jc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(jc1Var, n, objectVolatile, hs2Var3);
                            hs2Var2 = hs2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(jc1Var, j) != objectVolatile) {
                                break;
                            }
                            jc1Var3 = jc1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = jc1Var;
                } else {
                    return;
                }
            } else {
                prb.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final qz2 d() {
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
        if (obj instanceof hs2) {
            return ((hs2) obj).a;
        }
        return obj;
    }

    @Override
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.d;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override
    public final d03 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(fc1 fc1Var, Throwable th) {
        try {
            fc1Var.a(th);
        } catch (Throwable th2) {
            qpe.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(iw4 iw4Var, Throwable th, Object obj) {
        d03 d03Var = this.e;
        try {
            iw4Var.a(th, obj, d03Var);
        } catch (Throwable th2) {
            qpe.a(d03Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(f8a f8aVar, Throwable th) {
        d03 d03Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                f8aVar.h(intVolatile, d03Var);
                return;
            } catch (Throwable th2) {
                qpe.a(d03Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        prb.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof zu7)) {
                return false;
            }
            if ((objectVolatile instanceof fc1) || (objectVolatile instanceof f8a)) {
                z = true;
            }
            lc1 lc1Var = new lc1(this, th, z);
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1Var = this;
                if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, lc1Var)) {
                    zu7 zu7Var = (zu7) objectVolatile;
                    if (zu7Var instanceof fc1) {
                        jc1Var.j((fc1) objectVolatile, th);
                    } else if (zu7Var instanceof f8a) {
                        jc1Var.l((f8a) objectVolatile, th);
                    }
                    if (!jc1Var.w()) {
                        jc1Var.n();
                    }
                    jc1Var.o(jc1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = jc1Var;
                }
            }
            this = jc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cy.a;
        long j = h;
        ds3 ds3Var = (ds3) unsafe.getObjectVolatile(this, j);
        if (ds3Var == null) {
            return;
        }
        ds3Var.dispose();
        unsafe.putObjectVolatile(this, j, yu7.a);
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
                    qz2 qz2Var = this.d;
                    if (!z && (qz2Var instanceof xr3)) {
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
                            xr3 xr3Var = (xr3) qz2Var;
                            g03 g03Var = xr3Var.d;
                            d03 context = xr3Var.e.getContext();
                            if (g03Var.d(context)) {
                                g03Var.c(context, this);
                                return;
                            }
                            x74 a = k1c.a();
                            if (a.c >= 4294967296L) {
                                kt ktVar = a.e;
                                if (ktVar == null) {
                                    ktVar = new kt();
                                    a.e = ktVar;
                                }
                                ktVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                gue.a(this, qz2Var, true);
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
                    gue.a(this, qz2Var, z);
                    return;
                }
                prb.b("Already resumed");
                return;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = jc1Var;
        }
    }

    public Throwable p(f26 f26Var) {
        return f26Var.getCancellationException();
    }

    public final Object q() {
        r16 r16Var;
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
                    if (!(r instanceof js2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (r16Var = (r16) this.e.get(zl5.c)) != null && !r16Var.isActive()) {
                            CancellationException cancellationException = r16Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((js2) r).a;
                }
                prb.b("Already suspended");
                return null;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((ds3) unsafe.getObjectVolatile(jc1Var, h)) == null) {
                    jc1Var.t();
                }
                if (w) {
                    jc1Var.z();
                }
                return m03.a;
            }
            this = jc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = cn9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        ds3 t = t();
        if (t != null && !(r() instanceof zu7)) {
            t.dispose();
            cy.a.putObjectVolatile(this, h, yu7.a);
        }
    }

    public final ds3 t() {
        r16 r16Var = (r16) this.e.get(zl5.c);
        if (r16Var == null) {
            return null;
        }
        ds3 c = s1f.c(r16Var, true, new gj2(this));
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapObject(jc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(jc1Var, j) != null) {
                break;
            }
            this = jc1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(gc3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof zu7) {
            str = "Active";
        } else if (r instanceof lc1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(gc3.a(this));
        return sb.toString();
    }

    public final void u(sv4 sv4Var) {
        v(new ec1(sv4Var, (byte) 1));
    }

    public final void v(defpackage.zu7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc1.v(zu7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (cy.a.getObjectVolatile((xr3) this.d, xr3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc1.z():void");
    }
}
