package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class f26 implements r16, kj2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(f26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(f26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public f26(boolean z) {
        q54 q54Var;
        if (z) {
            q54Var = eqd.g;
        } else {
            q54Var = eqd.f;
        }
        this._state$volatile = q54Var;
    }

    public static ij2 E(ok6 ok6Var) {
        while (ok6Var.i()) {
            ok6Var = ok6Var.h();
        }
        while (true) {
            ok6Var = ok6Var.g();
            if (!ok6Var.i()) {
                if (ok6Var instanceof ij2) {
                    return (ij2) ok6Var;
                }
                if (ok6Var instanceof xu7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof y16) {
            y16 y16Var = (y16) obj;
            if (y16Var.d()) {
                return "Cancelling";
            }
            if (y16Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof qv5) {
            if (((qv5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof js2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(f26 f26Var, Throwable th) {
        CancellationException cancellationException;
        f26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new s16(f26Var.l(), th, f26Var);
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
            if (N == eqd.a) {
                return false;
            }
            if (N == eqd.b) {
                return true;
            }
        } while (N == eqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        js2 js2Var;
        do {
            N = N(v(), obj);
            if (N == eqd.a) {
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
        } while (N == eqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(xu7 xu7Var, Throwable th) {
        xu7Var.c(new wd6(4), 4);
        Object f = xu7Var.f();
        f.getClass();
        ok6 ok6Var = (ok6) f;
        ?? r1 = 0;
        while (!ok6Var.equals(xu7Var)) {
            if ((ok6Var instanceof v16) && ((v16) ok6Var).k()) {
                try {
                    ((v16) ok6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        uve.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + ok6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            ok6Var = ok6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(q54 q54Var) {
        pv5 pv5Var;
        ?? ok6Var = new ok6();
        if (q54Var.a) {
            pv5Var = ok6Var;
        } else {
            pv5Var = new pv5(ok6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            f26 f26Var = this;
            q54 q54Var2 = q54Var;
            if (unsafe.compareAndSwapObject(f26Var, j, q54Var2, pv5Var) || unsafe.getObjectVolatile(f26Var, j) != q54Var2) {
                return;
            }
            this = f26Var;
            q54Var = q54Var2;
        }
    }

    public final void J(v16 v16Var) {
        v16 v16Var2;
        f26 f26Var;
        ok6 ok6Var = new ok6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(ok6Var, ok6.b, v16Var);
        long j = ok6.a;
        unsafe.putObjectVolatile(ok6Var, j, v16Var);
        loop0: while (true) {
            if (v16Var.f() != v16Var) {
                v16Var2 = v16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                v16Var2 = v16Var;
                if (unsafe2.compareAndSwapObject(v16Var2, ok6.a, v16Var, ok6Var)) {
                    ok6Var.e(v16Var2);
                    break loop0;
                }
                f26Var = this;
                v16Var = v16Var2;
                if (unsafe2.getObjectVolatile(v16Var2, j) != v16Var2) {
                    break;
                }
                this = f26Var;
            }
            this = f26Var;
        }
        ok6 g = v16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            f26 f26Var2 = this;
            if (unsafe3.compareAndSwapObject(f26Var2, j2, v16Var2, g) || unsafe3.getObjectVolatile(f26Var2, j2) != v16Var2) {
                return;
            }
            this = f26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof q54;
        long j = b;
        if (z) {
            if (((q54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                f26 f26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(f26Var, b, obj2, eqd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(f26Var, j) == obj2) {
                    this = f26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            f26 f26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof pv5) {
                xu7 xu7Var = ((pv5) obj3).a;
                do {
                    f26 f26Var3 = f26Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(f26Var3, b, obj4, xu7Var);
                    f26Var2 = f26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(f26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        rv5 rv5Var;
        y16 y16Var;
        js2 js2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof qv5)) {
            return eqd.a;
        }
        if (((obj instanceof q54) || (obj instanceof v16)) && !(obj instanceof ij2) && !(obj2 instanceof js2)) {
            qv5 qv5Var = (qv5) obj;
            if (obj2 instanceof qv5) {
                rv5Var = new rv5((qv5) obj2);
            } else {
                rv5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                f26 f26Var = this;
                if (unsafe2.compareAndSwapObject(f26Var, j2, qv5Var, rv5Var)) {
                    f26Var.G(obj2);
                    f26Var.n(qv5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(f26Var, j2) != qv5Var) {
                    return eqd.c;
                } else {
                    this = f26Var;
                }
            }
        } else {
            f26 f26Var2 = this;
            qv5 qv5Var2 = (qv5) obj;
            xu7 u = f26Var2.u(qv5Var2);
            if (u == null) {
                return eqd.c;
            }
            Throwable th = null;
            if (qv5Var2 instanceof y16) {
                y16Var = (y16) qv5Var2;
            } else {
                y16Var = null;
            }
            if (y16Var == null) {
                y16Var = new y16(u, null);
            }
            y16 y16Var2 = y16Var;
            synchronized (y16Var2) {
                if (y16Var2.e()) {
                    return eqd.a;
                }
                cy.a.putIntVolatile(y16Var2, y16.c, 1);
                if (y16Var2 != qv5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        f26 f26Var3 = f26Var2;
                        f26Var2 = f26Var3;
                        if (!unsafe.compareAndSwapObject(f26Var3, j, qv5Var2, y16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(f26Var2, j) == qv5Var2);
                    return eqd.c;
                }
                boolean d = y16Var2.d();
                if (obj2 instanceof js2) {
                    js2Var = (js2) obj2;
                } else {
                    js2Var = null;
                }
                if (js2Var != null) {
                    y16Var2.a(js2Var.a);
                }
                Throwable c2 = y16Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    f26Var2.F(u, th);
                }
                ij2 E = E(u);
                if (E != null && f26Var2.O(y16Var2, E, obj2)) {
                    return eqd.b;
                }
                u.c(new wd6(2), 2);
                ij2 E2 = E(u);
                if (E2 != null && f26Var2.O(y16Var2, E2, obj2)) {
                    return eqd.b;
                }
                return f26Var2.p(y16Var2, obj2);
            }
        }
    }

    public final boolean O(y16 y16Var, ij2 ij2Var, Object obj) {
        while (s1f.c(ij2Var.e, false, new x16(this, y16Var, ij2Var, obj)) == yu7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final hj2 attachChild(kj2 kj2Var) {
        f26 f26Var;
        js2 js2Var;
        js2 js2Var2;
        ij2 ij2Var = new ij2(kj2Var);
        ij2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof q54) {
                q54 q54Var = (q54) v;
                if (q54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        f26Var = this;
                        if (unsafe.compareAndSwapObject(f26Var, j, v, ij2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(f26Var, j) == v) {
                            this = f26Var;
                        }
                    }
                } else {
                    f26Var = this;
                    f26Var.I(q54Var);
                }
                this = f26Var;
            } else {
                f26Var = this;
                boolean z = v instanceof qv5;
                yu7 yu7Var = yu7.a;
                Throwable th = null;
                if (z) {
                    xu7 b2 = ((qv5) v).b();
                    if (b2 == null) {
                        f26Var.J((v16) v);
                        this = f26Var;
                    } else if (!b2.c(ij2Var, 7)) {
                        boolean c2 = b2.c(ij2Var, 3);
                        Object v2 = f26Var.v();
                        if (v2 instanceof y16) {
                            th = ((y16) v2).c();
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
                        return yu7Var;
                    }
                } else {
                    Object v3 = f26Var.v();
                    if (v3 instanceof js2) {
                        js2Var = (js2) v3;
                    } else {
                        js2Var = null;
                    }
                    if (js2Var != null) {
                        th = js2Var.a;
                    }
                    ij2Var.l(th);
                    return yu7Var;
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
            cancellationException = new s16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, gw4 gw4Var) {
        return gw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return xoe.a(this, c03Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof y16) {
            Throwable c2 = ((y16) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new s16(concat, c2, this);
                }
                return cancellationException;
            }
            g95.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof qv5)) {
            if (v instanceof js2) {
                return M(this, ((js2) v).a);
            }
            return new s16(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            g95.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final fha getChildren() {
        return new lha(new b26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        js2 js2Var;
        Object v = v();
        if (!(v instanceof qv5)) {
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
        prb.b("This job has not completed yet");
        return null;
    }

    @Override
    public final c03 getKey() {
        return zl5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof qv5)) {
                if (!(v instanceof js2)) {
                    return eqd.a(v);
                }
                throw ((js2) v).a;
            }
        } while (K(v) < 0);
        w16 w16Var = new w16(d1f.a(qz2Var), this);
        w16Var.s();
        w16Var.v(new ec1(s1f.c(this, true, new in9(w16Var)), (byte) 2));
        return w16Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f26.i(java.lang.Object):boolean");
    }

    @Override
    public final ds3 invokeOnCompletion(boolean z, boolean z2, sv4 sv4Var) {
        v16 zz5Var;
        if (z) {
            zz5Var = new yz5(sv4Var);
        } else {
            zz5Var = new zz5(sv4Var);
        }
        return z(z2, zz5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof qv5) && ((qv5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof js2)) {
            if (!(v instanceof y16) || !((y16) v).d()) {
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
        mjc mjcVar;
        do {
            v = v();
            boolean z = v instanceof qv5;
            mjcVar = mjc.a;
            if (!z) {
                s1f.a(qz2Var.getContext());
                return mjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, d1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(s1f.c(this, true, new jn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = mjcVar;
        }
        if (q == m03Var) {
            return q;
        }
        return mjcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
            if (hj2Var != null && hj2Var != yu7.a) {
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
        return xoe.b(this, c03Var);
    }

    public final void n(qv5 qv5Var, Object obj) {
        js2 js2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile((Object) this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, yu7.a);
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
        if (qv5Var instanceof v16) {
            try {
                ((v16) qv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + qv5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        xu7 b2 = qv5Var.b();
        if (b2 != null) {
            b2.c(new wd6(1), 1);
            Object f = b2.f();
            f.getClass();
            ok6 ok6Var = (ok6) f;
            while (!ok6Var.equals(b2)) {
                if (ok6Var instanceof v16) {
                    try {
                        ((v16) ok6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            uve.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + ok6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                ok6Var = ok6Var.g();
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
        f26 f26Var = (f26) obj;
        Object v = f26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof y16) {
            th = ((y16) v).c();
        } else if (v instanceof js2) {
            th = ((js2) v).a;
        } else if (!(v instanceof qv5)) {
            th = null;
        } else {
            g95.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new s16("Parent job is ".concat(L(v)), th, f26Var);
        }
        return cancellationException;
    }

    public final Object p(y16 y16Var, Object obj) {
        js2 js2Var;
        y16 y16Var2;
        Throwable th;
        Throwable r;
        rv5 rv5Var;
        f26 f26Var;
        y16 y16Var3;
        Throwable th2 = null;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var != null) {
            th2 = js2Var.a;
        }
        synchronized (y16Var) {
            try {
                y16Var.d();
                ArrayList f = y16Var.f(th2);
                r = r(y16Var, f);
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
                                    uve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        y16Var2 = y16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                y16Var2 = y16Var;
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
        if (obj instanceof qv5) {
            rv5Var = new rv5((qv5) obj);
        } else {
            rv5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            f26Var = this;
            y16Var3 = y16Var;
            if (unsafe.compareAndSwapObject(f26Var, j, y16Var3, rv5Var) || unsafe.getObjectVolatile(f26Var, j) != y16Var3) {
                break;
            }
            this = f26Var;
            y16Var = y16Var3;
        }
        f26Var.n(y16Var3, obj);
        return obj;
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return xoe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof qv5)) {
            if (!(v instanceof js2)) {
                return eqd.a(v);
            }
            throw ((js2) v).a;
        }
        prb.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(y16 y16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!y16Var.d()) {
                return null;
            }
            return new s16(l(), null, this);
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
        if (th2 instanceof u2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof u2c)) {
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

    public final xu7 u(qv5 qv5Var) {
        xu7 b2 = qv5Var.b();
        if (b2 == null) {
            if (qv5Var instanceof q54) {
                return new ok6();
            }
            if (qv5Var instanceof v16) {
                J((v16) qv5Var);
                return null;
            }
            g95.j(qv5Var, "State should have list: ");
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

    public final void y(r16 r16Var) {
        long j = a;
        yu7 yu7Var = yu7.a;
        if (r16Var == null) {
            cy.a.putObjectVolatile(this, j, yu7Var);
            return;
        }
        r16Var.start();
        hj2 attachChild = r16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof qv5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, yu7Var);
        }
    }

    public final defpackage.ds3 z(boolean r7, defpackage.v16 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f26.z(boolean, v16):ds3");
    }

    @Override
    public final ds3 invokeOnCompletion(sv4 sv4Var) {
        return z(true, new zz5(sv4Var));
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
