package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class d26 implements p16, kj2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(d26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(d26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public d26(boolean z) {
        o54 o54Var;
        if (z) {
            o54Var = upd.g;
        } else {
            o54Var = upd.f;
        }
        this._state$volatile = o54Var;
    }

    public static ij2 E(mk6 mk6Var) {
        while (mk6Var.i()) {
            mk6Var = mk6Var.h();
        }
        while (true) {
            mk6Var = mk6Var.g();
            if (!mk6Var.i()) {
                if (mk6Var instanceof ij2) {
                    return (ij2) mk6Var;
                }
                if (mk6Var instanceof uu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof w16) {
            w16 w16Var = (w16) obj;
            if (w16Var.d()) {
                return "Cancelling";
            }
            if (w16Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof ov5) {
            if (((ov5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof js2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(d26 d26Var, Throwable th) {
        CancellationException cancellationException;
        d26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new q16(d26Var.l(), th, d26Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof zl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == upd.a) {
                return false;
            }
            if (N == upd.b) {
                return true;
            }
        } while (N == upd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        js2 js2Var;
        do {
            N = N(v(), obj);
            if (N == upd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof js2) {
                    js2Var = (js2) obj;
                } else {
                    js2Var = null;
                }
                if (js2Var != null) {
                    th = js2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == upd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(uu7 uu7Var, Throwable th) {
        uu7Var.c(new ud6(4), 4);
        Object f = uu7Var.f();
        f.getClass();
        mk6 mk6Var = (mk6) f;
        ?? r1 = 0;
        while (!mk6Var.equals(uu7Var)) {
            if ((mk6Var instanceof t16) && ((t16) mk6Var).k()) {
                try {
                    ((t16) mk6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        kve.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + mk6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            mk6Var = mk6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(o54 o54Var) {
        nv5 nv5Var;
        ?? mk6Var = new mk6();
        if (o54Var.a) {
            nv5Var = mk6Var;
        } else {
            nv5Var = new nv5(mk6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            d26 d26Var = this;
            o54 o54Var2 = o54Var;
            if (unsafe.compareAndSwapObject(d26Var, j, o54Var2, nv5Var) || unsafe.getObjectVolatile(d26Var, j) != o54Var2) {
                return;
            }
            this = d26Var;
            o54Var = o54Var2;
        }
    }

    public final void J(t16 t16Var) {
        t16 t16Var2;
        d26 d26Var;
        mk6 mk6Var = new mk6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(mk6Var, mk6.b, t16Var);
        long j = mk6.a;
        unsafe.putObjectVolatile(mk6Var, j, t16Var);
        loop0: while (true) {
            if (t16Var.f() != t16Var) {
                t16Var2 = t16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                t16Var2 = t16Var;
                if (unsafe2.compareAndSwapObject(t16Var2, mk6.a, t16Var, mk6Var)) {
                    mk6Var.e(t16Var2);
                    break loop0;
                }
                d26Var = this;
                t16Var = t16Var2;
                if (unsafe2.getObjectVolatile(t16Var2, j) != t16Var2) {
                    break;
                }
                this = d26Var;
            }
            this = d26Var;
        }
        mk6 g = t16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            d26 d26Var2 = this;
            if (unsafe3.compareAndSwapObject(d26Var2, j2, t16Var2, g) || unsafe3.getObjectVolatile(d26Var2, j2) != t16Var2) {
                return;
            }
            this = d26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof o54;
        long j = b;
        if (z) {
            if (((o54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                d26 d26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(d26Var, b, obj2, upd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(d26Var, j) == obj2) {
                    this = d26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            d26 d26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof nv5) {
                uu7 uu7Var = ((nv5) obj3).a;
                do {
                    d26 d26Var3 = d26Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(d26Var3, b, obj4, uu7Var);
                    d26Var2 = d26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(d26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        pv5 pv5Var;
        w16 w16Var;
        js2 js2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ov5)) {
            return upd.a;
        }
        if (((obj instanceof o54) || (obj instanceof t16)) && !(obj instanceof ij2) && !(obj2 instanceof js2)) {
            ov5 ov5Var = (ov5) obj;
            if (obj2 instanceof ov5) {
                pv5Var = new pv5((ov5) obj2);
            } else {
                pv5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                d26 d26Var = this;
                if (unsafe2.compareAndSwapObject(d26Var, j2, ov5Var, pv5Var)) {
                    d26Var.G(obj2);
                    d26Var.n(ov5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(d26Var, j2) != ov5Var) {
                    return upd.c;
                } else {
                    this = d26Var;
                }
            }
        } else {
            d26 d26Var2 = this;
            ov5 ov5Var2 = (ov5) obj;
            uu7 u = d26Var2.u(ov5Var2);
            if (u == null) {
                return upd.c;
            }
            Throwable th = null;
            if (ov5Var2 instanceof w16) {
                w16Var = (w16) ov5Var2;
            } else {
                w16Var = null;
            }
            if (w16Var == null) {
                w16Var = new w16(u, null);
            }
            w16 w16Var2 = w16Var;
            synchronized (w16Var2) {
                if (w16Var2.e()) {
                    return upd.a;
                }
                cy.a.putIntVolatile(w16Var2, w16.c, 1);
                if (w16Var2 != ov5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        d26 d26Var3 = d26Var2;
                        d26Var2 = d26Var3;
                        if (!unsafe.compareAndSwapObject(d26Var3, j, ov5Var2, w16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(d26Var2, j) == ov5Var2);
                    return upd.c;
                }
                boolean d = w16Var2.d();
                if (obj2 instanceof js2) {
                    js2Var = (js2) obj2;
                } else {
                    js2Var = null;
                }
                if (js2Var != null) {
                    w16Var2.a(js2Var.a);
                }
                Throwable c2 = w16Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    d26Var2.F(u, th);
                }
                ij2 E = E(u);
                if (E != null && d26Var2.O(w16Var2, E, obj2)) {
                    return upd.b;
                }
                u.c(new ud6(2), 2);
                ij2 E2 = E(u);
                if (E2 != null && d26Var2.O(w16Var2, E2, obj2)) {
                    return upd.b;
                }
                return d26Var2.p(w16Var2, obj2);
            }
        }
    }

    public final boolean O(w16 w16Var, ij2 ij2Var, Object obj) {
        while (i1f.c(ij2Var.e, false, new v16(this, w16Var, ij2Var, obj)) == vu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final hj2 attachChild(kj2 kj2Var) {
        d26 d26Var;
        js2 js2Var;
        js2 js2Var2;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof o54) {
                o54 o54Var = (o54) v;
                if (o54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        d26Var = this;
                        if (unsafe.compareAndSwapObject(d26Var, j, v, ij2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(d26Var, j) == v) {
                            this = d26Var;
                        }
                    }
                } else {
                    d26Var = this;
                    d26Var.I(o54Var);
                }
                this = d26Var;
            } else {
                d26Var = this;
                boolean z = v instanceof ov5;
                vu7 vu7Var = vu7.a;
                Throwable th = null;
                if (z) {
                    uu7 b2 = ((ov5) v).b();
                    if (b2 == null) {
                        d26Var.J((t16) v);
                        this = d26Var;
                    } else if (!b2.c(ij2Var, 7)) {
                        boolean c2 = b2.c(ij2Var, 3);
                        Object v2 = d26Var.v();
                        if (v2 instanceof w16) {
                            th = ((w16) v2).c();
                        } else {
                            if (v2 instanceof js2) {
                                js2Var2 = (js2) v2;
                            } else {
                                js2Var2 = null;
                            }
                            if (js2Var2 != null) {
                                th = js2Var2.a;
                            }
                        }
                        ij2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return vu7Var;
                    }
                } else {
                    Object v3 = d26Var.v();
                    if (v3 instanceof js2) {
                        js2Var = (js2) v3;
                    } else {
                        js2Var = null;
                    }
                    if (js2Var != null) {
                        th = js2Var.a;
                    }
                    ij2Var.l(th);
                    return vu7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(qz2 qz2Var) {
        return h(qz2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, ew4 ew4Var) {
        return ew4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return noe.a(this, c03Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof w16) {
            Throwable c2 = ((w16) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new q16(concat, c2, this);
                }
                return cancellationException;
            }
            e95.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof ov5)) {
            if (v instanceof js2) {
                return M(this, ((js2) v).a);
            }
            return new q16(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            e95.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final cha getChildren() {
        return new iha(new z16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        js2 js2Var;
        Object v = v();
        if (!(v instanceof ov5)) {
            if (v instanceof js2) {
                js2Var = (js2) v;
            } else {
                js2Var = null;
            }
            if (js2Var == null) {
                return null;
            }
            return js2Var.a;
        }
        irb.b("This job has not completed yet");
        return null;
    }

    @Override
    public final c03 getKey() {
        return xl5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ov5)) {
                if (!(v instanceof js2)) {
                    return upd.a(v);
                }
                throw ((js2) v).a;
            }
        } while (K(v) < 0);
        u16 u16Var = new u16(t0f.a(qz2Var), this);
        u16Var.s();
        u16Var.v(new ec1(i1f.c(this, true, new fn9(u16Var)), (byte) 2));
        return u16Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d26.i(java.lang.Object):boolean");
    }

    @Override
    public final bs3 invokeOnCompletion(boolean z, boolean z2, qv4 qv4Var) {
        t16 xz5Var;
        if (z) {
            xz5Var = new wz5(qv4Var);
        } else {
            xz5Var = new xz5(qv4Var);
        }
        return z(z2, xz5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof ov5) && ((ov5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof js2)) {
            if (!(v instanceof w16) || !((w16) v).d()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void j(CancellationException cancellationException) {
        i(cancellationException);
    }

    @Override
    public final Object join(qz2 qz2Var) {
        Object v;
        fjc fjcVar;
        do {
            v = v();
            boolean z = v instanceof ov5;
            fjcVar = fjc.a;
            if (!z) {
                i1f.a(qz2Var.getContext());
                return fjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, t0f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(i1f.c(this, true, new gn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = fjcVar;
        }
        if (q == m03Var) {
            return q;
        }
        return fjcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
            if (hj2Var != null && hj2Var != vu7.a) {
                if (!hj2Var.a(th) && !z) {
                    return false;
                }
                return true;
            }
            return z;
        }
        return true;
    }

    public String l() {
        return "Job was cancelled";
    }

    public boolean m(Throwable th) {
        if (!(th instanceof CancellationException)) {
            if (i(th) && s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return noe.b(this, c03Var);
    }

    public final void n(ov5 ov5Var, Object obj) {
        js2 js2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile((Object) this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, vu7.a);
        }
        ?? r1 = 0;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var != null) {
            th = js2Var.a;
        } else {
            th = null;
        }
        if (ov5Var instanceof t16) {
            try {
                ((t16) ov5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + ov5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        uu7 b2 = ov5Var.b();
        if (b2 != null) {
            b2.c(new ud6(1), 1);
            Object f = b2.f();
            f.getClass();
            mk6 mk6Var = (mk6) f;
            while (!mk6Var.equals(b2)) {
                if (mk6Var instanceof t16) {
                    try {
                        ((t16) mk6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            kve.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + mk6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                mk6Var = mk6Var.g();
                r1 = r1;
            }
            if (r1 != 0) {
                x(r1);
            }
        }
    }

    public final Throwable o(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        d26 d26Var = (d26) obj;
        Object v = d26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof w16) {
            th = ((w16) v).c();
        } else if (v instanceof js2) {
            th = ((js2) v).a;
        } else if (!(v instanceof ov5)) {
            th = null;
        } else {
            e95.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new q16("Parent job is ".concat(L(v)), th, d26Var);
        }
        return cancellationException;
    }

    public final Object p(w16 w16Var, Object obj) {
        js2 js2Var;
        w16 w16Var2;
        Throwable th;
        Throwable r;
        pv5 pv5Var;
        d26 d26Var;
        w16 w16Var3;
        Throwable th2 = null;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var != null) {
            th2 = js2Var.a;
        }
        synchronized (w16Var) {
            try {
                w16Var.d();
                ArrayList f = w16Var.f(th2);
                r = r(w16Var, f);
                if (r != null) {
                    try {
                        if (f.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f.size()));
                            int size = f.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = f.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != r && th3 != r && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    kve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        w16Var2 = w16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                w16Var2 = w16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new js2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((js2) obj, js2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof ov5) {
            pv5Var = new pv5((ov5) obj);
        } else {
            pv5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            d26Var = this;
            w16Var3 = w16Var;
            if (unsafe.compareAndSwapObject(d26Var, j, w16Var3, pv5Var) || unsafe.getObjectVolatile(d26Var, j) != w16Var3) {
                break;
            }
            this = d26Var;
            w16Var = w16Var3;
        }
        d26Var.n(w16Var3, obj);
        return obj;
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return noe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof ov5)) {
            if (!(v instanceof js2)) {
                return upd.a(v);
            }
            throw ((js2) v).a;
        }
        irb.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(w16 w16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!w16Var.d()) {
                return null;
            }
            return new q16(l(), null, this);
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                obj = arrayList.get(i2);
                i2++;
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof m2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof m2c)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean s() {
        return true;
    }

    @Override
    public final boolean start() {
        int K;
        do {
            K = K(v());
            if (K == 0) {
                return false;
            }
        } while (K != 1);
        return true;
    }

    public boolean t() {
        return this instanceof gs2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + gc3.a(this);
    }

    public final uu7 u(ov5 ov5Var) {
        uu7 b2 = ov5Var.b();
        if (b2 == null) {
            if (ov5Var instanceof o54) {
                return new mk6();
            }
            if (ov5Var instanceof t16) {
                J((t16) ov5Var);
                return null;
            }
            e95.j(ov5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(p16 p16Var) {
        long j = a;
        vu7 vu7Var = vu7.a;
        if (p16Var == null) {
            cy.a.putObjectVolatile(this, j, vu7Var);
            return;
        }
        p16Var.start();
        hj2 attachChild = p16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof ov5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, vu7Var);
        }
    }

    public final defpackage.bs3 z(boolean r7, defpackage.t16 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d26.z(boolean, t16):bs3");
    }

    @Override
    public final bs3 invokeOnCompletion(qv4 qv4Var) {
        return z(true, new xz5(qv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ks2 ks2Var) {
        throw ks2Var;
    }
}
