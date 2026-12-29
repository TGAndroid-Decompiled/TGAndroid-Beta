package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class mc1 extends qs3 implements kc1, tz2, npf {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final wy2 d;
    public final jz2 e;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public mc1(int i, wy2 wy2Var) {
        super(i);
        this.d = wy2Var;
        this.e = wy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(mw7 mw7Var, Object obj, int i, nx4 nx4Var) {
        ic1 ic1Var;
        if (obj instanceof vr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (nx4Var == null && !(mw7Var instanceof ic1)) {
            return obj;
        }
        if (mw7Var instanceof ic1) {
            ic1Var = (ic1) mw7Var;
        } else {
            ic1Var = null;
        }
        return new tr2(obj, ic1Var, nx4Var, (CancellationException) null, 16);
    }

    public static void x(mw7 mw7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mw7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, nx4 nx4Var) {
        B(obj, this.c, nx4Var);
    }

    public final void B(Object obj, int i, nx4 nx4Var) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mw7) {
                Object D = D((mw7) objectVolatile, obj, i, nx4Var);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    mc1Var = this;
                    if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, D)) {
                        if (!mc1Var.w()) {
                            mc1Var.n();
                        }
                        mc1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = mc1Var;
                    }
                }
            } else {
                mc1 mc1Var2 = this;
                if (objectVolatile instanceof oc1) {
                    oc1 oc1Var = (oc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(oc1Var, oc1.c, 0, 1)) {
                        if (nx4Var != null) {
                            mc1Var2.k(nx4Var, oc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                wa5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = mc1Var;
        }
    }

    public final void C(mz2 mz2Var) {
        os3 os3Var;
        mz2 mz2Var2;
        int i;
        wy2 wy2Var = this.d;
        if (wy2Var instanceof os3) {
            os3Var = (os3) wy2Var;
        } else {
            os3Var = null;
        }
        if (os3Var != null) {
            mz2Var2 = os3Var.d;
        } else {
            mz2Var2 = null;
        }
        if (mz2Var2 == mz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(a8f.a, i, null);
    }

    public final mv2 E(Object obj, nx4 nx4Var) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mw7) {
                Object D = D((mw7) objectVolatile, obj, this.c, nx4Var);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    mc1Var = this;
                    if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, D)) {
                        boolean w = mc1Var.w();
                        mv2 mv2Var = s83.a;
                        if (!w) {
                            mc1Var.n();
                        }
                        return mv2Var;
                    } else if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = mc1Var;
                    }
                }
            } else {
                return null;
            }
            this = mc1Var;
        }
    }

    @Override
    public final void a(k9a k9aVar, int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                mc1 mc1Var = this;
                if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    mc1Var.v(k9aVar);
                    return;
                }
                this = mc1Var;
            } else {
                rfe.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final mv2 b(Object obj, nx4 nx4Var) {
        return E(obj, nx4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw7)) {
                if (!(objectVolatile instanceof vr2)) {
                    if (objectVolatile instanceof tr2) {
                        tr2 tr2Var = (tr2) objectVolatile;
                        if (tr2Var.e == null) {
                            tr2 a = tr2.a(tr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ny.a;
                                mc1 mc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(mc1Var2, n, objectVolatile, a)) {
                                    ic1 ic1Var = tr2Var.b;
                                    if (ic1Var != null) {
                                        mc1Var2.j(ic1Var, cancellationException);
                                    }
                                    nx4 nx4Var = tr2Var.c;
                                    if (nx4Var != null) {
                                        mc1Var2.k(nx4Var, cancellationException, tr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(mc1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    mc1Var = mc1Var2;
                                    break;
                                } else {
                                    this = mc1Var2;
                                }
                            }
                        } else {
                            rfe.b("Must be called at most once");
                            return;
                        }
                    } else {
                        mc1 mc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        tr2 tr2Var2 = new tr2(objectVolatile, (ic1) null, (nx4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            tr2 tr2Var3 = tr2Var2;
                            Unsafe unsafe3 = ny.a;
                            mc1Var = mc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(mc1Var, n, objectVolatile, tr2Var3);
                            tr2Var2 = tr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(mc1Var, j) != objectVolatile) {
                                break;
                            }
                            mc1Var3 = mc1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = mc1Var;
                } else {
                    return;
                }
            } else {
                rfe.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final wy2 d() {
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
        if (obj instanceof tr2) {
            return ((tr2) obj).a;
        }
        return obj;
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.d;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override
    public final jz2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(ic1 ic1Var, Throwable th) {
        try {
            ic1Var.a(th);
        } catch (Throwable th2) {
            iih.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(nx4 nx4Var, Throwable th, Object obj) {
        jz2 jz2Var = this.e;
        try {
            nx4Var.a(th, obj, jz2Var);
        } catch (Throwable th2) {
            iih.a(jz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(k9a k9aVar, Throwable th) {
        jz2 jz2Var = this.e;
        int intVolatile = ny.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                k9aVar.h(intVolatile, jz2Var);
                return;
            } catch (Throwable th2) {
                iih.a(jz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        rfe.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof mw7)) {
                return false;
            }
            if ((objectVolatile instanceof ic1) || (objectVolatile instanceof k9a)) {
                z = true;
            }
            oc1 oc1Var = new oc1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ny.a;
                mc1Var = this;
                if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, oc1Var)) {
                    mw7 mw7Var = (mw7) objectVolatile;
                    if (mw7Var instanceof ic1) {
                        mc1Var.j((ic1) objectVolatile, th);
                    } else if (mw7Var instanceof k9a) {
                        mc1Var.l((k9a) objectVolatile, th);
                    }
                    if (!mc1Var.w()) {
                        mc1Var.n();
                    }
                    mc1Var.o(mc1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = mc1Var;
                }
            }
            this = mc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ny.a;
        long j = h;
        us3 us3Var = (us3) unsafe.getObjectVolatile(this, j);
        if (us3Var == null) {
            return;
        }
        us3Var.dispose();
        unsafe.putObjectVolatile(this, j, lw7.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = ny.a;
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
                    wy2 wy2Var = this.d;
                    if (!z && (wy2Var instanceof os3)) {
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
                            os3 os3Var = (os3) wy2Var;
                            mz2 mz2Var = os3Var.d;
                            jz2 context = os3Var.e.getContext();
                            if (mz2Var.e(context)) {
                                mz2Var.d(context, this);
                                return;
                            }
                            g84 a = cpe.a();
                            if (a.c >= 4294967296L) {
                                vt vtVar = a.e;
                                if (vtVar == null) {
                                    vtVar = new vt();
                                    a.e = vtVar;
                                }
                                vtVar.addLast(this);
                                return;
                            }
                            a.j(true);
                            try {
                                olh.a(this, wy2Var, true);
                                do {
                                } while (a.m());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    olh.a(this, wy2Var, z);
                    return;
                }
                rfe.b("Already resumed");
                return;
            }
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = mc1Var;
        }
    }

    public Throwable p(w26 w26Var) {
        return w26Var.getCancellationException();
    }

    public final Object q() {
        i26 i26Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof vr2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (i26Var = (i26) this.e.get(lo7.b)) != null && !i26Var.isActive()) {
                            CancellationException cancellationException = i26Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((vr2) r).a;
                }
                rfe.b("Already suspended");
                return null;
            }
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((us3) unsafe.getObjectVolatile(mc1Var, h)) == null) {
                    mc1Var.t();
                }
                if (w) {
                    mc1Var.z();
                }
                return sz2.a;
            }
            this = mc1Var;
        }
    }

    public final Object r() {
        return ny.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = co9.a(obj);
        if (a != null) {
            obj = new vr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        us3 t = t();
        if (t != null && !(r() instanceof mw7)) {
            t.dispose();
            ny.a.putObjectVolatile(this, h, lw7.a);
        }
    }

    public final us3 t() {
        i26 i26Var = (i26) this.e.get(lo7.b);
        if (i26Var == null) {
            return null;
        }
        us3 c = mth.c(i26Var, true, new ri2(this));
        while (true) {
            Unsafe unsafe = ny.a;
            long j = h;
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapObject(mc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(mc1Var, j) != null) {
                break;
            }
            this = mc1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(mb3.b(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof mw7) {
            str = "Active";
        } else if (r instanceof oc1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(mb3.a(this));
        return sb.toString();
    }

    public final void u(xw4 xw4Var) {
        v(new hc1(xw4Var, (byte) 1));
    }

    public final void v(defpackage.mw7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc1.v(mw7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ny.a.getObjectVolatile((os3) this.d, os3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc1.z():void");
    }
}
