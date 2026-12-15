package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class jc1 extends xr3 implements hc1, n03, ryc {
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

    public static Object D(wu7 wu7Var, Object obj, int i, gw4 gw4Var) {
        fc1 fc1Var;
        if (obj instanceof js2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (gw4Var == null && !(wu7Var instanceof fc1)) {
            return obj;
        }
        if (wu7Var instanceof fc1) {
            fc1Var = (fc1) wu7Var;
        } else {
            fc1Var = null;
        }
        return new hs2(obj, fc1Var, gw4Var, (CancellationException) null, 16);
    }

    public static void x(wu7 wu7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + wu7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, gw4 gw4Var) {
        B(obj, this.c, gw4Var);
    }

    public final void B(Object obj, int i, gw4 gw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof wu7) {
                Object D = D((wu7) objectVolatile, obj, i, gw4Var);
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
                        if (gw4Var != null) {
                            jc1Var2.k(gw4Var, lc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                e95.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = jc1Var;
        }
    }

    public final void C(g03 g03Var) {
        vr3 vr3Var;
        g03 g03Var2;
        int i;
        qz2 qz2Var = this.d;
        if (qz2Var instanceof vr3) {
            vr3Var = (vr3) qz2Var;
        } else {
            vr3Var = null;
        }
        if (vr3Var != null) {
            g03Var2 = vr3Var.d;
        } else {
            g03Var2 = null;
        }
        if (g03Var2 == g03Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(fjc.a, i, null);
    }

    public final vk9 E(Object obj, gw4 gw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof wu7) {
                Object D = D((wu7) objectVolatile, obj, this.c, gw4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    jc1Var = this;
                    if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, D)) {
                        boolean w = jc1Var.w();
                        vk9 vk9Var = i83.a;
                        if (!w) {
                            jc1Var.n();
                        }
                        return vk9Var;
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
    public final void a(c8a c8aVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                jc1 jc1Var = this;
                if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    jc1Var.v(c8aVar);
                    return;
                }
                this = jc1Var;
            } else {
                irb.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final vk9 b(Object obj, gw4 gw4Var) {
        return E(obj, gw4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof wu7)) {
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
                                    gw4 gw4Var = hs2Var.c;
                                    if (gw4Var != null) {
                                        jc1Var2.k(gw4Var, cancellationException, hs2Var.a);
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
                            irb.b("Must be called at most once");
                            return;
                        }
                    } else {
                        jc1 jc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        hs2 hs2Var2 = new hs2(objectVolatile, (fc1) null, (gw4) null, cancellationException3, 14);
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
                irb.b("Not completed");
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
            gpe.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(gw4 gw4Var, Throwable th, Object obj) {
        d03 d03Var = this.e;
        try {
            gw4Var.a(th, obj, d03Var);
        } catch (Throwable th2) {
            gpe.a(d03Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(c8a c8aVar, Throwable th) {
        d03 d03Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                c8aVar.h(intVolatile, d03Var);
                return;
            } catch (Throwable th2) {
                gpe.a(d03Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        irb.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof wu7)) {
                return false;
            }
            if ((objectVolatile instanceof fc1) || (objectVolatile instanceof c8a)) {
                z = true;
            }
            lc1 lc1Var = new lc1(this, th, z);
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1Var = this;
                if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, lc1Var)) {
                    wu7 wu7Var = (wu7) objectVolatile;
                    if (wu7Var instanceof fc1) {
                        jc1Var.j((fc1) objectVolatile, th);
                    } else if (wu7Var instanceof c8a) {
                        jc1Var.l((c8a) objectVolatile, th);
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
        bs3 bs3Var = (bs3) unsafe.getObjectVolatile(this, j);
        if (bs3Var == null) {
            return;
        }
        bs3Var.dispose();
        unsafe.putObjectVolatile(this, j, vu7.a);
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
                    if (!z && (qz2Var instanceof vr3)) {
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
                            vr3 vr3Var = (vr3) qz2Var;
                            g03 g03Var = vr3Var.d;
                            d03 context = vr3Var.e.getContext();
                            if (g03Var.d(context)) {
                                g03Var.c(context, this);
                                return;
                            }
                            v74 a = d1c.a();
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
                                wte.a(this, qz2Var, true);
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
                    wte.a(this, qz2Var, z);
                    return;
                }
                irb.b("Already resumed");
                return;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = jc1Var;
        }
    }

    public Throwable p(d26 d26Var) {
        return d26Var.getCancellationException();
    }

    public final Object q() {
        p16 p16Var;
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
                        if ((i2 == 1 || i2 == 2) && (p16Var = (p16) this.e.get(xl5.c)) != null && !p16Var.isActive()) {
                            CancellationException cancellationException = p16Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((js2) r).a;
                }
                irb.b("Already suspended");
                return null;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((bs3) unsafe.getObjectVolatile(jc1Var, h)) == null) {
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
        Throwable a = zm9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        bs3 t = t();
        if (t != null && !(r() instanceof wu7)) {
            t.dispose();
            cy.a.putObjectVolatile(this, h, vu7.a);
        }
    }

    public final bs3 t() {
        p16 p16Var = (p16) this.e.get(xl5.c);
        if (p16Var == null) {
            return null;
        }
        bs3 c = i1f.c(p16Var, true, new gj2(this));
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
        if (r instanceof wu7) {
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

    public final void u(qv4 qv4Var) {
        v(new ec1(qv4Var, (byte) 1));
    }

    public final void v(defpackage.wu7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc1.v(wu7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (cy.a.getObjectVolatile((vr3) this.d, vr3.n) != null) {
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
