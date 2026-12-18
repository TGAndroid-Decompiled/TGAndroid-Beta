package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class n76 implements z66, nk2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ey.a;
        b = unsafe.objectFieldOffset(n76.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(n76.class.getDeclaredField("_parentHandle$volatile"));
    }

    public n76(boolean z) {
        k84 k84Var;
        if (z) {
            k84Var = q0e.g;
        } else {
            k84Var = q0e.f;
        }
        this._state$volatile = k84Var;
    }

    public static lk2 E(wp6 wp6Var) {
        while (wp6Var.i()) {
            wp6Var = wp6Var.h();
        }
        while (true) {
            wp6Var = wp6Var.g();
            if (!wp6Var.i()) {
                if (wp6Var instanceof lk2) {
                    return (lk2) wp6Var;
                }
                if (wp6Var instanceof a18) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof g76) {
            g76 g76Var = (g76) obj;
            if (g76Var.d()) {
                return "Cancelling";
            }
            if (g76Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof o06) {
            if (((o06) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof ot2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(n76 n76Var, Throwable th) {
        CancellationException cancellationException;
        n76Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new a76(n76Var.l(), th, n76Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof pm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == q0e.a) {
                return false;
            }
            if (N == q0e.b) {
                return true;
            }
        } while (N == q0e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        ot2 ot2Var;
        do {
            N = N(v(), obj);
            if (N == q0e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof ot2) {
                    ot2Var = (ot2) obj;
                } else {
                    ot2Var = null;
                }
                if (ot2Var != null) {
                    th = ot2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == q0e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(a18 a18Var, Throwable th) {
        a18Var.c(new dj6(4), 4);
        Object f = a18Var.f();
        f.getClass();
        wp6 wp6Var = (wp6) f;
        ?? r1 = 0;
        while (!wp6Var.equals(a18Var)) {
            if ((wp6Var instanceof d76) && ((d76) wp6Var).k()) {
                try {
                    ((d76) wp6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        v6f.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + wp6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            wp6Var = wp6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(k84 k84Var) {
        n06 n06Var;
        ?? wp6Var = new wp6();
        if (k84Var.a) {
            n06Var = wp6Var;
        } else {
            n06Var = new n06(wp6Var);
        }
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            n76 n76Var = this;
            k84 k84Var2 = k84Var;
            if (unsafe.compareAndSwapObject(n76Var, j, k84Var2, n06Var) || unsafe.getObjectVolatile(n76Var, j) != k84Var2) {
                return;
            }
            this = n76Var;
            k84Var = k84Var2;
        }
    }

    public final void J(d76 d76Var) {
        d76 d76Var2;
        n76 n76Var;
        wp6 wp6Var = new wp6();
        Unsafe unsafe = ey.a;
        unsafe.putObjectVolatile(wp6Var, wp6.b, d76Var);
        long j = wp6.a;
        unsafe.putObjectVolatile(wp6Var, j, d76Var);
        loop0: while (true) {
            if (d76Var.f() != d76Var) {
                d76Var2 = d76Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                d76Var2 = d76Var;
                if (unsafe2.compareAndSwapObject(d76Var2, wp6.a, d76Var, wp6Var)) {
                    wp6Var.e(d76Var2);
                    break loop0;
                }
                n76Var = this;
                d76Var = d76Var2;
                if (unsafe2.getObjectVolatile(d76Var2, j) != d76Var2) {
                    break;
                }
                this = n76Var;
            }
            this = n76Var;
        }
        wp6 g = d76Var2.g();
        while (true) {
            Unsafe unsafe3 = ey.a;
            long j2 = b;
            n76 n76Var2 = this;
            if (unsafe3.compareAndSwapObject(n76Var2, j2, d76Var2, g) || unsafe3.getObjectVolatile(n76Var2, j2) != d76Var2) {
                return;
            }
            this = n76Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof k84;
        long j = b;
        if (z) {
            if (((k84) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                n76 n76Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(n76Var, b, obj2, q0e.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(n76Var, j) == obj2) {
                    this = n76Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            n76 n76Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof n06) {
                a18 a18Var = ((n06) obj3).a;
                do {
                    n76 n76Var3 = n76Var2;
                    unsafe = ey.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(n76Var3, b, obj4, a18Var);
                    n76Var2 = n76Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(n76Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        p06 p06Var;
        g76 g76Var;
        ot2 ot2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof o06)) {
            return q0e.a;
        }
        if (((obj instanceof k84) || (obj instanceof d76)) && !(obj instanceof lk2) && !(obj2 instanceof ot2)) {
            o06 o06Var = (o06) obj;
            if (obj2 instanceof o06) {
                p06Var = new p06((o06) obj2);
            } else {
                p06Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                long j2 = b;
                n76 n76Var = this;
                if (unsafe2.compareAndSwapObject(n76Var, j2, o06Var, p06Var)) {
                    n76Var.G(obj2);
                    n76Var.n(o06Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(n76Var, j2) != o06Var) {
                    return q0e.c;
                } else {
                    this = n76Var;
                }
            }
        } else {
            n76 n76Var2 = this;
            o06 o06Var2 = (o06) obj;
            a18 u = n76Var2.u(o06Var2);
            if (u == null) {
                return q0e.c;
            }
            Throwable th = null;
            if (o06Var2 instanceof g76) {
                g76Var = (g76) o06Var2;
            } else {
                g76Var = null;
            }
            if (g76Var == null) {
                g76Var = new g76(u, null);
            }
            g76 g76Var2 = g76Var;
            synchronized (g76Var2) {
                if (g76Var2.e()) {
                    return q0e.a;
                }
                ey.a.putIntVolatile(g76Var2, g76.c, 1);
                if (g76Var2 != o06Var2) {
                    do {
                        unsafe = ey.a;
                        j = b;
                        n76 n76Var3 = n76Var2;
                        n76Var2 = n76Var3;
                        if (!unsafe.compareAndSwapObject(n76Var3, j, o06Var2, g76Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(n76Var2, j) == o06Var2);
                    return q0e.c;
                }
                boolean d = g76Var2.d();
                if (obj2 instanceof ot2) {
                    ot2Var = (ot2) obj2;
                } else {
                    ot2Var = null;
                }
                if (ot2Var != null) {
                    g76Var2.a(ot2Var.a);
                }
                Throwable c2 = g76Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    n76Var2.F(u, th);
                }
                lk2 E = E(u);
                if (E != null && n76Var2.O(g76Var2, E, obj2)) {
                    return q0e.b;
                }
                u.c(new dj6(2), 2);
                lk2 E2 = E(u);
                if (E2 != null && n76Var2.O(g76Var2, E2, obj2)) {
                    return q0e.b;
                }
                return n76Var2.p(g76Var2, obj2);
            }
        }
    }

    public final boolean O(g76 g76Var, lk2 lk2Var, Object obj) {
        while (ddf.c(lk2Var.e, false, new f76(this, g76Var, lk2Var, obj)) == b18.a) {
            lk2Var = E(lk2Var);
            if (lk2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final kk2 attachChild(nk2 nk2Var) {
        n76 n76Var;
        ot2 ot2Var;
        ot2 ot2Var2;
        lk2 lk2Var = new lk2(nk2Var);
        lk2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof k84) {
                k84 k84Var = (k84) v;
                if (k84Var.a) {
                    while (true) {
                        Unsafe unsafe = ey.a;
                        long j = b;
                        n76Var = this;
                        if (unsafe.compareAndSwapObject(n76Var, j, v, lk2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(n76Var, j) == v) {
                            this = n76Var;
                        }
                    }
                } else {
                    n76Var = this;
                    n76Var.I(k84Var);
                }
                this = n76Var;
            } else {
                n76Var = this;
                boolean z = v instanceof o06;
                b18 b18Var = b18.a;
                Throwable th = null;
                if (z) {
                    a18 b2 = ((o06) v).b();
                    if (b2 == null) {
                        n76Var.J((d76) v);
                        this = n76Var;
                    } else if (!b2.c(lk2Var, 7)) {
                        boolean c2 = b2.c(lk2Var, 3);
                        Object v2 = n76Var.v();
                        if (v2 instanceof g76) {
                            th = ((g76) v2).c();
                        } else {
                            if (v2 instanceof ot2) {
                                ot2Var2 = (ot2) v2;
                            } else {
                                ot2Var2 = null;
                            }
                            if (ot2Var2 != null) {
                                th = ot2Var2.a;
                            }
                        }
                        lk2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return b18Var;
                    }
                } else {
                    Object v3 = n76Var.v();
                    if (v3 instanceof ot2) {
                        ot2Var = (ot2) v3;
                    } else {
                        ot2Var = null;
                    }
                    if (ot2Var != null) {
                        th = ot2Var.a;
                    }
                    lk2Var.l(th);
                    return b18Var;
                }
            }
        }
        return lk2Var;
    }

    public final Object await(v03 v03Var) {
        return h(v03Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new a76(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof g76) {
            Throwable c2 = ((g76) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new a76(concat, c2, this);
                }
                return cancellationException;
            }
            wd5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof o06)) {
            if (v instanceof ot2) {
                return M(this, ((ot2) v).a);
            }
            return new a76(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            wd5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final cpa getChildren() {
        return new lpa(new j76(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        ot2 ot2Var;
        Object v = v();
        if (!(v instanceof o06)) {
            if (v instanceof ot2) {
                ot2Var = (ot2) v;
            } else {
                ot2Var = null;
            }
            if (ot2Var == null) {
                return null;
            }
            return ot2Var.a;
        }
        wzb.b("This job has not completed yet");
        return null;
    }

    @Override
    public final h13 getKey() {
        return bt7.b;
    }

    public final Object h(v03 v03Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof o06)) {
                if (!(v instanceof ot2)) {
                    return q0e.a(v);
                }
                throw ((ot2) v).a;
            }
        } while (K(v) < 0);
        e76 e76Var = new e76(wbf.a(v03Var), this);
        e76Var.s();
        e76Var.v(new vc1(ddf.c(this, true, new ju9(e76Var)), (byte) 2));
        return e76Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n76.i(java.lang.Object):boolean");
    }

    @Override
    public final tu3 invokeOnCompletion(boolean z, boolean z2, xz4 xz4Var) {
        d76 f56Var;
        if (z) {
            f56Var = new e56(xz4Var);
        } else {
            f56Var = new f56(xz4Var);
        }
        return z(z2, f56Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof o06) && ((o06) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof ot2)) {
            if (!(v instanceof g76) || !((g76) v).d()) {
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
    public final Object join(v03 v03Var) {
        Object v;
        fsc fscVar;
        do {
            v = v();
            boolean z = v instanceof o06;
            fscVar = fsc.a;
            if (!z) {
                ddf.a(v03Var.getContext());
                return fscVar;
            }
        } while (K(v) < 0);
        ad1 ad1Var = new ad1(1, wbf.a(v03Var));
        ad1Var.s();
        ad1Var.v(new vc1(ddf.c(this, true, new ku9(ad1Var)), (byte) 2));
        Object q = ad1Var.q();
        r13 r13Var = r13.a;
        if (q != r13Var) {
            q = fscVar;
        }
        if (q == r13Var) {
            return q;
        }
        return fscVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            kk2 kk2Var = (kk2) ey.a.getObjectVolatile(this, a);
            if (kk2Var != null && kk2Var != b18.a) {
                if (!kk2Var.a(th) && !z) {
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
    public final i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    public final void n(o06 o06Var, Object obj) {
        ot2 ot2Var;
        Throwable th;
        Unsafe unsafe = ey.a;
        long j = a;
        kk2 kk2Var = (kk2) unsafe.getObjectVolatile((Object) this, j);
        if (kk2Var != null) {
            kk2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, b18.a);
        }
        ?? r1 = 0;
        if (obj instanceof ot2) {
            ot2Var = (ot2) obj;
        } else {
            ot2Var = null;
        }
        if (ot2Var != null) {
            th = ot2Var.a;
        } else {
            th = null;
        }
        if (o06Var instanceof d76) {
            try {
                ((d76) o06Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + o06Var + " for " + ((Object) this), th2));
                return;
            }
        }
        a18 b2 = o06Var.b();
        if (b2 != null) {
            b2.c(new dj6(1), 1);
            Object f = b2.f();
            f.getClass();
            wp6 wp6Var = (wp6) f;
            while (!wp6Var.equals(b2)) {
                if (wp6Var instanceof d76) {
                    try {
                        ((d76) wp6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            v6f.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + wp6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                wp6Var = wp6Var.g();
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
        n76 n76Var = (n76) obj;
        Object v = n76Var.v();
        CancellationException cancellationException = null;
        if (v instanceof g76) {
            th = ((g76) v).c();
        } else if (v instanceof ot2) {
            th = ((ot2) v).a;
        } else if (!(v instanceof o06)) {
            th = null;
        } else {
            wd5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new a76("Parent job is ".concat(L(v)), th, n76Var);
        }
        return cancellationException;
    }

    public final Object p(g76 g76Var, Object obj) {
        ot2 ot2Var;
        g76 g76Var2;
        Throwable th;
        Throwable r;
        p06 p06Var;
        n76 n76Var;
        g76 g76Var3;
        Throwable th2 = null;
        if (obj instanceof ot2) {
            ot2Var = (ot2) obj;
        } else {
            ot2Var = null;
        }
        if (ot2Var != null) {
            th2 = ot2Var.a;
        }
        synchronized (g76Var) {
            try {
                g76Var.d();
                ArrayList f = g76Var.f(th2);
                r = r(g76Var, f);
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
                                    v6f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        g76Var2 = g76Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                g76Var2 = g76Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ot2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ey.a.compareAndSwapInt((ot2) obj, ot2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof o06) {
            p06Var = new p06((o06) obj);
        } else {
            p06Var = obj;
        }
        while (true) {
            Unsafe unsafe = ey.a;
            long j = b;
            n76Var = this;
            g76Var3 = g76Var;
            if (unsafe.compareAndSwapObject(n76Var, j, g76Var3, p06Var) || unsafe.getObjectVolatile(n76Var, j) != g76Var3) {
                break;
            }
            this = n76Var;
            g76Var = g76Var3;
        }
        n76Var.n(g76Var3, obj);
        return obj;
    }

    @Override
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof o06)) {
            if (!(v instanceof ot2)) {
                return q0e.a(v);
            }
            throw ((ot2) v).a;
        }
        wzb.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(g76 g76Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!g76Var.d()) {
                return null;
            }
            return new a76(l(), null, this);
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
        if (th2 instanceof hbc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof hbc)) {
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
        return this instanceof lt2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + md3.a(this);
    }

    public final a18 u(o06 o06Var) {
        a18 b2 = o06Var.b();
        if (b2 == null) {
            if (o06Var instanceof k84) {
                return new wp6();
            }
            if (o06Var instanceof d76) {
                J((d76) o06Var);
                return null;
            }
            wd5.j(o06Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ey.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(z66 z66Var) {
        long j = a;
        b18 b18Var = b18.a;
        if (z66Var == null) {
            ey.a.putObjectVolatile(this, j, b18Var);
            return;
        }
        z66Var.start();
        kk2 attachChild = z66Var.attachChild(this);
        Unsafe unsafe = ey.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof o06)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, b18Var);
        }
    }

    public final defpackage.tu3 z(boolean r7, defpackage.d76 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n76.z(boolean, d76):tu3");
    }

    @Override
    public final tu3 invokeOnCompletion(xz4 xz4Var) {
        return z(true, new f56(xz4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(pt2 pt2Var) {
        throw pt2Var;
    }
}
