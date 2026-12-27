package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class n86 implements z76, hl2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cz.a;
        b = unsafe.objectFieldOffset(n86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(n86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public n86(boolean z) {
        l94 l94Var;
        if (z) {
            l94Var = mmf.g;
        } else {
            l94Var = mmf.f;
        }
        this._state$volatile = l94Var;
    }

    public static fl2 E(yq6 yq6Var) {
        while (yq6Var.i()) {
            yq6Var = yq6Var.h();
        }
        while (true) {
            yq6Var = yq6Var.g();
            if (!yq6Var.i()) {
                if (yq6Var instanceof fl2) {
                    return (fl2) yq6Var;
                }
                if (yq6Var instanceof j28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof g86) {
            g86 g86Var = (g86) obj;
            if (g86Var.d()) {
                return "Cancelling";
            }
            if (g86Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof n16) {
            if (((n16) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof ju2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(n86 n86Var, Throwable th) {
        CancellationException cancellationException;
        n86Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new a86(n86Var.l(), th, n86Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof mn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mmf.a) {
                return false;
            }
            if (N == mmf.b) {
                return true;
            }
        } while (N == mmf.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        ju2 ju2Var;
        do {
            N = N(v(), obj);
            if (N == mmf.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof ju2) {
                    ju2Var = (ju2) obj;
                } else {
                    ju2Var = null;
                }
                if (ju2Var != null) {
                    th = ju2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == mmf.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(j28 j28Var, Throwable th) {
        j28Var.c(new gk6(4), 4);
        Object f = j28Var.f();
        f.getClass();
        yq6 yq6Var = (yq6) f;
        ?? r1 = 0;
        while (!yq6Var.equals(j28Var)) {
            if ((yq6Var instanceof d86) && ((d86) yq6Var).k()) {
                try {
                    ((d86) yq6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        qsg.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + yq6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            yq6Var = yq6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(l94 l94Var) {
        m16 m16Var;
        ?? yq6Var = new yq6();
        if (l94Var.a) {
            m16Var = yq6Var;
        } else {
            m16Var = new m16(yq6Var);
        }
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            n86 n86Var = this;
            l94 l94Var2 = l94Var;
            if (unsafe.compareAndSwapObject(n86Var, j, l94Var2, m16Var) || unsafe.getObjectVolatile(n86Var, j) != l94Var2) {
                return;
            }
            this = n86Var;
            l94Var = l94Var2;
        }
    }

    public final void J(d86 d86Var) {
        d86 d86Var2;
        n86 n86Var;
        yq6 yq6Var = new yq6();
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(yq6Var, yq6.b, d86Var);
        long j = yq6.a;
        unsafe.putObjectVolatile(yq6Var, j, d86Var);
        loop0: while (true) {
            if (d86Var.f() != d86Var) {
                d86Var2 = d86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                d86Var2 = d86Var;
                if (unsafe2.compareAndSwapObject(d86Var2, yq6.a, d86Var, yq6Var)) {
                    yq6Var.e(d86Var2);
                    break loop0;
                }
                n86Var = this;
                d86Var = d86Var2;
                if (unsafe2.getObjectVolatile(d86Var2, j) != d86Var2) {
                    break;
                }
                this = n86Var;
            }
            this = n86Var;
        }
        yq6 g = d86Var2.g();
        while (true) {
            Unsafe unsafe3 = cz.a;
            long j2 = b;
            n86 n86Var2 = this;
            if (unsafe3.compareAndSwapObject(n86Var2, j2, d86Var2, g) || unsafe3.getObjectVolatile(n86Var2, j2) != d86Var2) {
                return;
            }
            this = n86Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof l94;
        long j = b;
        if (z) {
            if (((l94) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                n86 n86Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(n86Var, b, obj2, mmf.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(n86Var, j) == obj2) {
                    this = n86Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            n86 n86Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof m16) {
                j28 j28Var = ((m16) obj3).a;
                do {
                    n86 n86Var3 = n86Var2;
                    unsafe = cz.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(n86Var3, b, obj4, j28Var);
                    n86Var2 = n86Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(n86Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        o16 o16Var;
        g86 g86Var;
        ju2 ju2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof n16)) {
            return mmf.a;
        }
        if (((obj instanceof l94) || (obj instanceof d86)) && !(obj instanceof fl2) && !(obj2 instanceof ju2)) {
            n16 n16Var = (n16) obj;
            if (obj2 instanceof n16) {
                o16Var = new o16((n16) obj2);
            } else {
                o16Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                long j2 = b;
                n86 n86Var = this;
                if (unsafe2.compareAndSwapObject(n86Var, j2, n16Var, o16Var)) {
                    n86Var.G(obj2);
                    n86Var.n(n16Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(n86Var, j2) != n16Var) {
                    return mmf.c;
                } else {
                    this = n86Var;
                }
            }
        } else {
            n86 n86Var2 = this;
            n16 n16Var2 = (n16) obj;
            j28 u = n86Var2.u(n16Var2);
            if (u == null) {
                return mmf.c;
            }
            Throwable th = null;
            if (n16Var2 instanceof g86) {
                g86Var = (g86) n16Var2;
            } else {
                g86Var = null;
            }
            if (g86Var == null) {
                g86Var = new g86(u, null);
            }
            g86 g86Var2 = g86Var;
            synchronized (g86Var2) {
                if (g86Var2.e()) {
                    return mmf.a;
                }
                cz.a.putIntVolatile(g86Var2, g86.c, 1);
                if (g86Var2 != n16Var2) {
                    do {
                        unsafe = cz.a;
                        j = b;
                        n86 n86Var3 = n86Var2;
                        n86Var2 = n86Var3;
                        if (!unsafe.compareAndSwapObject(n86Var3, j, n16Var2, g86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(n86Var2, j) == n16Var2);
                    return mmf.c;
                }
                boolean d = g86Var2.d();
                if (obj2 instanceof ju2) {
                    ju2Var = (ju2) obj2;
                } else {
                    ju2Var = null;
                }
                if (ju2Var != null) {
                    g86Var2.a(ju2Var.a);
                }
                Throwable c2 = g86Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    n86Var2.F(u, th);
                }
                fl2 E = E(u);
                if (E != null && n86Var2.O(g86Var2, E, obj2)) {
                    return mmf.b;
                }
                u.c(new gk6(2), 2);
                fl2 E2 = E(u);
                if (E2 != null && n86Var2.O(g86Var2, E2, obj2)) {
                    return mmf.b;
                }
                return n86Var2.p(g86Var2, obj2);
            }
        }
    }

    public final boolean O(g86 g86Var, fl2 fl2Var, Object obj) {
        while (xyg.c(fl2Var.e, false, new f86(this, g86Var, fl2Var, obj)) == k28.a) {
            fl2Var = E(fl2Var);
            if (fl2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final el2 attachChild(hl2 hl2Var) {
        n86 n86Var;
        ju2 ju2Var;
        ju2 ju2Var2;
        fl2 fl2Var = new fl2(hl2Var);
        fl2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof l94) {
                l94 l94Var = (l94) v;
                if (l94Var.a) {
                    while (true) {
                        Unsafe unsafe = cz.a;
                        long j = b;
                        n86Var = this;
                        if (unsafe.compareAndSwapObject(n86Var, j, v, fl2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(n86Var, j) == v) {
                            this = n86Var;
                        }
                    }
                } else {
                    n86Var = this;
                    n86Var.I(l94Var);
                }
                this = n86Var;
            } else {
                n86Var = this;
                boolean z = v instanceof n16;
                k28 k28Var = k28.a;
                Throwable th = null;
                if (z) {
                    j28 b2 = ((n16) v).b();
                    if (b2 == null) {
                        n86Var.J((d86) v);
                        this = n86Var;
                    } else if (!b2.c(fl2Var, 7)) {
                        boolean c2 = b2.c(fl2Var, 3);
                        Object v2 = n86Var.v();
                        if (v2 instanceof g86) {
                            th = ((g86) v2).c();
                        } else {
                            if (v2 instanceof ju2) {
                                ju2Var2 = (ju2) v2;
                            } else {
                                ju2Var2 = null;
                            }
                            if (ju2Var2 != null) {
                                th = ju2Var2.a;
                            }
                        }
                        fl2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return k28Var;
                    }
                } else {
                    Object v3 = n86Var.v();
                    if (v3 instanceof ju2) {
                        ju2Var = (ju2) v3;
                    } else {
                        ju2Var = null;
                    }
                    if (ju2Var != null) {
                        th = ju2Var.a;
                    }
                    fl2Var.l(th);
                    return k28Var;
                }
            }
        }
        return fl2Var;
    }

    public final Object await(p13 p13Var) {
        return h(p13Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new a86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof g86) {
            Throwable c2 = ((g86) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new a86(concat, c2, this);
                }
                return cancellationException;
            }
            ye5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof n16)) {
            if (v instanceof ju2) {
                return M(this, ((ju2) v).a);
            }
            return new a86(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ye5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final lqa getChildren() {
        return new uqa(new j86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        ju2 ju2Var;
        Object v = v();
        if (!(v instanceof n16)) {
            if (v instanceof ju2) {
                ju2Var = (ju2) v;
            } else {
                ju2Var = null;
            }
            if (ju2Var == null) {
                return null;
            }
            return ju2Var.a;
        }
        dld.b("This job has not completed yet");
        return null;
    }

    @Override
    public final b23 getKey() {
        return ju7.b;
    }

    public final Object h(p13 p13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof n16)) {
                if (!(v instanceof ju2)) {
                    return mmf.a(v);
                }
                throw ((ju2) v).a;
            }
        } while (K(v) < 0);
        e86 e86Var = new e86(uxg.a(p13Var), this);
        e86Var.s();
        e86Var.v(new od1(xyg.c(this, true, new vv9(e86Var)), (byte) 2));
        return e86Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n86.i(java.lang.Object):boolean");
    }

    @Override
    public final uv3 invokeOnCompletion(boolean z, boolean z2, w05 w05Var) {
        d86 f66Var;
        if (z) {
            f66Var = new e66(w05Var);
        } else {
            f66Var = new f66(w05Var);
        }
        return z(z2, f66Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof n16) && ((n16) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof ju2)) {
            if (!(v instanceof g86) || !((g86) v).d()) {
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
    public final Object join(p13 p13Var) {
        Object v;
        rde rdeVar;
        do {
            v = v();
            boolean z = v instanceof n16;
            rdeVar = rde.a;
            if (!z) {
                xyg.a(p13Var.getContext());
                return rdeVar;
            }
        } while (K(v) < 0);
        td1 td1Var = new td1(1, uxg.a(p13Var));
        td1Var.s();
        td1Var.v(new od1(xyg.c(this, true, new wv9(td1Var)), (byte) 2));
        Object q = td1Var.q();
        l23 l23Var = l23.a;
        if (q != l23Var) {
            q = rdeVar;
        }
        if (q == l23Var) {
            return q;
        }
        return rdeVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            el2 el2Var = (el2) cz.a.getObjectVolatile(this, a);
            if (el2Var != null && el2Var != k28.a) {
                if (!el2Var.a(th) && !z) {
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
    public final c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    public final void n(n16 n16Var, Object obj) {
        ju2 ju2Var;
        Throwable th;
        Unsafe unsafe = cz.a;
        long j = a;
        el2 el2Var = (el2) unsafe.getObjectVolatile((Object) this, j);
        if (el2Var != null) {
            el2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, k28.a);
        }
        ?? r1 = 0;
        if (obj instanceof ju2) {
            ju2Var = (ju2) obj;
        } else {
            ju2Var = null;
        }
        if (ju2Var != null) {
            th = ju2Var.a;
        } else {
            th = null;
        }
        if (n16Var instanceof d86) {
            try {
                ((d86) n16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + n16Var + " for " + ((Object) this), th2));
                return;
            }
        }
        j28 b2 = n16Var.b();
        if (b2 != null) {
            b2.c(new gk6(1), 1);
            Object f = b2.f();
            f.getClass();
            yq6 yq6Var = (yq6) f;
            while (!yq6Var.equals(b2)) {
                if (yq6Var instanceof d86) {
                    try {
                        ((d86) yq6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            qsg.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + yq6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                yq6Var = yq6Var.g();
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
        n86 n86Var = (n86) obj;
        Object v = n86Var.v();
        CancellationException cancellationException = null;
        if (v instanceof g86) {
            th = ((g86) v).c();
        } else if (v instanceof ju2) {
            th = ((ju2) v).a;
        } else if (!(v instanceof n16)) {
            th = null;
        } else {
            ye5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new a86("Parent job is ".concat(L(v)), th, n86Var);
        }
        return cancellationException;
    }

    public final Object p(g86 g86Var, Object obj) {
        ju2 ju2Var;
        g86 g86Var2;
        Throwable th;
        Throwable r;
        o16 o16Var;
        n86 n86Var;
        g86 g86Var3;
        Throwable th2 = null;
        if (obj instanceof ju2) {
            ju2Var = (ju2) obj;
        } else {
            ju2Var = null;
        }
        if (ju2Var != null) {
            th2 = ju2Var.a;
        }
        synchronized (g86Var) {
            try {
                g86Var.d();
                ArrayList f = g86Var.f(th2);
                r = r(g86Var, f);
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
                                    qsg.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        g86Var2 = g86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                g86Var2 = g86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ju2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cz.a.compareAndSwapInt((ju2) obj, ju2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof n16) {
            o16Var = new o16((n16) obj);
        } else {
            o16Var = obj;
        }
        while (true) {
            Unsafe unsafe = cz.a;
            long j = b;
            n86Var = this;
            g86Var3 = g86Var;
            if (unsafe.compareAndSwapObject(n86Var, j, g86Var3, o16Var) || unsafe.getObjectVolatile(n86Var, j) != g86Var3) {
                break;
            }
            this = n86Var;
            g86Var = g86Var3;
        }
        n86Var.n(g86Var3, obj);
        return obj;
    }

    @Override
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof n16)) {
            if (!(v instanceof ju2)) {
                return mmf.a(v);
            }
            throw ((ju2) v).a;
        }
        dld.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(g86 g86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!g86Var.d()) {
                return null;
            }
            return new a86(l(), null, this);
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
        if (th2 instanceof qwd) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof qwd)) {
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
        return this instanceof gu2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ie3.a(this);
    }

    public final j28 u(n16 n16Var) {
        j28 b2 = n16Var.b();
        if (b2 == null) {
            if (n16Var instanceof l94) {
                return new yq6();
            }
            if (n16Var instanceof d86) {
                J((d86) n16Var);
                return null;
            }
            ye5.j(n16Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return cz.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(z76 z76Var) {
        long j = a;
        k28 k28Var = k28.a;
        if (z76Var == null) {
            cz.a.putObjectVolatile(this, j, k28Var);
            return;
        }
        z76Var.start();
        el2 attachChild = z76Var.attachChild(this);
        Unsafe unsafe = cz.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof n16)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, k28Var);
        }
    }

    public final defpackage.uv3 z(boolean r7, defpackage.d86 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n86.z(boolean, d86):uv3");
    }

    @Override
    public final uv3 invokeOnCompletion(w05 w05Var) {
        return z(true, new f66(w05Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ku2 ku2Var) {
        throw ku2Var;
    }
}
