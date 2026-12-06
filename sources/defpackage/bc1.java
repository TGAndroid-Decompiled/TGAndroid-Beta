package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class bc1 extends hr3 implements zb1, yz2, nwc {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final bz2 d;
    public final oz2 e;

    static {
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public bc1(int i, bz2 bz2Var) {
        super(i);
        this.d = bz2Var;
        this.e = bz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = j9.a;
    }

    public static Object D(ht7 ht7Var, Object obj, int i, qv4 qv4Var) {
        xb1 xb1Var;
        if (obj instanceof tr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (qv4Var == null && !(ht7Var instanceof xb1)) {
            return obj;
        }
        if (ht7Var instanceof xb1) {
            xb1Var = (xb1) ht7Var;
        } else {
            xb1Var = null;
        }
        return new rr2(obj, xb1Var, qv4Var, (CancellationException) null, 16);
    }

    public static void x(ht7 ht7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + ht7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, qv4 qv4Var) {
        B(obj, this.c, qv4Var);
    }

    public final void B(Object obj, int i, qv4 qv4Var) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof ht7) {
                Object D = D((ht7) objectVolatile, obj, i, qv4Var);
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    bc1Var = this;
                    if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, D)) {
                        if (!bc1Var.w()) {
                            bc1Var.n();
                        }
                        bc1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = bc1Var;
                    }
                }
            } else {
                bc1 bc1Var2 = this;
                if (objectVolatile instanceof dc1) {
                    dc1 dc1Var = (dc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(dc1Var, dc1.c, 0, 1)) {
                        if (qv4Var != null) {
                            bc1Var2.k(qv4Var, dc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ka5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = bc1Var;
        }
    }

    public final void C(rz2 rz2Var) {
        fr3 fr3Var;
        rz2 rz2Var2;
        int i;
        bz2 bz2Var = this.d;
        if (bz2Var instanceof fr3) {
            fr3Var = (fr3) bz2Var;
        } else {
            fr3Var = null;
        }
        if (fr3Var != null) {
            rz2Var2 = fr3Var.d;
        } else {
            rz2Var2 = null;
        }
        if (rz2Var2 == rz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(chc.a, i, null);
    }

    public final xu5 E(Object obj, qv4 qv4Var) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof ht7) {
                Object D = D((ht7) objectVolatile, obj, this.c, qv4Var);
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    bc1Var = this;
                    if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, D)) {
                        boolean w = bc1Var.w();
                        xu5 xu5Var = q73.a;
                        if (!w) {
                            bc1Var.n();
                        }
                        return xu5Var;
                    } else if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = bc1Var;
                    }
                }
            } else {
                return null;
            }
            this = bc1Var;
        }
    }

    @Override
    public final void a(k6a k6aVar, int i) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                bc1 bc1Var = this;
                if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    bc1Var.v(k6aVar);
                    return;
                }
                this = bc1Var;
            } else {
                fpb.c("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final xu5 b(Object obj, qv4 qv4Var) {
        return E(obj, qv4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ht7)) {
                if (!(objectVolatile instanceof tr2)) {
                    if (objectVolatile instanceof rr2) {
                        rr2 rr2Var = (rr2) objectVolatile;
                        if (rr2Var.e == null) {
                            rr2 a = rr2.a(rr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = wx.a;
                                bc1 bc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(bc1Var2, n, objectVolatile, a)) {
                                    xb1 xb1Var = rr2Var.b;
                                    if (xb1Var != null) {
                                        bc1Var2.j(xb1Var, cancellationException);
                                    }
                                    qv4 qv4Var = rr2Var.c;
                                    if (qv4Var != null) {
                                        bc1Var2.k(qv4Var, cancellationException, rr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(bc1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    bc1Var = bc1Var2;
                                    break;
                                } else {
                                    this = bc1Var2;
                                }
                            }
                        } else {
                            fpb.c("Must be called at most once");
                            return;
                        }
                    } else {
                        bc1 bc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        rr2 rr2Var2 = new rr2(objectVolatile, (xb1) null, (qv4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            rr2 rr2Var3 = rr2Var2;
                            Unsafe unsafe3 = wx.a;
                            bc1Var = bc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(bc1Var, n, objectVolatile, rr2Var3);
                            rr2Var2 = rr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(bc1Var, j) != objectVolatile) {
                                break;
                            }
                            bc1Var3 = bc1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = bc1Var;
                } else {
                    return;
                }
            } else {
                fpb.c("Not completed");
                return;
            }
        }
    }

    @Override
    public final bz2 d() {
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
        if (obj instanceof rr2) {
            return ((rr2) obj).a;
        }
        return obj;
    }

    @Override
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.d;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override
    public final oz2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(xb1 xb1Var, Throwable th) {
        try {
            xb1Var.a(th);
        } catch (Throwable th2) {
            ume.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(qv4 qv4Var, Throwable th, Object obj) {
        oz2 oz2Var = this.e;
        try {
            qv4Var.a(th, obj, oz2Var);
        } catch (Throwable th2) {
            ume.a(oz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(k6a k6aVar, Throwable th) {
        oz2 oz2Var = this.e;
        int intVolatile = wx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                k6aVar.h(intVolatile, oz2Var);
                return;
            } catch (Throwable th2) {
                ume.a(oz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        fpb.c("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof ht7)) {
                return false;
            }
            if ((objectVolatile instanceof xb1) || (objectVolatile instanceof k6a)) {
                z = true;
            }
            dc1 dc1Var = new dc1(this, th, z);
            while (true) {
                Unsafe unsafe2 = wx.a;
                bc1Var = this;
                if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, dc1Var)) {
                    ht7 ht7Var = (ht7) objectVolatile;
                    if (ht7Var instanceof xb1) {
                        bc1Var.j((xb1) objectVolatile, th);
                    } else if (ht7Var instanceof k6a) {
                        bc1Var.l((k6a) objectVolatile, th);
                    }
                    if (!bc1Var.w()) {
                        bc1Var.n();
                    }
                    bc1Var.o(bc1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = bc1Var;
                }
            }
            this = bc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = wx.a;
        long j = h;
        lr3 lr3Var = (lr3) unsafe.getObjectVolatile(this, j);
        if (lr3Var == null) {
            return;
        }
        lr3Var.dispose();
        unsafe.putObjectVolatile(this, j, gt7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = wx.a;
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
                    bz2 bz2Var = this.d;
                    if (!z && (bz2Var instanceof fr3)) {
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
                            fr3 fr3Var = (fr3) bz2Var;
                            rz2 rz2Var = fr3Var.d;
                            oz2 context = fr3Var.e.getContext();
                            if (rz2Var.d(context)) {
                                rz2Var.c(context, this);
                                return;
                            }
                            e74 a = xyb.a();
                            if (a.c >= 4294967296L) {
                                ct ctVar = a.e;
                                if (ctVar == null) {
                                    ctVar = new ct();
                                    a.e = ctVar;
                                }
                                ctVar.addLast(this);
                                return;
                            }
                            a.g(true);
                            try {
                                nre.a(this, bz2Var, true);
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
                    nre.a(this, bz2Var, z);
                    return;
                }
                fpb.c("Already resumed");
                return;
            }
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = bc1Var;
        }
    }

    public Throwable p(f06 f06Var) {
        return f06Var.getCancellationException();
    }

    public final Object q() {
        rz5 rz5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof tr2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (rz5Var = (rz5) this.e.get(zj5.c)) != null && !rz5Var.isActive()) {
                            CancellationException cancellationException = rz5Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((tr2) r).a;
                }
                fpb.c("Already suspended");
                return null;
            }
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((lr3) unsafe.getObjectVolatile(bc1Var, h)) == null) {
                    bc1Var.t();
                }
                if (w) {
                    bc1Var.z();
                }
                return xz2.a;
            }
            this = bc1Var;
        }
    }

    public final Object r() {
        return wx.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            obj = new tr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        lr3 t = t();
        if (t != null && !(r() instanceof ht7)) {
            t.dispose();
            wx.a.putObjectVolatile(this, h, gt7.a);
        }
    }

    public final lr3 t() {
        rz5 rz5Var = (rz5) this.e.get(zj5.c);
        if (rz5Var == null) {
            return null;
        }
        lr3 c = xye.c(rz5Var, true, new qi2(this));
        while (true) {
            Unsafe unsafe = wx.a;
            long j = h;
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapObject(bc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(bc1Var, j) != null) {
                break;
            }
            this = bc1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(pb3.d(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof ht7) {
            str = "Active";
        } else if (r instanceof dc1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(pb3.a(this));
        return sb.toString();
    }

    public final void u(av4 av4Var) {
        v(new wb1(av4Var, (byte) 1));
    }

    public final void v(defpackage.ht7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc1.v(ht7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (wx.a.getObjectVolatile((fr3) this.d, fr3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc1.z():void");
    }
}
