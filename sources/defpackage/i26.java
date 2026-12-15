package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class i26 implements u16, kj2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(i26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(i26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public i26(boolean z) {
        r54 r54Var;
        if (z) {
            r54Var = iqd.g;
        } else {
            r54Var = iqd.f;
        }
        this._state$volatile = r54Var;
    }

    public static ij2 E(rk6 rk6Var) {
        while (rk6Var.i()) {
            rk6Var = rk6Var.h();
        }
        while (true) {
            rk6Var = rk6Var.g();
            if (!rk6Var.i()) {
                if (rk6Var instanceof ij2) {
                    return (ij2) rk6Var;
                }
                if (rk6Var instanceof av7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof b26) {
            b26 b26Var = (b26) obj;
            if (b26Var.d()) {
                return "Cancelling";
            }
            if (b26Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof tv5) {
            if (((tv5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof js2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(i26 i26Var, Throwable th) {
        CancellationException cancellationException;
        i26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new v16(i26Var.l(), th, i26Var);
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
            if (N == iqd.a) {
                return false;
            }
            if (N == iqd.b) {
                return true;
            }
        } while (N == iqd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        js2 js2Var;
        do {
            N = N(v(), obj);
            if (N == iqd.a) {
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
        } while (N == iqd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(av7 av7Var, Throwable th) {
        av7Var.c(new zd6(4), 4);
        Object f = av7Var.f();
        f.getClass();
        rk6 rk6Var = (rk6) f;
        ?? r1 = 0;
        while (!rk6Var.equals(av7Var)) {
            if ((rk6Var instanceof y16) && ((y16) rk6Var).k()) {
                try {
                    ((y16) rk6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        yve.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + rk6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            rk6Var = rk6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(r54 r54Var) {
        sv5 sv5Var;
        ?? rk6Var = new rk6();
        if (r54Var.a) {
            sv5Var = rk6Var;
        } else {
            sv5Var = new sv5(rk6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            i26 i26Var = this;
            r54 r54Var2 = r54Var;
            if (unsafe.compareAndSwapObject(i26Var, j, r54Var2, sv5Var) || unsafe.getObjectVolatile(i26Var, j) != r54Var2) {
                return;
            }
            this = i26Var;
            r54Var = r54Var2;
        }
    }

    public final void J(y16 y16Var) {
        y16 y16Var2;
        i26 i26Var;
        rk6 rk6Var = new rk6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(rk6Var, rk6.b, y16Var);
        long j = rk6.a;
        unsafe.putObjectVolatile(rk6Var, j, y16Var);
        loop0: while (true) {
            if (y16Var.f() != y16Var) {
                y16Var2 = y16Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                y16Var2 = y16Var;
                if (unsafe2.compareAndSwapObject(y16Var2, rk6.a, y16Var, rk6Var)) {
                    rk6Var.e(y16Var2);
                    break loop0;
                }
                i26Var = this;
                y16Var = y16Var2;
                if (unsafe2.getObjectVolatile(y16Var2, j) != y16Var2) {
                    break;
                }
                this = i26Var;
            }
            this = i26Var;
        }
        rk6 g = y16Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            i26 i26Var2 = this;
            if (unsafe3.compareAndSwapObject(i26Var2, j2, y16Var2, g) || unsafe3.getObjectVolatile(i26Var2, j2) != y16Var2) {
                return;
            }
            this = i26Var2;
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
                i26 i26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(i26Var, b, obj2, iqd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(i26Var, j) == obj2) {
                    this = i26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            i26 i26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof sv5) {
                av7 av7Var = ((sv5) obj3).a;
                do {
                    i26 i26Var3 = i26Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(i26Var3, b, obj4, av7Var);
                    i26Var2 = i26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(i26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        uv5 uv5Var;
        b26 b26Var;
        js2 js2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof tv5)) {
            return iqd.a;
        }
        if (((obj instanceof r54) || (obj instanceof y16)) && !(obj instanceof ij2) && !(obj2 instanceof js2)) {
            tv5 tv5Var = (tv5) obj;
            if (obj2 instanceof tv5) {
                uv5Var = new uv5((tv5) obj2);
            } else {
                uv5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                i26 i26Var = this;
                if (unsafe2.compareAndSwapObject(i26Var, j2, tv5Var, uv5Var)) {
                    i26Var.G(obj2);
                    i26Var.n(tv5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(i26Var, j2) != tv5Var) {
                    return iqd.c;
                } else {
                    this = i26Var;
                }
            }
        } else {
            i26 i26Var2 = this;
            tv5 tv5Var2 = (tv5) obj;
            av7 u = i26Var2.u(tv5Var2);
            if (u == null) {
                return iqd.c;
            }
            Throwable th = null;
            if (tv5Var2 instanceof b26) {
                b26Var = (b26) tv5Var2;
            } else {
                b26Var = null;
            }
            if (b26Var == null) {
                b26Var = new b26(u, null);
            }
            b26 b26Var2 = b26Var;
            synchronized (b26Var2) {
                if (b26Var2.e()) {
                    return iqd.a;
                }
                cy.a.putIntVolatile(b26Var2, b26.c, 1);
                if (b26Var2 != tv5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        i26 i26Var3 = i26Var2;
                        i26Var2 = i26Var3;
                        if (!unsafe.compareAndSwapObject(i26Var3, j, tv5Var2, b26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(i26Var2, j) == tv5Var2);
                    return iqd.c;
                }
                boolean d = b26Var2.d();
                if (obj2 instanceof js2) {
                    js2Var = (js2) obj2;
                } else {
                    js2Var = null;
                }
                if (js2Var != null) {
                    b26Var2.a(js2Var.a);
                }
                Throwable c2 = b26Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    i26Var2.F(u, th);
                }
                ij2 E = E(u);
                if (E != null && i26Var2.O(b26Var2, E, obj2)) {
                    return iqd.b;
                }
                u.c(new zd6(2), 2);
                ij2 E2 = E(u);
                if (E2 != null && i26Var2.O(b26Var2, E2, obj2)) {
                    return iqd.b;
                }
                return i26Var2.p(b26Var2, obj2);
            }
        }
    }

    public final boolean O(b26 b26Var, ij2 ij2Var, Object obj) {
        while (w1f.c(ij2Var.e, false, new a26(this, b26Var, ij2Var, obj)) == bv7.a) {
            ij2Var = E(ij2Var);
            if (ij2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final hj2 attachChild(kj2 kj2Var) {
        i26 i26Var;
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
                        i26Var = this;
                        if (unsafe.compareAndSwapObject(i26Var, j, v, ij2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(i26Var, j) == v) {
                            this = i26Var;
                        }
                    }
                } else {
                    i26Var = this;
                    i26Var.I(r54Var);
                }
                this = i26Var;
            } else {
                i26Var = this;
                boolean z = v instanceof tv5;
                bv7 bv7Var = bv7.a;
                Throwable th = null;
                if (z) {
                    av7 b2 = ((tv5) v).b();
                    if (b2 == null) {
                        i26Var.J((y16) v);
                        this = i26Var;
                    } else if (!b2.c(ij2Var, 7)) {
                        boolean c2 = b2.c(ij2Var, 3);
                        Object v2 = i26Var.v();
                        if (v2 instanceof b26) {
                            th = ((b26) v2).c();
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
                        return bv7Var;
                    }
                } else {
                    Object v3 = i26Var.v();
                    if (v3 instanceof js2) {
                        js2Var = (js2) v3;
                    } else {
                        js2Var = null;
                    }
                    if (js2Var != null) {
                        th = js2Var.a;
                    }
                    ij2Var.l(th);
                    return bv7Var;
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
            cancellationException = new v16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof b26) {
            Throwable c2 = ((b26) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new v16(concat, c2, this);
                }
                return cancellationException;
            }
            j95.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof tv5)) {
            if (v instanceof js2) {
                return M(this, ((js2) v).a);
            }
            return new v16(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            j95.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final iha getChildren() {
        return new oha(new e26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        js2 js2Var;
        Object v = v();
        if (!(v instanceof tv5)) {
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
        vrb.b("This job has not completed yet");
        return null;
    }

    @Override
    public final c03 getKey() {
        return cm5.c;
    }

    public final Object h(qz2 qz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof tv5)) {
                if (!(v instanceof js2)) {
                    return iqd.a(v);
                }
                throw ((js2) v).a;
            }
        } while (K(v) < 0);
        z16 z16Var = new z16(h1f.a(qz2Var), this);
        z16Var.s();
        z16Var.v(new ec1(w1f.c(this, true, new ln9(z16Var)), (byte) 2));
        return z16Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i26.i(java.lang.Object):boolean");
    }

    @Override
    public final es3 invokeOnCompletion(boolean z, boolean z2, vv4 vv4Var) {
        y16 c06Var;
        if (z) {
            c06Var = new b06(vv4Var);
        } else {
            c06Var = new c06(vv4Var);
        }
        return z(z2, c06Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof tv5) && ((tv5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof js2)) {
            if (!(v instanceof b26) || !((b26) v).d()) {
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
        qjc qjcVar;
        do {
            v = v();
            boolean z = v instanceof tv5;
            qjcVar = qjc.a;
            if (!z) {
                w1f.a(qz2Var.getContext());
                return qjcVar;
            }
        } while (K(v) < 0);
        jc1 jc1Var = new jc1(1, h1f.a(qz2Var));
        jc1Var.s();
        jc1Var.v(new ec1(w1f.c(this, true, new mn9(jc1Var)), (byte) 2));
        Object q = jc1Var.q();
        m03 m03Var = m03.a;
        if (q != m03Var) {
            q = qjcVar;
        }
        if (q == m03Var) {
            return q;
        }
        return qjcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            hj2 hj2Var = (hj2) cy.a.getObjectVolatile(this, a);
            if (hj2Var != null && hj2Var != bv7.a) {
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
        return bpe.b(this, c03Var);
    }

    public final void n(tv5 tv5Var, Object obj) {
        js2 js2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile((Object) this, j);
        if (hj2Var != null) {
            hj2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, bv7.a);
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
        if (tv5Var instanceof y16) {
            try {
                ((y16) tv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + tv5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        av7 b2 = tv5Var.b();
        if (b2 != null) {
            b2.c(new zd6(1), 1);
            Object f = b2.f();
            f.getClass();
            rk6 rk6Var = (rk6) f;
            while (!rk6Var.equals(b2)) {
                if (rk6Var instanceof y16) {
                    try {
                        ((y16) rk6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            yve.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + rk6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                rk6Var = rk6Var.g();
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
        i26 i26Var = (i26) obj;
        Object v = i26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof b26) {
            th = ((b26) v).c();
        } else if (v instanceof js2) {
            th = ((js2) v).a;
        } else if (!(v instanceof tv5)) {
            th = null;
        } else {
            j95.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new v16("Parent job is ".concat(L(v)), th, i26Var);
        }
        return cancellationException;
    }

    public final Object p(b26 b26Var, Object obj) {
        js2 js2Var;
        b26 b26Var2;
        Throwable th;
        Throwable r;
        uv5 uv5Var;
        i26 i26Var;
        b26 b26Var3;
        Throwable th2 = null;
        if (obj instanceof js2) {
            js2Var = (js2) obj;
        } else {
            js2Var = null;
        }
        if (js2Var != null) {
            th2 = js2Var.a;
        }
        synchronized (b26Var) {
            try {
                b26Var.d();
                ArrayList f = b26Var.f(th2);
                r = r(b26Var, f);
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
                                    yve.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        b26Var2 = b26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                b26Var2 = b26Var;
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
        if (obj instanceof tv5) {
            uv5Var = new uv5((tv5) obj);
        } else {
            uv5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            i26Var = this;
            b26Var3 = b26Var;
            if (unsafe.compareAndSwapObject(i26Var, j, b26Var3, uv5Var) || unsafe.getObjectVolatile(i26Var, j) != b26Var3) {
                break;
            }
            this = i26Var;
            b26Var = b26Var3;
        }
        i26Var.n(b26Var3, obj);
        return obj;
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof tv5)) {
            if (!(v instanceof js2)) {
                return iqd.a(v);
            }
            throw ((js2) v).a;
        }
        vrb.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(b26 b26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!b26Var.d()) {
                return null;
            }
            return new v16(l(), null, this);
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
        if (th2 instanceof y2c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof y2c)) {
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

    public final av7 u(tv5 tv5Var) {
        av7 b2 = tv5Var.b();
        if (b2 == null) {
            if (tv5Var instanceof r54) {
                return new rk6();
            }
            if (tv5Var instanceof y16) {
                J((y16) tv5Var);
                return null;
            }
            j95.j(tv5Var, "State should have list: ");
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

    public final void y(u16 u16Var) {
        long j = a;
        bv7 bv7Var = bv7.a;
        if (u16Var == null) {
            cy.a.putObjectVolatile(this, j, bv7Var);
            return;
        }
        u16Var.start();
        hj2 attachChild = u16Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof tv5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, bv7Var);
        }
    }

    public final defpackage.es3 z(boolean r7, defpackage.y16 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i26.z(boolean, y16):es3");
    }

    @Override
    public final es3 invokeOnCompletion(vv4 vv4Var) {
        return z(true, new c06(vv4Var));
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
