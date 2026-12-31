package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class lz5 implements xy5, ih2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = jy.a;
        b = unsafe.objectFieldOffset(lz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(lz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public lz5(boolean z) {
        y34 y34Var;
        if (z) {
            y34Var = hog.g;
        } else {
            y34Var = hog.f;
        }
        this._state$volatile = y34Var;
    }

    public static gh2 E(vh6 vh6Var) {
        while (vh6Var.i()) {
            vh6Var = vh6Var.h();
        }
        while (true) {
            vh6Var = vh6Var.g();
            if (!vh6Var.i()) {
                if (vh6Var instanceof gh2) {
                    return (gh2) vh6Var;
                }
                if (vh6Var instanceof cs7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof ez5) {
            ez5 ez5Var = (ez5) obj;
            if (ez5Var.d()) {
                return "Cancelling";
            }
            if (ez5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof ps5) {
            if (((ps5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof fq2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(lz5 lz5Var, Throwable th) {
        CancellationException cancellationException;
        lz5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new yy5(lz5Var.l(), th, lz5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof km0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == hog.a) {
                return false;
            }
            if (N == hog.b) {
                return true;
            }
        } while (N == hog.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        fq2 fq2Var;
        do {
            N = N(v(), obj);
            if (N == hog.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof fq2) {
                    fq2Var = (fq2) obj;
                } else {
                    fq2Var = null;
                }
                if (fq2Var != null) {
                    th = fq2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == hog.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(cs7 cs7Var, Throwable th) {
        cs7Var.c(new ra6(4), 4);
        Object f = cs7Var.f();
        f.getClass();
        vh6 vh6Var = (vh6) f;
        ?? r1 = 0;
        while (!vh6Var.equals(cs7Var)) {
            if ((vh6Var instanceof bz5) && ((bz5) vh6Var).k()) {
                try {
                    ((bz5) vh6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        gwh.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + vh6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            vh6Var = vh6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(y34 y34Var) {
        os5 os5Var;
        ?? vh6Var = new vh6();
        if (y34Var.a) {
            os5Var = vh6Var;
        } else {
            os5Var = new os5(vh6Var);
        }
        while (true) {
            Unsafe unsafe = jy.a;
            long j = b;
            lz5 lz5Var = this;
            y34 y34Var2 = y34Var;
            if (unsafe.compareAndSwapObject(lz5Var, j, y34Var2, os5Var) || unsafe.getObjectVolatile(lz5Var, j) != y34Var2) {
                return;
            }
            this = lz5Var;
            y34Var = y34Var2;
        }
    }

    public final void J(bz5 bz5Var) {
        bz5 bz5Var2;
        lz5 lz5Var;
        vh6 vh6Var = new vh6();
        Unsafe unsafe = jy.a;
        unsafe.putObjectVolatile(vh6Var, vh6.b, bz5Var);
        long j = vh6.a;
        unsafe.putObjectVolatile(vh6Var, j, bz5Var);
        loop0: while (true) {
            if (bz5Var.f() != bz5Var) {
                bz5Var2 = bz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = jy.a;
                bz5Var2 = bz5Var;
                if (unsafe2.compareAndSwapObject(bz5Var2, vh6.a, bz5Var, vh6Var)) {
                    vh6Var.e(bz5Var2);
                    break loop0;
                }
                lz5Var = this;
                bz5Var = bz5Var2;
                if (unsafe2.getObjectVolatile(bz5Var2, j) != bz5Var2) {
                    break;
                }
                this = lz5Var;
            }
            this = lz5Var;
        }
        vh6 g = bz5Var2.g();
        while (true) {
            Unsafe unsafe3 = jy.a;
            long j2 = b;
            lz5 lz5Var2 = this;
            if (unsafe3.compareAndSwapObject(lz5Var2, j2, bz5Var2, g) || unsafe3.getObjectVolatile(lz5Var2, j2) != bz5Var2) {
                return;
            }
            this = lz5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y34;
        long j = b;
        if (z) {
            if (((y34) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = jy.a;
                lz5 lz5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(lz5Var, b, obj2, hog.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(lz5Var, j) == obj2) {
                    this = lz5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            lz5 lz5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof os5) {
                cs7 cs7Var = ((os5) obj3).a;
                do {
                    lz5 lz5Var3 = lz5Var2;
                    unsafe = jy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(lz5Var3, b, obj4, cs7Var);
                    lz5Var2 = lz5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(lz5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        qs5 qs5Var;
        ez5 ez5Var;
        fq2 fq2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ps5)) {
            return hog.a;
        }
        if (((obj instanceof y34) || (obj instanceof bz5)) && !(obj instanceof gh2) && !(obj2 instanceof fq2)) {
            ps5 ps5Var = (ps5) obj;
            if (obj2 instanceof ps5) {
                qs5Var = new qs5((ps5) obj2);
            } else {
                qs5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = jy.a;
                long j2 = b;
                lz5 lz5Var = this;
                if (unsafe2.compareAndSwapObject(lz5Var, j2, ps5Var, qs5Var)) {
                    lz5Var.G(obj2);
                    lz5Var.n(ps5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(lz5Var, j2) != ps5Var) {
                    return hog.c;
                } else {
                    this = lz5Var;
                }
            }
        } else {
            lz5 lz5Var2 = this;
            ps5 ps5Var2 = (ps5) obj;
            cs7 u = lz5Var2.u(ps5Var2);
            if (u == null) {
                return hog.c;
            }
            Throwable th = null;
            if (ps5Var2 instanceof ez5) {
                ez5Var = (ez5) ps5Var2;
            } else {
                ez5Var = null;
            }
            if (ez5Var == null) {
                ez5Var = new ez5(u, null);
            }
            ez5 ez5Var2 = ez5Var;
            synchronized (ez5Var2) {
                if (ez5Var2.e()) {
                    return hog.a;
                }
                jy.a.putIntVolatile(ez5Var2, ez5.c, 1);
                if (ez5Var2 != ps5Var2) {
                    do {
                        unsafe = jy.a;
                        j = b;
                        lz5 lz5Var3 = lz5Var2;
                        lz5Var2 = lz5Var3;
                        if (!unsafe.compareAndSwapObject(lz5Var3, j, ps5Var2, ez5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(lz5Var2, j) == ps5Var2);
                    return hog.c;
                }
                boolean d = ez5Var2.d();
                if (obj2 instanceof fq2) {
                    fq2Var = (fq2) obj2;
                } else {
                    fq2Var = null;
                }
                if (fq2Var != null) {
                    ez5Var2.a(fq2Var.a);
                }
                Throwable c2 = ez5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    lz5Var2.F(u, th);
                }
                gh2 E = E(u);
                if (E != null && lz5Var2.O(ez5Var2, E, obj2)) {
                    return hog.b;
                }
                u.c(new ra6(2), 2);
                gh2 E2 = E(u);
                if (E2 != null && lz5Var2.O(ez5Var2, E2, obj2)) {
                    return hog.b;
                }
                return lz5Var2.p(ez5Var2, obj2);
            }
        }
    }

    public final boolean O(ez5 ez5Var, gh2 gh2Var, Object obj) {
        while (s1i.c(gh2Var.e, false, new dz5(this, ez5Var, gh2Var, obj)) == ds7.a) {
            gh2Var = E(gh2Var);
            if (gh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final fh2 attachChild(ih2 ih2Var) {
        lz5 lz5Var;
        fq2 fq2Var;
        fq2 fq2Var2;
        gh2 gh2Var = new gh2(ih2Var);
        gh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = jy.a;
                        long j = b;
                        lz5Var = this;
                        if (unsafe.compareAndSwapObject(lz5Var, j, v, gh2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(lz5Var, j) == v) {
                            this = lz5Var;
                        }
                    }
                } else {
                    lz5Var = this;
                    lz5Var.I(y34Var);
                }
                this = lz5Var;
            } else {
                lz5Var = this;
                boolean z = v instanceof ps5;
                ds7 ds7Var = ds7.a;
                Throwable th = null;
                if (z) {
                    cs7 b2 = ((ps5) v).b();
                    if (b2 == null) {
                        lz5Var.J((bz5) v);
                        this = lz5Var;
                    } else if (!b2.c(gh2Var, 7)) {
                        boolean c2 = b2.c(gh2Var, 3);
                        Object v2 = lz5Var.v();
                        if (v2 instanceof ez5) {
                            th = ((ez5) v2).c();
                        } else {
                            if (v2 instanceof fq2) {
                                fq2Var2 = (fq2) v2;
                            } else {
                                fq2Var2 = null;
                            }
                            if (fq2Var2 != null) {
                                th = fq2Var2.a;
                            }
                        }
                        gh2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return ds7Var;
                    }
                } else {
                    Object v3 = lz5Var.v();
                    if (v3 instanceof fq2) {
                        fq2Var = (fq2) v3;
                    } else {
                        fq2Var = null;
                    }
                    if (fq2Var != null) {
                        th = fq2Var.a;
                    }
                    gh2Var.l(th);
                    return ds7Var;
                }
            }
        }
        return gh2Var;
    }

    public final Object await(hx2 hx2Var) {
        return h(hx2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new yy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof ez5) {
            Throwable c2 = ((ez5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new yy5(concat, c2, this);
                }
                return cancellationException;
            }
            c85.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof ps5)) {
            if (v instanceof fq2) {
                return M(this, ((fq2) v).a);
            }
            return new yy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            c85.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final vba getChildren() {
        return new eca(new hz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        fq2 fq2Var;
        Object v = v();
        if (!(v instanceof ps5)) {
            if (v instanceof fq2) {
                fq2Var = (fq2) v;
            } else {
                fq2Var = null;
            }
            if (fq2Var == null) {
                return null;
            }
            return fq2Var.a;
        }
        une.b("This job has not completed yet");
        return null;
    }

    @Override
    public final tx2 getKey() {
        return fk7.c;
    }

    public final Object h(hx2 hx2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ps5)) {
                if (!(v instanceof fq2)) {
                    return hog.a(v);
                }
                throw ((fq2) v).a;
            }
        } while (K(v) < 0);
        cz5 cz5Var = new cz5(c1i.a(hx2Var), this);
        cz5Var.s();
        cz5Var.v(new sb1(s1i.c(this, true, new vi9(cz5Var)), (byte) 2));
        return cz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.i(java.lang.Object):boolean");
    }

    @Override
    public final er3 invokeOnCompletion(boolean z, boolean z2, hu4 hu4Var) {
        bz5 cx5Var;
        if (z) {
            cx5Var = new bx5(hu4Var);
        } else {
            cx5Var = new cx5(hu4Var);
        }
        return z(z2, cx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof ps5) && ((ps5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof fq2)) {
            if (!(v instanceof ez5) || !((ez5) v).d()) {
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
    public final Object join(hx2 hx2Var) {
        Object v;
        fgf fgfVar;
        do {
            v = v();
            boolean z = v instanceof ps5;
            fgfVar = fgf.a;
            if (!z) {
                s1i.a(hx2Var.getContext());
                return fgfVar;
            }
        } while (K(v) < 0);
        xb1 xb1Var = new xb1(1, c1i.a(hx2Var));
        xb1Var.s();
        xb1Var.v(new sb1(s1i.c(this, true, new wi9(xb1Var)), (byte) 2));
        Object q = xb1Var.q();
        dy2 dy2Var = dy2.a;
        if (q != dy2Var) {
            q = fgfVar;
        }
        if (q == dy2Var) {
            return q;
        }
        return fgfVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            fh2 fh2Var = (fh2) jy.a.getObjectVolatile(this, a);
            if (fh2Var != null && fh2Var != ds7.a) {
                if (!fh2Var.a(th) && !z) {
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
    public final ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    public final void n(ps5 ps5Var, Object obj) {
        fq2 fq2Var;
        Throwable th;
        Unsafe unsafe = jy.a;
        long j = a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile((Object) this, j);
        if (fh2Var != null) {
            fh2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, ds7.a);
        }
        ?? r1 = 0;
        if (obj instanceof fq2) {
            fq2Var = (fq2) obj;
        } else {
            fq2Var = null;
        }
        if (fq2Var != null) {
            th = fq2Var.a;
        } else {
            th = null;
        }
        if (ps5Var instanceof bz5) {
            try {
                ((bz5) ps5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + ps5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        cs7 b2 = ps5Var.b();
        if (b2 != null) {
            b2.c(new ra6(1), 1);
            Object f = b2.f();
            f.getClass();
            vh6 vh6Var = (vh6) f;
            while (!vh6Var.equals(b2)) {
                if (vh6Var instanceof bz5) {
                    try {
                        ((bz5) vh6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            gwh.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + vh6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                vh6Var = vh6Var.g();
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
        lz5 lz5Var = (lz5) obj;
        Object v = lz5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof ez5) {
            th = ((ez5) v).c();
        } else if (v instanceof fq2) {
            th = ((fq2) v).a;
        } else if (!(v instanceof ps5)) {
            th = null;
        } else {
            c85.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new yy5("Parent job is ".concat(L(v)), th, lz5Var);
        }
        return cancellationException;
    }

    public final Object p(ez5 ez5Var, Object obj) {
        fq2 fq2Var;
        ez5 ez5Var2;
        Throwable th;
        Throwable r;
        qs5 qs5Var;
        lz5 lz5Var;
        ez5 ez5Var3;
        Throwable th2 = null;
        if (obj instanceof fq2) {
            fq2Var = (fq2) obj;
        } else {
            fq2Var = null;
        }
        if (fq2Var != null) {
            th2 = fq2Var.a;
        }
        synchronized (ez5Var) {
            try {
                ez5Var.d();
                ArrayList f = ez5Var.f(th2);
                r = r(ez5Var, f);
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
                                    gwh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ez5Var2 = ez5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                ez5Var2 = ez5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new fq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            jy.a.compareAndSwapInt((fq2) obj, fq2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof ps5) {
            qs5Var = new qs5((ps5) obj);
        } else {
            qs5Var = obj;
        }
        while (true) {
            Unsafe unsafe = jy.a;
            long j = b;
            lz5Var = this;
            ez5Var3 = ez5Var;
            if (unsafe.compareAndSwapObject(lz5Var, j, ez5Var3, qs5Var) || unsafe.getObjectVolatile(lz5Var, j) != ez5Var3) {
                break;
            }
            this = lz5Var;
            ez5Var = ez5Var3;
        }
        lz5Var.n(ez5Var3, obj);
        return obj;
    }

    @Override
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof ps5)) {
            if (!(v instanceof fq2)) {
                return hog.a(v);
            }
            throw ((fq2) v).a;
        }
        une.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(ez5 ez5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!ez5Var.d()) {
                return null;
            }
            return new yy5(l(), null, this);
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
        if (th2 instanceof qze) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof qze)) {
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
        return this instanceof cq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + x93.a(this);
    }

    public final cs7 u(ps5 ps5Var) {
        cs7 b2 = ps5Var.b();
        if (b2 == null) {
            if (ps5Var instanceof y34) {
                return new vh6();
            }
            if (ps5Var instanceof bz5) {
                J((bz5) ps5Var);
                return null;
            }
            c85.j(ps5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return jy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(xy5 xy5Var) {
        long j = a;
        ds7 ds7Var = ds7.a;
        if (xy5Var == null) {
            jy.a.putObjectVolatile(this, j, ds7Var);
            return;
        }
        xy5Var.start();
        fh2 attachChild = xy5Var.attachChild(this);
        Unsafe unsafe = jy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof ps5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, ds7Var);
        }
    }

    public final defpackage.er3 z(boolean r7, defpackage.bz5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.z(boolean, bz5):er3");
    }

    @Override
    public final er3 invokeOnCompletion(hu4 hu4Var) {
        return z(true, new cx5(hu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(gq2 gq2Var) {
        throw gq2Var;
    }
}
