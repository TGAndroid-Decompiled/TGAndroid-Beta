package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class t26 implements f26, kj2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(t26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(t26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public t26(boolean z) {
        p54 p54Var;
        if (z) {
            p54Var = ltd.g;
        } else {
            p54Var = ltd.f;
        }
        this._state$volatile = p54Var;
    }

    public static ij2 E(dl6 dl6Var) {
        while (dl6Var.i()) {
            dl6Var = dl6Var.h();
        }
        while (true) {
            dl6Var = dl6Var.g();
            if (!dl6Var.i()) {
                if (dl6Var instanceof ij2) {
                    return (ij2) dl6Var;
                }
                if (dl6Var instanceof dw7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof m26) {
            m26 m26Var = (m26) obj;
            if (m26Var.d()) {
                return "Cancelling";
            }
            if (m26Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof dw5) {
            if (((dw5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof hs2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(t26 t26Var, Throwable th) {
        CancellationException cancellationException;
        t26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new g26(t26Var.l(), th, t26Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof yl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ltd.a) {
                return false;
            }
            if (N == ltd.b) {
                return true;
            }
        } while (N == ltd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        hs2 hs2Var;
        do {
            N = N(v(), obj);
            if (N == ltd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof hs2) {
                    hs2Var = (hs2) obj;
                } else {
                    hs2Var = null;
                }
                if (hs2Var != null) {
                    th = hs2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == ltd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(dw7 dw7Var, Throwable th) {
        dw7Var.c(new le6(4), 4);
        Object f = dw7Var.f();
        f.getClass();
        dl6 dl6Var = (dl6) f;
        ?? r1 = 0;
        while (!dl6Var.equals(dw7Var)) {
            if ((dl6Var instanceof j26) && ((j26) dl6Var).k()) {
                try {
                    ((j26) dl6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        aze.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + dl6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            dl6Var = dl6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(p54 p54Var) {
        cw5 cw5Var;
        ?? dl6Var = new dl6();
        if (p54Var.a) {
            cw5Var = dl6Var;
        } else {
            cw5Var = new cw5(dl6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            t26 t26Var = this;
            p54 p54Var2 = p54Var;
            if (unsafe.compareAndSwapObject(t26Var, j, p54Var2, cw5Var) || unsafe.getObjectVolatile(t26Var, j) != p54Var2) {
                return;
            }
            this = t26Var;
            p54Var = p54Var2;
        }
    }

    public final void J(j26 j26Var) {
        j26 j26Var2;
        t26 t26Var;
        dl6 dl6Var = new dl6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(dl6Var, dl6.b, j26Var);
        long j = dl6.a;
        unsafe.putObjectVolatile(dl6Var, j, j26Var);
        loop0: while (true) {
            if (j26Var.f() != j26Var) {
                j26Var2 = j26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                j26Var2 = j26Var;
                if (unsafe2.compareAndSwapObject(j26Var2, dl6.a, j26Var, dl6Var)) {
                    dl6Var.e(j26Var2);
                    break loop0;
                }
                t26Var = this;
                j26Var = j26Var2;
                if (unsafe2.getObjectVolatile(j26Var2, j) != j26Var2) {
                    break;
                }
                this = t26Var;
            }
            this = t26Var;
        }
        dl6 g = j26Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            t26 t26Var2 = this;
            if (unsafe3.compareAndSwapObject(t26Var2, j2, j26Var2, g) || unsafe3.getObjectVolatile(t26Var2, j2) != j26Var2) {
                return;
            }
            this = t26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof p54;
        long j = b;
        if (z) {
            if (((p54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                t26 t26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(t26Var, b, obj2, ltd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(t26Var, j) == obj2) {
                    this = t26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            t26 t26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof cw5) {
                dw7 dw7Var = ((cw5) obj3).a;
                do {
                    t26 t26Var3 = t26Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(t26Var3, b, obj4, dw7Var);
                    t26Var2 = t26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(t26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        ew5 ew5Var;
        m26 m26Var;
        hs2 hs2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof dw5)) {
            return ltd.a;
        }
        if (((obj instanceof p54) || (obj instanceof j26)) && !(obj instanceof ij2) && !(obj2 instanceof hs2)) {
            dw5 dw5Var = (dw5) obj;
            if (obj2 instanceof dw5) {
                ew5Var = new ew5((dw5) obj2);
            } else {
                ew5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                t26 t26Var = this;
                if (unsafe2.compareAndSwapObject(t26Var, j2, dw5Var, ew5Var)) {
                    t26Var.G(obj2);
                    t26Var.n(dw5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(t26Var, j2) != dw5Var) {
                    return ltd.c;
                } else {
                    this = t26Var;
                }
            }
        } else {
            t26 t26Var2 = this;
            dw5 dw5Var2 = (dw5) obj;
            dw7 u = t26Var2.u(dw5Var2);
            if (u == null) {
                return ltd.c;
            }
            Throwable th = null;
            if (dw5Var2 instanceof m26) {
                m26Var = (m26) dw5Var2;
            } else {
                m26Var = null;
            }
            if (m26Var == null) {
                m26Var = new m26(u, null);
            }
            m26 m26Var2 = m26Var;
            synchronized (m26Var2) {
                if (m26Var2.e()) {
                    return ltd.a;
                }
                cy.a.putIntVolatile(m26Var2, m26.c, 1);
                if (m26Var2 != dw5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        t26 t26Var3 = t26Var2;
                        t26Var2 = t26Var3;
                        if (!unsafe.compareAndSwapObject(t26Var3, j, dw5Var2, m26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(t26Var2, j) == dw5Var2);
                    return ltd.c;
                }
                boolean d = m26Var2.d();
                if (obj2 instanceof hs2) {
                    hs2Var = (hs2) obj2;
                } else {
                    hs2Var = null;
                }
                if (hs2Var != null) {
                    m26Var2.a(hs2Var.a);
                }
                Throwable c2 = m26Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    t26Var2.F(u, th);
                }
                ij2 E = E(u);
                if (E != null && t26Var2.O(m26Var2, E, obj2)) {
                    return ltd.b;
                }
                u.c(new le6(2), 2);
                ij2 E2 = E(u);
                if (E2 != null && t26Var2.O(m26Var2, E2, obj2)) {
                    return ltd.b;
                }
                return t26Var2.p(m26Var2, obj2);
            }
        }
    }

    public final boolean O(m26 m26Var, ij2 ij2Var, Object obj) {
        while (y4f.c(ij2Var.e, false, new l26(this, m26Var, ij2Var, obj)) == ew7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final hj2 attachChild(kj2 kj2Var) {
        t26 t26Var;
        hs2 hs2Var;
        hs2 hs2Var2;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p54) {
                p54 p54Var = (p54) v;
                if (p54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        t26Var = this;
                        if (unsafe.compareAndSwapObject(t26Var, j, v, ij2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(t26Var, j) == v) {
                            this = t26Var;
                        }
                    }
                } else {
                    t26Var = this;
                    t26Var.I(p54Var);
                }
                this = t26Var;
            } else {
                t26Var = this;
                boolean z = v instanceof dw5;
                ew7 ew7Var = ew7.a;
                Throwable th = null;
                if (z) {
                    dw7 b2 = ((dw5) v).b();
                    if (b2 == null) {
                        t26Var.J((j26) v);
                        this = t26Var;
                    } else if (!b2.c(ij2Var, 7)) {
                        boolean c2 = b2.c(ij2Var, 3);
                        Object v2 = t26Var.v();
                        if (v2 instanceof m26) {
                            th = ((m26) v2).c();
                        } else {
                            if (v2 instanceof hs2) {
                                hs2Var2 = (hs2) v2;
                            } else {
                                hs2Var2 = null;
                            }
                            if (hs2Var2 != null) {
                                th = hs2Var2.a;
                            }
                        }
                        ij2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return ew7Var;
                    }
                } else {
                    Object v3 = t26Var.v();
                    if (v3 instanceof hs2) {
                        hs2Var = (hs2) v3;
                    } else {
                        hs2Var = null;
                    }
                    if (hs2Var != null) {
                        th = hs2Var.a;
                    }
                    ij2Var.l(th);
                    return ew7Var;
                }
            }
        }
        return ij2Var;
    }

    public final Object await(nz2 nz2Var) {
        return h(nz2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new g26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final yz2 get(zz2 zz2Var) {
        return yre.a(this, zz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof m26) {
            Throwable c2 = ((m26) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new g26(concat, c2, this);
                }
                return cancellationException;
            }
            ad5.i(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof dw5)) {
            if (v instanceof hs2) {
                return M(this, ((hs2) v).a);
            }
            return new g26(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ad5.i(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final eja getChildren() {
        return new kja(new p26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        hs2 hs2Var;
        Object v = v();
        if (!(v instanceof dw5)) {
            if (v instanceof hs2) {
                hs2Var = (hs2) v;
            } else {
                hs2Var = null;
            }
            if (hs2Var == null) {
                return null;
            }
            return hs2Var.a;
        }
        cub.b("This job has not completed yet");
        return null;
    }

    @Override
    public final zz2 getKey() {
        return nm5.c;
    }

    public final Object h(nz2 nz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof dw5)) {
                if (!(v instanceof hs2)) {
                    return ltd.a(v);
                }
                throw ((hs2) v).a;
            }
        } while (K(v) < 0);
        k26 k26Var = new k26(m4f.a(nz2Var), this);
        k26Var.s();
        k26Var.v(new bc1(y4f.c(this, true, new hp9(k26Var)), (byte) 2));
        return k26Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t26.i(java.lang.Object):boolean");
    }

    @Override
    public final hs3 invokeOnCompletion(boolean z, boolean z2, aw4 aw4Var) {
        j26 n06Var;
        if (z) {
            n06Var = new m06(aw4Var);
        } else {
            n06Var = new n06(aw4Var);
        }
        return z(z2, n06Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof dw5) && ((dw5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof hs2)) {
            if (!(v instanceof m26) || !((m26) v).d()) {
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
    public final Object join(nz2 nz2Var) {
        Object v;
        emc emcVar;
        do {
            v = v();
            boolean z = v instanceof dw5;
            emcVar = emc.a;
            if (!z) {
                y4f.a(nz2Var.getContext());
                return emcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, m4f.a(nz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(y4f.c(this, true, new ip9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        j03 j03Var = j03.a;
        if (q != j03Var) {
            q = emcVar;
        }
        if (q == j03Var) {
            return q;
        }
        return emcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
            if (hj2Var != null && hj2Var != ew7.a) {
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
    public final a03 minusKey(zz2 zz2Var) {
        return yre.b(this, zz2Var);
    }

    public final void n(dw5 dw5Var, Object obj) {
        hs2 hs2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile((Object) this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, ew7.a);
        }
        ?? r1 = 0;
        if (obj instanceof hs2) {
            hs2Var = (hs2) obj;
        } else {
            hs2Var = null;
        }
        if (hs2Var != null) {
            th = hs2Var.a;
        } else {
            th = null;
        }
        if (dw5Var instanceof j26) {
            try {
                ((j26) dw5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + dw5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        dw7 b2 = dw5Var.b();
        if (b2 != null) {
            b2.c(new le6(1), 1);
            Object f = b2.f();
            f.getClass();
            dl6 dl6Var = (dl6) f;
            while (!dl6Var.equals(b2)) {
                if (dl6Var instanceof j26) {
                    try {
                        ((j26) dl6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            aze.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + dl6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                dl6Var = dl6Var.g();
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
        t26 t26Var = (t26) obj;
        Object v = t26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof m26) {
            th = ((m26) v).c();
        } else if (v instanceof hs2) {
            th = ((hs2) v).a;
        } else if (!(v instanceof dw5)) {
            th = null;
        } else {
            ad5.i(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new g26("Parent job is ".concat(L(v)), th, t26Var);
        }
        return cancellationException;
    }

    public final Object p(m26 m26Var, Object obj) {
        hs2 hs2Var;
        m26 m26Var2;
        Throwable th;
        Throwable r;
        ew5 ew5Var;
        t26 t26Var;
        m26 m26Var3;
        Throwable th2 = null;
        if (obj instanceof hs2) {
            hs2Var = (hs2) obj;
        } else {
            hs2Var = null;
        }
        if (hs2Var != null) {
            th2 = hs2Var.a;
        }
        synchronized (m26Var) {
            try {
                m26Var.d();
                ArrayList f = m26Var.f(th2);
                r = r(m26Var, f);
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
                                    aze.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        m26Var2 = m26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                m26Var2 = m26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new hs2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((hs2) obj, hs2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof dw5) {
            ew5Var = new ew5((dw5) obj);
        } else {
            ew5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            t26Var = this;
            m26Var3 = m26Var;
            if (unsafe.compareAndSwapObject(t26Var, j, m26Var3, ew5Var) || unsafe.getObjectVolatile(t26Var, j) != m26Var3) {
                break;
            }
            this = t26Var;
            m26Var = m26Var3;
        }
        t26Var.n(m26Var3, obj);
        return obj;
    }

    @Override
    public final a03 plus(a03 a03Var) {
        return yre.c(this, a03Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof dw5)) {
            if (!(v instanceof hs2)) {
                return ltd.a(v);
            }
            throw ((hs2) v).a;
        }
        cub.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(m26 m26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!m26Var.d()) {
                return null;
            }
            return new g26(l(), null, this);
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
        if (th2 instanceof o5c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof o5c)) {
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
        return this instanceof es2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + bc3.a(this);
    }

    public final dw7 u(dw5 dw5Var) {
        dw7 b2 = dw5Var.b();
        if (b2 == null) {
            if (dw5Var instanceof p54) {
                return new dl6();
            }
            if (dw5Var instanceof j26) {
                J((j26) dw5Var);
                return null;
            }
            ad5.i(dw5Var, "State should have list: ");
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

    public final void y(f26 f26Var) {
        long j = a;
        ew7 ew7Var = ew7.a;
        if (f26Var == null) {
            cy.a.putObjectVolatile(this, j, ew7Var);
            return;
        }
        f26Var.start();
        hj2 attachChild = f26Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof dw5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, ew7Var);
        }
    }

    public final defpackage.hs3 z(boolean r7, defpackage.j26 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t26.z(boolean, j26):hs3");
    }

    @Override
    public final hs3 invokeOnCompletion(aw4 aw4Var) {
        return z(true, new n06(aw4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(is2 is2Var) {
        throw is2Var;
    }
}
