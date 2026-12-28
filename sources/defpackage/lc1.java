package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class lc1 extends ps3 implements jc1, rz2, tlf {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final uy2 d;
    public final hz2 e;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public lc1(int i, uy2 uy2Var) {
        super(i);
        this.d = uy2Var;
        this.e = uy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(gv7 gv7Var, Object obj, int i, mx4 mx4Var) {
        hc1 hc1Var;
        if (obj instanceof ur2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (mx4Var == null && !(gv7Var instanceof hc1)) {
            return obj;
        }
        if (gv7Var instanceof hc1) {
            hc1Var = (hc1) gv7Var;
        } else {
            hc1Var = null;
        }
        return new sr2(obj, hc1Var, mx4Var, (CancellationException) null, 16);
    }

    public static void x(gv7 gv7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + gv7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, mx4 mx4Var) {
        B(obj, this.c, mx4Var);
    }

    public final void B(Object obj, int i, mx4 mx4Var) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof gv7) {
                Object D = D((gv7) objectVolatile, obj, i, mx4Var);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    lc1Var = this;
                    if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, D)) {
                        if (!lc1Var.w()) {
                            lc1Var.n();
                        }
                        lc1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = lc1Var;
                    }
                }
            } else {
                lc1 lc1Var2 = this;
                if (objectVolatile instanceof nc1) {
                    nc1 nc1Var = (nc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(nc1Var, nc1.c, 0, 1)) {
                        if (mx4Var != null) {
                            lc1Var2.k(mx4Var, nc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ua5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = lc1Var;
        }
    }

    public final void C(kz2 kz2Var) {
        ns3 ns3Var;
        kz2 kz2Var2;
        int i;
        uy2 uy2Var = this.d;
        if (uy2Var instanceof ns3) {
            ns3Var = (ns3) uy2Var;
        } else {
            ns3Var = null;
        }
        if (ns3Var != null) {
            kz2Var2 = ns3Var.d;
        } else {
            kz2Var2 = null;
        }
        if (kz2Var2 == kz2Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(j4f.a, i, null);
    }

    public final lv2 E(Object obj, mx4 mx4Var) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof gv7) {
                Object D = D((gv7) objectVolatile, obj, this.c, mx4Var);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    lc1Var = this;
                    if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, D)) {
                        boolean w = lc1Var.w();
                        lv2 lv2Var = r83.a;
                        if (!w) {
                            lc1Var.n();
                        }
                        return lv2Var;
                    } else if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = lc1Var;
                    }
                }
            } else {
                return null;
            }
            this = lc1Var;
        }
    }

    @Override
    public final void a(p7a p7aVar, int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                lc1 lc1Var = this;
                if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    lc1Var.v(p7aVar);
                    return;
                }
                this = lc1Var;
            } else {
                vce.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final lv2 b(Object obj, mx4 mx4Var) {
        return E(obj, mx4Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof gv7)) {
                if (!(objectVolatile instanceof ur2)) {
                    if (objectVolatile instanceof sr2) {
                        sr2 sr2Var = (sr2) objectVolatile;
                        if (sr2Var.e == null) {
                            sr2 a = sr2.a(sr2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = ny.a;
                                lc1 lc1Var2 = this;
                                if (unsafe2.compareAndSwapObject(lc1Var2, n, objectVolatile, a)) {
                                    hc1 hc1Var = sr2Var.b;
                                    if (hc1Var != null) {
                                        lc1Var2.j(hc1Var, cancellationException);
                                    }
                                    mx4 mx4Var = sr2Var.c;
                                    if (mx4Var != null) {
                                        lc1Var2.k(mx4Var, cancellationException, sr2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(lc1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    lc1Var = lc1Var2;
                                    break;
                                } else {
                                    this = lc1Var2;
                                }
                            }
                        } else {
                            vce.b("Must be called at most once");
                            return;
                        }
                    } else {
                        lc1 lc1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        sr2 sr2Var2 = new sr2(objectVolatile, (hc1) null, (mx4) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            sr2 sr2Var3 = sr2Var2;
                            Unsafe unsafe3 = ny.a;
                            lc1Var = lc1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(lc1Var, n, objectVolatile, sr2Var3);
                            sr2Var2 = sr2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(lc1Var, j) != objectVolatile) {
                                break;
                            }
                            lc1Var3 = lc1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = lc1Var;
                } else {
                    return;
                }
            } else {
                vce.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final uy2 d() {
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
        if (obj instanceof sr2) {
            return ((sr2) obj).a;
        }
        return obj;
    }

    @Override
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.d;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override
    public final hz2 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(hc1 hc1Var, Throwable th) {
        try {
            hc1Var.a(th);
        } catch (Throwable th2) {
            veh.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(mx4 mx4Var, Throwable th, Object obj) {
        hz2 hz2Var = this.e;
        try {
            mx4Var.a(th, obj, hz2Var);
        } catch (Throwable th2) {
            veh.a(hz2Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(p7a p7aVar, Throwable th) {
        hz2 hz2Var = this.e;
        int intVolatile = ny.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                p7aVar.h(intVolatile, hz2Var);
                return;
            } catch (Throwable th2) {
                veh.a(hz2Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        vce.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof gv7)) {
                return false;
            }
            if ((objectVolatile instanceof hc1) || (objectVolatile instanceof p7a)) {
                z = true;
            }
            nc1 nc1Var = new nc1(this, th, z);
            while (true) {
                Unsafe unsafe2 = ny.a;
                lc1Var = this;
                if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, nc1Var)) {
                    gv7 gv7Var = (gv7) objectVolatile;
                    if (gv7Var instanceof hc1) {
                        lc1Var.j((hc1) objectVolatile, th);
                    } else if (gv7Var instanceof p7a) {
                        lc1Var.l((p7a) objectVolatile, th);
                    }
                    if (!lc1Var.w()) {
                        lc1Var.n();
                    }
                    lc1Var.o(lc1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = lc1Var;
                }
            }
            this = lc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ny.a;
        long j = h;
        ts3 ts3Var = (ts3) unsafe.getObjectVolatile(this, j);
        if (ts3Var == null) {
            return;
        }
        ts3Var.dispose();
        unsafe.putObjectVolatile(this, j, fv7.a);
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
                    uy2 uy2Var = this.d;
                    if (!z && (uy2Var instanceof ns3)) {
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
                            ns3 ns3Var = (ns3) uy2Var;
                            kz2 kz2Var = ns3Var.d;
                            hz2 context = ns3Var.e.getContext();
                            if (kz2Var.e(context)) {
                                kz2Var.d(context, this);
                                return;
                            }
                            f84 a = eme.a();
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
                                vhh.a(this, uy2Var, true);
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
                    vhh.a(this, uy2Var, z);
                    return;
                }
                vce.b("Already resumed");
                return;
            }
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = lc1Var;
        }
    }

    public Throwable p(v26 v26Var) {
        return v26Var.getCancellationException();
    }

    public final Object q() {
        h26 h26Var;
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
                    if (!(r instanceof ur2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (h26Var = (h26) this.e.get(gn7.b)) != null && !h26Var.isActive()) {
                            CancellationException cancellationException = h26Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((ur2) r).a;
                }
                vce.b("Already suspended");
                return null;
            }
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((ts3) unsafe.getObjectVolatile(lc1Var, h)) == null) {
                    lc1Var.t();
                }
                if (w) {
                    lc1Var.z();
                }
                return qz2.a;
            }
            this = lc1Var;
        }
    }

    public final Object r() {
        return ny.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            obj = new ur2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        ts3 t = t();
        if (t != null && !(r() instanceof gv7)) {
            t.dispose();
            ny.a.putObjectVolatile(this, h, fv7.a);
        }
    }

    public final ts3 t() {
        h26 h26Var = (h26) this.e.get(gn7.b);
        if (h26Var == null) {
            return null;
        }
        ts3 c = tph.c(h26Var, true, new qi2(this));
        while (true) {
            Unsafe unsafe = ny.a;
            long j = h;
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapObject(lc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(lc1Var, j) != null) {
                break;
            }
            this = lc1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(lb3.b(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof gv7) {
            str = "Active";
        } else if (r instanceof nc1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(lb3.a(this));
        return sb.toString();
    }

    public final void u(ww4 ww4Var) {
        v(new gc1(ww4Var, (byte) 1));
    }

    public final void v(defpackage.gv7 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc1.v(gv7):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (ny.a.getObjectVolatile((ns3) this.d, ns3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc1.z():void");
    }
}
