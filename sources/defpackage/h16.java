package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class h16 implements t06, yi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ay.a;
        b = unsafe.objectFieldOffset(h16.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(h16.class.getDeclaredField("_parentHandle$volatile"));
    }

    public h16(boolean z) {
        a54 a54Var;
        if (z) {
            a54Var = cod.g;
        } else {
            a54Var = cod.f;
        }
        this._state$volatile = a54Var;
    }

    public static wi2 E(qj6 qj6Var) {
        while (qj6Var.i()) {
            qj6Var = qj6Var.h();
        }
        while (true) {
            qj6Var = qj6Var.g();
            if (!qj6Var.i()) {
                if (qj6Var instanceof wi2) {
                    return (wi2) qj6Var;
                }
                if (qj6Var instanceof yt7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof a16) {
            a16 a16Var = (a16) obj;
            if (a16Var.d()) {
                return "Cancelling";
            }
            if (a16Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof tu5) {
            if (((tu5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof xr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(h16 h16Var, Throwable th) {
        CancellationException cancellationException;
        h16Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new u06(h16Var.l(), th, h16Var);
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
            if (N == cod.a) {
                return false;
            }
            if (N == cod.b) {
                return true;
            }
        } while (N == cod.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        xr2 xr2Var;
        do {
            N = N(v(), obj);
            if (N == cod.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof xr2) {
                    xr2Var = (xr2) obj;
                } else {
                    xr2Var = null;
                }
                if (xr2Var != null) {
                    th = xr2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == cod.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(yt7 yt7Var, Throwable th) {
        yt7Var.c(new yc6(4), 4);
        Object f = yt7Var.f();
        f.getClass();
        qj6 qj6Var = (qj6) f;
        ?? r1 = 0;
        while (!qj6Var.equals(yt7Var)) {
            if ((qj6Var instanceof x06) && ((x06) qj6Var).k()) {
                try {
                    ((x06) qj6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        mte.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + qj6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            qj6Var = qj6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(a54 a54Var) {
        su5 su5Var;
        ?? qj6Var = new qj6();
        if (a54Var.a) {
            su5Var = qj6Var;
        } else {
            su5Var = new su5(qj6Var);
        }
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            h16 h16Var = this;
            a54 a54Var2 = a54Var;
            if (unsafe.compareAndSwapObject(h16Var, j, a54Var2, su5Var) || unsafe.getObjectVolatile(h16Var, j) != a54Var2) {
                return;
            }
            this = h16Var;
            a54Var = a54Var2;
        }
    }

    public final void J(x06 x06Var) {
        x06 x06Var2;
        h16 h16Var;
        qj6 qj6Var = new qj6();
        Unsafe unsafe = ay.a;
        unsafe.putObjectVolatile(qj6Var, qj6.b, x06Var);
        long j = qj6.a;
        unsafe.putObjectVolatile(qj6Var, j, x06Var);
        loop0: while (true) {
            if (x06Var.f() != x06Var) {
                x06Var2 = x06Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                x06Var2 = x06Var;
                if (unsafe2.compareAndSwapObject(x06Var2, qj6.a, x06Var, qj6Var)) {
                    qj6Var.e(x06Var2);
                    break loop0;
                }
                h16Var = this;
                x06Var = x06Var2;
                if (unsafe2.getObjectVolatile(x06Var2, j) != x06Var2) {
                    break;
                }
                this = h16Var;
            }
            this = h16Var;
        }
        qj6 g = x06Var2.g();
        while (true) {
            Unsafe unsafe3 = ay.a;
            long j2 = b;
            h16 h16Var2 = this;
            if (unsafe3.compareAndSwapObject(h16Var2, j2, x06Var2, g) || unsafe3.getObjectVolatile(h16Var2, j2) != x06Var2) {
                return;
            }
            this = h16Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof a54;
        long j = b;
        if (z) {
            if (((a54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                h16 h16Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(h16Var, b, obj2, cod.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(h16Var, j) == obj2) {
                    this = h16Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            h16 h16Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof su5) {
                yt7 yt7Var = ((su5) obj3).a;
                do {
                    h16 h16Var3 = h16Var2;
                    unsafe = ay.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(h16Var3, b, obj4, yt7Var);
                    h16Var2 = h16Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(h16Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        uu5 uu5Var;
        a16 a16Var;
        xr2 xr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof tu5)) {
            return cod.a;
        }
        if (((obj instanceof a54) || (obj instanceof x06)) && !(obj instanceof wi2) && !(obj2 instanceof xr2)) {
            tu5 tu5Var = (tu5) obj;
            if (obj2 instanceof tu5) {
                uu5Var = new uu5((tu5) obj2);
            } else {
                uu5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                long j2 = b;
                h16 h16Var = this;
                if (unsafe2.compareAndSwapObject(h16Var, j2, tu5Var, uu5Var)) {
                    h16Var.G(obj2);
                    h16Var.n(tu5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(h16Var, j2) != tu5Var) {
                    return cod.c;
                } else {
                    this = h16Var;
                }
            }
        } else {
            h16 h16Var2 = this;
            tu5 tu5Var2 = (tu5) obj;
            yt7 u = h16Var2.u(tu5Var2);
            if (u == null) {
                return cod.c;
            }
            Throwable th = null;
            if (tu5Var2 instanceof a16) {
                a16Var = (a16) tu5Var2;
            } else {
                a16Var = null;
            }
            if (a16Var == null) {
                a16Var = new a16(u, null);
            }
            a16 a16Var2 = a16Var;
            synchronized (a16Var2) {
                if (a16Var2.e()) {
                    return cod.a;
                }
                ay.a.putIntVolatile(a16Var2, a16.c, 1);
                if (a16Var2 != tu5Var2) {
                    do {
                        unsafe = ay.a;
                        j = b;
                        h16 h16Var3 = h16Var2;
                        h16Var2 = h16Var3;
                        if (!unsafe.compareAndSwapObject(h16Var3, j, tu5Var2, a16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(h16Var2, j) == tu5Var2);
                    return cod.c;
                }
                boolean d = a16Var2.d();
                if (obj2 instanceof xr2) {
                    xr2Var = (xr2) obj2;
                } else {
                    xr2Var = null;
                }
                if (xr2Var != null) {
                    a16Var2.a(xr2Var.a);
                }
                Throwable c2 = a16Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    h16Var2.F(u, th);
                }
                wi2 E = E(u);
                if (E != null && h16Var2.O(a16Var2, E, obj2)) {
                    return cod.b;
                }
                u.c(new yc6(2), 2);
                wi2 E2 = E(u);
                if (E2 != null && h16Var2.O(a16Var2, E2, obj2)) {
                    return cod.b;
                }
                return h16Var2.p(a16Var2, obj2);
            }
        }
    }

    public final boolean O(a16 a16Var, wi2 wi2Var, Object obj) {
        while (nze.c(wi2Var.e, false, new z06(this, a16Var, wi2Var, obj)) == zt7.a) {
            wi2Var = E(wi2Var);
            if (wi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final vi2 attachChild(yi2 yi2Var) {
        h16 h16Var;
        xr2 xr2Var;
        xr2 xr2Var2;
        wi2 wi2Var = new wi2(yi2Var);
        wi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof a54) {
                a54 a54Var = (a54) v;
                if (a54Var.a) {
                    while (true) {
                        Unsafe unsafe = ay.a;
                        long j = b;
                        h16Var = this;
                        if (unsafe.compareAndSwapObject(h16Var, j, v, wi2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(h16Var, j) == v) {
                            this = h16Var;
                        }
                    }
                } else {
                    h16Var = this;
                    h16Var.I(a54Var);
                }
                this = h16Var;
            } else {
                h16Var = this;
                boolean z = v instanceof tu5;
                zt7 zt7Var = zt7.a;
                Throwable th = null;
                if (z) {
                    yt7 b2 = ((tu5) v).b();
                    if (b2 == null) {
                        h16Var.J((x06) v);
                        this = h16Var;
                    } else if (!b2.c(wi2Var, 7)) {
                        boolean c2 = b2.c(wi2Var, 3);
                        Object v2 = h16Var.v();
                        if (v2 instanceof a16) {
                            th = ((a16) v2).c();
                        } else {
                            if (v2 instanceof xr2) {
                                xr2Var2 = (xr2) v2;
                            } else {
                                xr2Var2 = null;
                            }
                            if (xr2Var2 != null) {
                                th = xr2Var2.a;
                            }
                        }
                        wi2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return zt7Var;
                    }
                } else {
                    Object v3 = h16Var.v();
                    if (v3 instanceof xr2) {
                        xr2Var = (xr2) v3;
                    } else {
                        xr2Var = null;
                    }
                    if (xr2Var != null) {
                        th = xr2Var.a;
                    }
                    wi2Var.l(th);
                    return zt7Var;
                }
            }
        }
        return wi2Var;
    }

    public final Object await(dz2 dz2Var) {
        return h(dz2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new u06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final oz2 get(pz2 pz2Var) {
        return pme.a(this, pz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof a16) {
            Throwable c2 = ((a16) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new u06(concat, c2, this);
                }
                return cancellationException;
            }
            pb5.i(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof tu5)) {
            if (v instanceof xr2) {
                return M(this, ((xr2) v).a);
            }
            return new u06(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            pb5.i(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final xfa getChildren() {
        return new dga(new d16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        xr2 xr2Var;
        Object v = v();
        if (!(v instanceof tu5)) {
            if (v instanceof xr2) {
                xr2Var = (xr2) v;
            } else {
                xr2Var = null;
            }
            if (xr2Var == null) {
                return null;
            }
            return xr2Var.a;
        }
        xpb.d("This job has not completed yet");
        return null;
    }

    @Override
    public final pz2 getKey() {
        return cl5.c;
    }

    public final Object h(dz2 dz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof tu5)) {
                if (!(v instanceof xr2)) {
                    return cod.a(v);
                }
                throw ((xr2) v).a;
            }
        } while (K(v) < 0);
        y06 y06Var = new y06(zye.a(dz2Var), this);
        y06Var.s();
        y06Var.v(new bc1(nze.c(this, true, new bm9(y06Var)), (byte) 2));
        return y06Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h16.i(java.lang.Object):boolean");
    }

    @Override
    public final nr3 invokeOnCompletion(boolean z, boolean z2, dv4 dv4Var) {
        x06 bz5Var;
        if (z) {
            bz5Var = new az5(dv4Var);
        } else {
            bz5Var = new bz5(dv4Var);
        }
        return z(z2, bz5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof tu5) && ((tu5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof xr2)) {
            if (!(v instanceof a16) || !((a16) v).d()) {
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
    public final Object join(dz2 dz2Var) {
        Object v;
        mhc mhcVar;
        do {
            v = v();
            boolean z = v instanceof tu5;
            mhcVar = mhc.a;
            if (!z) {
                nze.a(dz2Var.getContext());
                return mhcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, zye.a(dz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(nze.c(this, true, new cm9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        zz2 zz2Var = zz2.a;
        if (q != zz2Var) {
            q = mhcVar;
        }
        if (q == zz2Var) {
            return q;
        }
        return mhcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            vi2 vi2Var = (vi2) ay.a.getObjectVolatile(this, a);
            if (vi2Var != null && vi2Var != zt7.a) {
                if (!vi2Var.a(th) && !z) {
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
    public final qz2 minusKey(pz2 pz2Var) {
        return pme.b(this, pz2Var);
    }

    public final void n(tu5 tu5Var, Object obj) {
        xr2 xr2Var;
        Throwable th;
        Unsafe unsafe = ay.a;
        long j = a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile((Object) this, j);
        if (vi2Var != null) {
            vi2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, zt7.a);
        }
        ?? r1 = 0;
        if (obj instanceof xr2) {
            xr2Var = (xr2) obj;
        } else {
            xr2Var = null;
        }
        if (xr2Var != null) {
            th = xr2Var.a;
        } else {
            th = null;
        }
        if (tu5Var instanceof x06) {
            try {
                ((x06) tu5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + tu5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        yt7 b2 = tu5Var.b();
        if (b2 != null) {
            b2.c(new yc6(1), 1);
            Object f = b2.f();
            f.getClass();
            qj6 qj6Var = (qj6) f;
            while (!qj6Var.equals(b2)) {
                if (qj6Var instanceof x06) {
                    try {
                        ((x06) qj6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            mte.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + qj6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                qj6Var = qj6Var.g();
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
        h16 h16Var = (h16) obj;
        Object v = h16Var.v();
        CancellationException cancellationException = null;
        if (v instanceof a16) {
            th = ((a16) v).c();
        } else if (v instanceof xr2) {
            th = ((xr2) v).a;
        } else if (!(v instanceof tu5)) {
            th = null;
        } else {
            pb5.i(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new u06("Parent job is ".concat(L(v)), th, h16Var);
        }
        return cancellationException;
    }

    public final Object p(a16 a16Var, Object obj) {
        xr2 xr2Var;
        a16 a16Var2;
        Throwable th;
        Throwable r;
        uu5 uu5Var;
        h16 h16Var;
        a16 a16Var3;
        Throwable th2 = null;
        if (obj instanceof xr2) {
            xr2Var = (xr2) obj;
        } else {
            xr2Var = null;
        }
        if (xr2Var != null) {
            th2 = xr2Var.a;
        }
        synchronized (a16Var) {
            try {
                a16Var.d();
                ArrayList f = a16Var.f(th2);
                r = r(a16Var, f);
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
                                    mte.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        a16Var2 = a16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                a16Var2 = a16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new xr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ay.a.compareAndSwapInt((xr2) obj, xr2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof tu5) {
            uu5Var = new uu5((tu5) obj);
        } else {
            uu5Var = obj;
        }
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            h16Var = this;
            a16Var3 = a16Var;
            if (unsafe.compareAndSwapObject(h16Var, j, a16Var3, uu5Var) || unsafe.getObjectVolatile(h16Var, j) != a16Var3) {
                break;
            }
            this = h16Var;
            a16Var = a16Var3;
        }
        h16Var.n(a16Var3, obj);
        return obj;
    }

    @Override
    public final qz2 plus(qz2 qz2Var) {
        return pme.c(this, qz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof tu5)) {
            if (!(v instanceof xr2)) {
                return cod.a(v);
            }
            throw ((xr2) v).a;
        }
        xpb.d("This job has not completed yet");
        return null;
    }

    public final Throwable r(a16 a16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!a16Var.d()) {
                return null;
            }
            return new u06(l(), null, this);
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
        if (th2 instanceof v0c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof v0c)) {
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
        return this instanceof ur2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + sb3.a(this);
    }

    public final yt7 u(tu5 tu5Var) {
        yt7 b2 = tu5Var.b();
        if (b2 == null) {
            if (tu5Var instanceof a54) {
                return new qj6();
            }
            if (tu5Var instanceof x06) {
                J((x06) tu5Var);
                return null;
            }
            pb5.i(tu5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ay.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(t06 t06Var) {
        long j = a;
        zt7 zt7Var = zt7.a;
        if (t06Var == null) {
            ay.a.putObjectVolatile(this, j, zt7Var);
            return;
        }
        t06Var.start();
        vi2 attachChild = t06Var.attachChild(this);
        Unsafe unsafe = ay.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof tu5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, zt7Var);
        }
    }

    public final defpackage.nr3 z(boolean r7, defpackage.x06 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h16.z(boolean, x06):nr3");
    }

    @Override
    public final nr3 invokeOnCompletion(dv4 dv4Var) {
        return z(true, new bz5(dv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(yr2 yr2Var) {
        throw yr2Var;
    }
}
