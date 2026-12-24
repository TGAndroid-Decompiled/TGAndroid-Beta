package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class gc1 extends ds3 implements ec1, k03, l2d {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final nz2 d;
    public final a03 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public gc1(int i, nz2 nz2Var) {
        super(i);
        this.d = nz2Var;
        this.e = nz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(fw7 fw7Var, Object obj, int i, qw4 qw4Var) {
        cc1 cc1Var;
        if (obj instanceof hs2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (qw4Var == null && !(fw7Var instanceof cc1)) {
            return obj;
        }
        if (fw7Var instanceof cc1) {
            cc1Var = (cc1) fw7Var;
        } else {
            cc1Var = null;
        }
        return new fs2(obj, cc1Var, qw4Var, (CancellationException) null, 16);
    }

    public static void x(fw7 fw7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + fw7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, qw4 qw4Var) {
        B(obj, this.c, qw4Var);
    }

    public final void B(Object obj, int i, qw4 qw4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof fw7) {
                Object D = D((fw7) objectVolatile, obj, i, qw4Var);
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
                        if (qw4Var != null) {
                            gc1Var2.k(qw4Var, ic1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ad5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = gc1Var;
        }
    }

    public final void C(d03 d03Var) {
        bs3 bs3Var;
        d03 d03Var2;
        int i;
        nz2 nz2Var = this.d;
        if (nz2Var instanceof bs3) {
            bs3Var = (bs3) nz2Var;
        } else {
            bs3Var = null;
        }
        if (bs3Var != null) {
            d03Var2 = bs3Var.d;
        } else {
            d03Var2 = null;
        }
        if (d03Var2 == d03Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(emc.a, i, null);
    }

    public final kf3 E(Object obj, qw4 qw4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof fw7) {
                Object D = D((fw7) objectVolatile, obj, this.c, qw4Var);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gc1Var = this;
                    if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                        boolean w = gc1Var.w();
                        kf3 kf3Var = d83.a;
                        if (!w) {
                            gc1Var.n();
                        }
                        return kf3Var;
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
    public final void a(daa daaVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                gc1 gc1Var = this;
                if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    gc1Var.v(daaVar);
                    return;
                }
                this = gc1Var;
            } else {
                cub.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final kf3 b(Object obj, qw4 qw4Var) {
        return E(obj, qw4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof fw7)) {
                if (!(objectVolatile instanceof hs2)) {
                    if (objectVolatile instanceof fs2) {
                        fs2 fs2Var = (fs2) objectVolatile;
                        if (fs2Var.e == null) {
                            fs2 a = fs2.a(fs2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = cy.a;
                                gc1 gc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(gc1Var2, n, objectVolatile, a)) {
                                    cc1 cc1Var = fs2Var.b;
                                    if (cc1Var != null) {
                                        gc1Var2.j(cc1Var, cancellationException);
                                    }
                                    qw4 qw4Var = fs2Var.c;
                                    if (qw4Var != null) {
                                        gc1Var2.k(qw4Var, cancellationException, fs2Var.a);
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
                            cub.b("Must be called at most once");
                            return;
                        }
                    } else {
                        gc1 gc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        fs2 fs2Var2 = new fs2(objectVolatile, (cc1) null, (qw4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            fs2 fs2Var3 = fs2Var2;
                            Unsafe unsafe3 = cy.a;
                            gc1Var = gc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(gc1Var, n, objectVolatile, fs2Var3);
                            fs2Var2 = fs2Var3;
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
                cub.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final nz2 d() {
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
        if (obj instanceof fs2) {
            return ((fs2) obj).a;
        }
        return obj;
    }

    @Override
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.d;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    @Override
    public final a03 getContext() {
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
            pse.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(qw4 qw4Var, Throwable th, Object obj) {
        a03 a03Var = this.e;
        try {
            qw4Var.a(th, obj, a03Var);
        } catch (Throwable th2) {
            pse.a(a03Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(daa daaVar, Throwable th) {
        a03 a03Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                daaVar.h(intVolatile, a03Var);
                return;
            } catch (Throwable th2) {
                pse.a(a03Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        cub.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof fw7)) {
                return false;
            }
            if ((objectVolatile instanceof cc1) || (objectVolatile instanceof daa)) {
                z = true;
            }
            ic1 ic1Var = new ic1(this, th, z);
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, ic1Var)) {
                    fw7 fw7Var = (fw7) objectVolatile;
                    if (fw7Var instanceof cc1) {
                        gc1Var.j((cc1) objectVolatile, th);
                    } else if (fw7Var instanceof daa) {
                        gc1Var.l((daa) objectVolatile, th);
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
        hs3 hs3Var = (hs3) unsafe.getObjectVolatile(this, j);
        if (hs3Var == null) {
            return;
        }
        hs3Var.dispose();
        unsafe.putObjectVolatile(this, j, ew7.a);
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
                    nz2 nz2Var = this.d;
                    if (!z && (nz2Var instanceof bs3)) {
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
                            bs3 bs3Var = (bs3) nz2Var;
                            d03 d03Var = bs3Var.d;
                            a03 context = bs3Var.e.getContext();
                            if (d03Var.e(context)) {
                                d03Var.d(context, this);
                                return;
                            }
                            v74 a = y3c.a();
                            if (a.c >= 4294967296L) {
                                kt ktVar = a.e;
                                if (ktVar == null) {
                                    ktVar = new kt();
                                    a.e = ktVar;
                                }
                                ktVar.addLast(this);
                                return;
                            }
                            a.h(true);
                            try {
                                mxe.a(this, nz2Var, true);
                                do {
                                } while (a.j());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    mxe.a(this, nz2Var, z);
                    return;
                }
                cub.b("Already resumed");
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = gc1Var;
        }
    }

    public Throwable p(t26 t26Var) {
        return t26Var.getCancellationException();
    }

    public final Object q() {
        f26 f26Var;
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
                    if (!(r instanceof hs2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (f26Var = (f26) this.e.get(nm5.c)) != null && !f26Var.isActive()) {
                            CancellationException cancellationException = f26Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((hs2) r).a;
                }
                cub.b("Already suspended");
                return null;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((hs3) unsafe.getObjectVolatile(gc1Var, h)) == null) {
                    gc1Var.t();
                }
                if (w) {
                    gc1Var.z();
                }
                return j03.a;
            }
            this = gc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            obj = new hs2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        hs3 t = t();
        if (t != null && !(r() instanceof fw7)) {
            t.dispose();
            cy.a.putObjectVolatile(this, h, ew7.a);
        }
    }

    public final hs3 t() {
        f26 f26Var = (f26) this.e.get(nm5.c);
        if (f26Var == null) {
            return null;
        }
        hs3 c = y4f.c(f26Var, true, new gj2(this));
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
        sb.append(bc3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof fw7) {
            str = "Active";
        } else if (r instanceof ic1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(bc3.a(this));
        return sb.toString();
    }

    public final void u(aw4 aw4Var) {
        v(new bc1(aw4Var, (byte) 1));
    }

    public final void v(defpackage.fw7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gc1.v(fw7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (cy.a.getObjectVolatile((bs3) this.d, bs3.n) != null) {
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
