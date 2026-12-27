package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public class td1 extends qv3 implements rd1, m23, gve {
    public static final long f;
    public static final long h;
    public static final long n;
    private volatile int _decisionAndIndex$volatile;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;
    public final p13 d;
    public final c23 e;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(td1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(td1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(td1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public td1(int i, p13 p13Var) {
        super(i);
        this.d = p13Var;
        this.e = p13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(l28 l28Var, Object obj, int i, m15 m15Var) {
        pd1 pd1Var;
        if (obj instanceof ju2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (m15Var == null && !(l28Var instanceof pd1)) {
            return obj;
        }
        if (l28Var instanceof pd1) {
            pd1Var = (pd1) l28Var;
        } else {
            pd1Var = null;
        }
        return new hu2(obj, pd1Var, m15Var, (CancellationException) null, 16);
    }

    public static void x(l28 l28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + l28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, m15 m15Var) {
        B(obj, this.c, m15Var);
    }

    public final void B(Object obj, int i, m15 m15Var) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof l28) {
                Object D = D((l28) objectVolatile, obj, i, m15Var);
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    td1Var = this;
                    if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, D)) {
                        if (!td1Var.w()) {
                            td1Var.n();
                        }
                        td1Var.o(i);
                        return;
                    } else if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = td1Var;
                    }
                }
            } else {
                td1 td1Var2 = this;
                if (objectVolatile instanceof vd1) {
                    vd1 vd1Var = (vd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(vd1Var, vd1.c, 0, 1)) {
                        if (m15Var != null) {
                            td1Var2.k(m15Var, vd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ye5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            this = td1Var;
        }
    }

    public final void C(f23 f23Var) {
        ov3 ov3Var;
        f23 f23Var2;
        int i;
        p13 p13Var = this.d;
        if (p13Var instanceof ov3) {
            ov3Var = (ov3) p13Var;
        } else {
            ov3Var = null;
        }
        if (ov3Var != null) {
            f23Var2 = ov3Var.d;
        } else {
            f23Var2 = null;
        }
        if (f23Var2 == f23Var) {
            i = 4;
        } else {
            i = this.c;
        }
        B(rde.a, i, null);
    }

    public final dy2 E(Object obj, m15 m15Var) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof l28) {
                Object D = D((l28) objectVolatile, obj, this.c, m15Var);
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    td1Var = this;
                    if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, D)) {
                        boolean w = td1Var.w();
                        dy2 dy2Var = ob3.a;
                        if (!w) {
                            td1Var.n();
                        }
                        return dy2Var;
                    } else if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = td1Var;
                    }
                }
            } else {
                return null;
            }
            this = td1Var;
        }
    }

    @Override
    public final void a(jha jhaVar, int i) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) == 536870911) {
                td1 td1Var = this;
                if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                    td1Var.v(jhaVar);
                    return;
                }
                this = td1Var;
            } else {
                dld.b("invokeOnCancellation should be called at most once");
                return;
            }
        }
    }

    @Override
    public final dy2 b(Object obj, m15 m15Var) {
        return E(obj, m15Var);
    }

    @Override
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof l28)) {
                if (!(objectVolatile instanceof ju2)) {
                    if (objectVolatile instanceof hu2) {
                        hu2 hu2Var = (hu2) objectVolatile;
                        if (hu2Var.e == null) {
                            hu2 a = hu2.a(hu2Var, null, cancellationException, 15);
                            while (true) {
                                Unsafe unsafe2 = cz.a;
                                td1 td1Var2 = this;
                                if (unsafe2.compareAndSwapObject(td1Var2, n, objectVolatile, a)) {
                                    pd1 pd1Var = hu2Var.b;
                                    if (pd1Var != null) {
                                        td1Var2.j(pd1Var, cancellationException);
                                    }
                                    m15 m15Var = hu2Var.c;
                                    if (m15Var != null) {
                                        td1Var2.k(m15Var, cancellationException, hu2Var.a);
                                        return;
                                    }
                                    return;
                                } else if (unsafe2.getObjectVolatile(td1Var2, j) != objectVolatile) {
                                    cancellationException2 = cancellationException;
                                    td1Var = td1Var2;
                                    break;
                                } else {
                                    this = td1Var2;
                                }
                            }
                        } else {
                            dld.b("Must be called at most once");
                            return;
                        }
                    } else {
                        td1 td1Var3 = this;
                        CancellationException cancellationException3 = cancellationException;
                        hu2 hu2Var2 = new hu2(objectVolatile, (pd1) null, (m15) null, cancellationException3, 14);
                        cancellationException2 = cancellationException3;
                        while (true) {
                            hu2 hu2Var3 = hu2Var2;
                            Unsafe unsafe3 = cz.a;
                            td1Var = td1Var3;
                            boolean compareAndSwapObject = unsafe3.compareAndSwapObject(td1Var, n, objectVolatile, hu2Var3);
                            hu2Var2 = hu2Var3;
                            if (compareAndSwapObject) {
                                return;
                            }
                            if (unsafe3.getObjectVolatile(td1Var, j) != objectVolatile) {
                                break;
                            }
                            td1Var3 = td1Var;
                        }
                    }
                    cancellationException = cancellationException2;
                    this = td1Var;
                } else {
                    return;
                }
            } else {
                dld.b("Not completed");
                return;
            }
        }
    }

    @Override
    public final p13 d() {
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
        if (obj instanceof hu2) {
            return ((hu2) obj).a;
        }
        return obj;
    }

    @Override
    public final m23 getCallerFrame() {
        p13 p13Var = this.d;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override
    public final c23 getContext() {
        return this.e;
    }

    @Override
    public final Object i() {
        return r();
    }

    public final void j(pd1 pd1Var, Throwable th) {
        try {
            pd1Var.a(th);
        } catch (Throwable th2) {
            bng.a(this.e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(m15 m15Var, Throwable th, Object obj) {
        c23 c23Var = this.e;
        try {
            m15Var.a(th, obj, c23Var);
        } catch (Throwable th2) {
            bng.a(c23Var, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(jha jhaVar, Throwable th) {
        c23 c23Var = this.e;
        int intVolatile = cz.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile != 536870911) {
            try {
                jhaVar.h(intVolatile, c23Var);
                return;
            } catch (Throwable th2) {
                bng.a(c23Var, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        dld.b("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean m(Throwable th) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            boolean z = false;
            if (!(objectVolatile instanceof l28)) {
                return false;
            }
            if ((objectVolatile instanceof pd1) || (objectVolatile instanceof jha)) {
                z = true;
            }
            vd1 vd1Var = new vd1(this, th, z);
            while (true) {
                Unsafe unsafe2 = cz.a;
                td1Var = this;
                if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, vd1Var)) {
                    l28 l28Var = (l28) objectVolatile;
                    if (l28Var instanceof pd1) {
                        td1Var.j((pd1) objectVolatile, th);
                    } else if (l28Var instanceof jha) {
                        td1Var.l((jha) objectVolatile, th);
                    }
                    if (!td1Var.w()) {
                        td1Var.n();
                    }
                    td1Var.o(td1Var.c);
                    return true;
                } else if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = td1Var;
                }
            }
            this = td1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cz.a;
        long j = h;
        uv3 uv3Var = (uv3) unsafe.getObjectVolatile(this, j);
        if (uv3Var == null) {
            return;
        }
        uv3Var.dispose();
        unsafe.putObjectVolatile(this, j, k28.a);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        while (true) {
            Unsafe unsafe = cz.a;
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
                    p13 p13Var = this.d;
                    if (!z && (p13Var instanceof ov3)) {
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
                            ov3 ov3Var = (ov3) p13Var;
                            f23 f23Var = ov3Var.d;
                            c23 context = ov3Var.e.getContext();
                            if (f23Var.e(context)) {
                                f23Var.d(context, this);
                                return;
                            }
                            ub4 a = zud.a();
                            if (a.c >= 4294967296L) {
                                ju juVar = a.e;
                                if (juVar == null) {
                                    juVar = new ju();
                                    a.e = juVar;
                                }
                                juVar.addLast(this);
                                return;
                            }
                            a.j(true);
                            try {
                                yqg.a(this, p13Var, true);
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
                    yqg.a(this, p13Var, z);
                    return;
                }
                dld.b("Already resumed");
                return;
            }
            td1 td1Var = this;
            if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            }
            this = td1Var;
        }
    }

    public Throwable p(n86 n86Var) {
        return n86Var.getCancellationException();
    }

    public final Object q() {
        z76 z76Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i == 2) {
                    if (w) {
                        this.z();
                    }
                    Object r = this.r();
                    if (!(r instanceof ju2)) {
                        int i2 = this.c;
                        if ((i2 == 1 || i2 == 2) && (z76Var = (z76) this.e.get(ju7.b)) != null && !z76Var.isActive()) {
                            CancellationException cancellationException = z76Var.getCancellationException();
                            this.c(cancellationException);
                            throw cancellationException;
                        }
                        return this.g(r);
                    }
                    throw ((ju2) r).a;
                }
                dld.b("Already suspended");
                return null;
            }
            td1 td1Var = this;
            if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((uv3) unsafe.getObjectVolatile(td1Var, h)) == null) {
                    td1Var.t();
                }
                if (w) {
                    td1Var.z();
                }
                return l23.a;
            }
            this = td1Var;
        }
    }

    public final Object r() {
        return cz.a.getObjectVolatile(this, n);
    }

    @Override
    public final void resumeWith(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            obj = new ju2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        uv3 t = t();
        if (t != null && !(r() instanceof l28)) {
            t.dispose();
            cz.a.putObjectVolatile(this, h, k28.a);
        }
    }

    public final uv3 t() {
        z76 z76Var = (z76) this.e.get(ju7.b);
        if (z76Var == null) {
            return null;
        }
        uv3 c = xyg.c(z76Var, true, new dl2(this));
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            td1 td1Var = this;
            if (unsafe.compareAndSwapObject(td1Var, j, (Object) null, c) || unsafe.getObjectVolatile(td1Var, j) != null) {
                break;
            }
            this = td1Var;
        }
        return c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ie3.b(this.d));
        sb.append("){");
        Object r = r();
        if (r instanceof l28) {
            str = "Active";
        } else if (r instanceof vd1) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(ie3.a(this));
        return sb.toString();
    }

    public final void u(w05 w05Var) {
        v(new od1(w05Var, (byte) 1));
    }

    public final void v(defpackage.l28 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td1.v(l28):void");
    }

    public final boolean w() {
        if (this.c == 2) {
            if (cz.a.getObjectVolatile((ov3) this.d, ov3.n) != null) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td1.z():void");
    }
}
