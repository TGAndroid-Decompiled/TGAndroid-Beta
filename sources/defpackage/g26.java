package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class g26 implements s16, kj2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(g26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(g26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public g26(boolean z) {
        r54 r54Var;
        if (z) {
            r54Var = gqd.g;
        } else {
            r54Var = gqd.f;
        }
        this._state$volatile = r54Var;
    }

    public static ij2 E(pk6 pk6Var) {
        while (pk6Var.i()) {
            pk6Var = pk6Var.h();
        }
        while (true) {
            pk6Var = pk6Var.g();
            if (!pk6Var.i()) {
                if (pk6Var instanceof ij2) {
                    return (ij2) pk6Var;
                }
                if (pk6Var instanceof yu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof z16) {
            z16 z16Var = (z16) obj;
            if (z16Var.d()) {
                return "Cancelling";
            }
            if (z16Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof rv5) {
            if (((rv5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof js2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(g26 g26Var, Throwable th) {
        CancellationException cancellationException;
        g26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new t16(g26Var.l(), th, g26Var);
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
            if (N == gqd.a) {
                return false;
            }
            if (N == gqd.b) {
                return true;
            }
        } while (N == gqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        js2 js2Var;
        do {
            N = N(v(), obj);
            if (N == gqd.a) {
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
        } while (N == gqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(yu7 yu7Var, Throwable th) {
        yu7Var.c(new xd6(4), 4);
        Object f = yu7Var.f();
        f.getClass();
        pk6 pk6Var = (pk6) f;
        ?? r1 = 0;
        while (!pk6Var.equals(yu7Var)) {
            if ((pk6Var instanceof w16) && ((w16) pk6Var).k()) {
                try {
                    ((w16) pk6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        wve.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + pk6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            pk6Var = pk6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(r54 r54Var) {
        qv5 qv5Var;
        ?? pk6Var = new pk6();
        if (r54Var.a) {
            qv5Var = pk6Var;
        } else {
            qv5Var = new qv5(pk6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            g26 g26Var = this;
            r54 r54Var2 = r54Var;
            if (unsafe.compareAndSwapObject(g26Var, j, r54Var2, qv5Var) || unsafe.getObjectVolatile(g26Var, j) != r54Var2) {
                return;
            }
            this = g26Var;
            r54Var = r54Var2;
        }
    }

    public final void J(w16 w16Var) {
        w16 w16Var2;
        g26 g26Var;
        pk6 pk6Var = new pk6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(pk6Var, pk6.b, w16Var);
        long j = pk6.a;
        unsafe.putObjectVolatile(pk6Var, j, w16Var);
        loop0: while (true) {
            if (w16Var.f() != w16Var) {
                w16Var2 = w16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                w16Var2 = w16Var;
                if (unsafe2.compareAndSwapObject(w16Var2, pk6.a, w16Var, pk6Var)) {
                    pk6Var.e(w16Var2);
                    break loop0;
                }
                g26Var = this;
                w16Var = w16Var2;
                if (unsafe2.getObjectVolatile(w16Var2, j) != w16Var2) {
                    break;
                }
                this = g26Var;
            }
            this = g26Var;
        }
        pk6 g = w16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            g26 g26Var2 = this;
            if (unsafe3.compareAndSwapObject(g26Var2, j2, w16Var2, g) || unsafe3.getObjectVolatile(g26Var2, j2) != w16Var2) {
                return;
            }
            this = g26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof r54;
        long j = b;
        if (z) {
            if (((r54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                g26 g26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(g26Var, b, obj2, gqd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(g26Var, j) == obj2) {
                    this = g26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            g26 g26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof qv5) {
                yu7 yu7Var = ((qv5) obj3).a;
                do {
                    g26 g26Var3 = g26Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(g26Var3, b, obj4, yu7Var);
                    g26Var2 = g26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(g26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        sv5 sv5Var;
        z16 z16Var;
        js2 js2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof rv5)) {
            return gqd.a;
        }
        if (((obj instanceof r54) || (obj instanceof w16)) && !(obj instanceof ij2) && !(obj2 instanceof js2)) {
            rv5 rv5Var = (rv5) obj;
            if (obj2 instanceof rv5) {
                sv5Var = new sv5((rv5) obj2);
            } else {
                sv5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                g26 g26Var = this;
                if (unsafe2.compareAndSwapObject(g26Var, j2, rv5Var, sv5Var)) {
                    g26Var.G(obj2);
                    g26Var.n(rv5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(g26Var, j2) != rv5Var) {
                    return gqd.c;
                } else {
                    this = g26Var;
                }
            }
        } else {
            g26 g26Var2 = this;
            rv5 rv5Var2 = (rv5) obj;
            yu7 u = g26Var2.u(rv5Var2);
            if (u == null) {
                return gqd.c;
            }
            Throwable th = null;
            if (rv5Var2 instanceof z16) {
                z16Var = (z16) rv5Var2;
            } else {
                z16Var = null;
            }
            if (z16Var == null) {
                z16Var = new z16(u, null);
            }
            z16 z16Var2 = z16Var;
            synchronized (z16Var2) {
                if (z16Var2.e()) {
                    return gqd.a;
                }
                cy.a.putIntVolatile(z16Var2, z16.c, 1);
                if (z16Var2 != rv5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        g26 g26Var3 = g26Var2;
                        g26Var2 = g26Var3;
                        if (!unsafe.compareAndSwapObject(g26Var3, j, rv5Var2, z16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(g26Var2, j) == rv5Var2);
                    return gqd.c;
                }
                boolean d = z16Var2.d();
                if (obj2 instanceof js2) {
                    js2Var = (js2) obj2;
                } else {
                    js2Var = null;
                }
                if (js2Var != null) {
                    z16Var2.a(js2Var.a);
                }
                Throwable c2 = z16Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    g26Var2.F(u, th);
                }
                ij2 E = E(u);
                if (E != null && g26Var2.O(z16Var2, E, obj2)) {
                    return gqd.b;
                }
                u.c(new xd6(2), 2);
                ij2 E2 = E(u);
                if (E2 != null && g26Var2.O(z16Var2, E2, obj2)) {
                    return gqd.b;
                }
                return g26Var2.p(z16Var2, obj2);
            }
        }
    }

    public final boolean O(z16 z16Var, ij2 ij2Var, Object obj) {
        while (u1f.c(ij2Var.e, false, new y16(this, z16Var, ij2Var, obj)) == zu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final hj2 attachChild(kj2 kj2Var) {
        g26 g26Var;
        js2 js2Var;
        js2 js2Var2;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r54) {
                r54 r54Var = (r54) v;
                if (r54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        g26Var = this;
                        if (unsafe.compareAndSwapObject(g26Var, j, v, ij2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(g26Var, j) == v) {
                            this = g26Var;
                        }
                    }
                } else {
                    g26Var = this;
                    g26Var.I(r54Var);
                }
                this = g26Var;
            } else {
                g26Var = this;
                boolean z = v instanceof rv5;
                zu7 zu7Var = zu7.a;
                Throwable th = null;
                if (z) {
                    yu7 b2 = ((rv5) v).b();
                    if (b2 == null) {
                        g26Var.J((w16) v);
                        this = g26Var;
                    } else if (!b2.c(ij2Var, 7)) {
                        boolean c2 = b2.c(ij2Var, 3);
                        Object v2 = g26Var.v();
                        if (v2 instanceof z16) {
                            th = ((z16) v2).c();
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
                        return zu7Var;
                    }
                } else {
                    Object v3 = g26Var.v();
                    if (v3 instanceof js2) {
                        js2Var = (js2) v3;
                    } else {
                        js2Var = null;
                    }
                    if (js2Var != null) {
                        th = js2Var.a;
                    }
                    ij2Var.l(th);
                    return zu7Var;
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
            cancellationException = new t16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof z16) {
            Throwable c2 = ((z16) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new t16(concat, c2, this);
                }
                return cancellationException;
            }
            h95.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof rv5)) {
            if (v instanceof js2) {
                return M(this, ((js2) v).a);
            }
            return new t16(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            h95.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final gha getChildren() {
        return new mha(new c26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        js2 js2Var;
        Object v = v();
        if (!(v instanceof rv5)) {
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
        trb.b("This job has not completed yet");
        return null;
    }

    @Override
    public final c03 getKey() {
        return am5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof rv5)) {
                if (!(v instanceof js2)) {
                    return gqd.a(v);
                }
                throw ((js2) v).a;
            }
        } while (K(v) < 0);
        x16 x16Var = new x16(f1f.a(qz2Var), this);
        x16Var.s();
        x16Var.v(new ec1(u1f.c(this, true, new jn9(x16Var)), (byte) 2));
        return x16Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g26.i(java.lang.Object):boolean");
    }

    @Override
    public final es3 invokeOnCompletion(boolean z, boolean z2, tv4 tv4Var) {
        w16 a06Var;
        if (z) {
            a06Var = new zz5(tv4Var);
        } else {
            a06Var = new a06(tv4Var);
        }
        return z(z2, a06Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof rv5) && ((rv5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof js2)) {
            if (!(v instanceof z16) || !((z16) v).d()) {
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
        ojc ojcVar;
        do {
            v = v();
            boolean z = v instanceof rv5;
            ojcVar = ojc.a;
            if (!z) {
                u1f.a(qz2Var.getContext());
                return ojcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, f1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(u1f.c(this, true, new kn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = ojcVar;
        }
        if (q == m03Var) {
            return q;
        }
        return ojcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
            if (hj2Var != null && hj2Var != zu7.a) {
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
        return zoe.b(this, c03Var);
    }

    public final void n(rv5 rv5Var, Object obj) {
        js2 js2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile((Object) this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, zu7.a);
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
        if (rv5Var instanceof w16) {
            try {
                ((w16) rv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + rv5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        yu7 b2 = rv5Var.b();
        if (b2 != null) {
            b2.c(new xd6(1), 1);
            Object f = b2.f();
            f.getClass();
            pk6 pk6Var = (pk6) f;
            while (!pk6Var.equals(b2)) {
                if (pk6Var instanceof w16) {
                    try {
                        ((w16) pk6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            wve.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + pk6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                pk6Var = pk6Var.g();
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
        g26 g26Var = (g26) obj;
        Object v = g26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof z16) {
            th = ((z16) v).c();
        } else if (v instanceof js2) {
            th = ((js2) v).a;
        } else if (!(v instanceof rv5)) {
            th = null;
        } else {
            h95.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new t16("Parent job is ".concat(L(v)), th, g26Var);
        }
        return cancellationException;
    }

    public final Object p(z16 z16Var, Object obj) {
        js2 js2Var;
        z16 z16Var2;
        Throwable th;
        Throwable r;
        sv5 sv5Var;
        g26 g26Var;
        z16 z16Var3;
        Throwable th2 = null;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var != null) {
            th2 = js2Var.a;
        }
        synchronized (z16Var) {
            try {
                z16Var.d();
                ArrayList f = z16Var.f(th2);
                r = r(z16Var, f);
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
                                    wve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z16Var2 = z16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                z16Var2 = z16Var;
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
        if (obj instanceof rv5) {
            sv5Var = new sv5((rv5) obj);
        } else {
            sv5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            g26Var = this;
            z16Var3 = z16Var;
            if (unsafe.compareAndSwapObject(g26Var, j, z16Var3, sv5Var) || unsafe.getObjectVolatile(g26Var, j) != z16Var3) {
                break;
            }
            this = g26Var;
            z16Var = z16Var3;
        }
        g26Var.n(z16Var3, obj);
        return obj;
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof rv5)) {
            if (!(v instanceof js2)) {
                return gqd.a(v);
            }
            throw ((js2) v).a;
        }
        trb.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(z16 z16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!z16Var.d()) {
                return null;
            }
            return new t16(l(), null, this);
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
        if (th2 instanceof w2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof w2c)) {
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

    public final yu7 u(rv5 rv5Var) {
        yu7 b2 = rv5Var.b();
        if (b2 == null) {
            if (rv5Var instanceof r54) {
                return new pk6();
            }
            if (rv5Var instanceof w16) {
                J((w16) rv5Var);
                return null;
            }
            h95.j(rv5Var, "State should have list: ");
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

    public final void y(s16 s16Var) {
        long j = a;
        zu7 zu7Var = zu7.a;
        if (s16Var == null) {
            cy.a.putObjectVolatile(this, j, zu7Var);
            return;
        }
        s16Var.start();
        hj2 attachChild = s16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof rv5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, zu7Var);
        }
    }

    public final defpackage.es3 z(boolean r7, defpackage.w16 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g26.z(boolean, w16):es3");
    }

    @Override
    public final es3 invokeOnCompletion(tv4 tv4Var) {
        return z(true, new a06(tv4Var));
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
