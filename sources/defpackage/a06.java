package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class a06 implements mz5, pi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = rx.a;
        b = unsafe.objectFieldOffset(a06.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(a06.class.getDeclaredField("_parentHandle$volatile"));
    }

    public a06(boolean z) {
        u44 u44Var;
        if (z) {
            u44Var = lnd.g;
        } else {
            u44Var = lnd.f;
        }
        this._state$volatile = u44Var;
    }

    public static ni2 E(hi6 hi6Var) {
        while (hi6Var.i()) {
            hi6Var = hi6Var.h();
        }
        while (true) {
            hi6Var = hi6Var.g();
            if (!hi6Var.i()) {
                if (hi6Var instanceof ni2) {
                    return (ni2) hi6Var;
                }
                if (hi6Var instanceof ys7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof tz5) {
            tz5 tz5Var = (tz5) obj;
            if (tz5Var.d()) {
                return "Cancelling";
            }
            if (tz5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof jt5) {
            if (((jt5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof pr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(a06 a06Var, Throwable th) {
        CancellationException cancellationException;
        a06Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new nz5(a06Var.l(), th, a06Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof nl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == lnd.a) {
                return false;
            }
            if (N == lnd.b) {
                return true;
            }
        } while (N == lnd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        pr2 pr2Var;
        do {
            N = N(v(), obj);
            if (N == lnd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof pr2) {
                    pr2Var = (pr2) obj;
                } else {
                    pr2Var = null;
                }
                if (pr2Var != null) {
                    th = pr2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == lnd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ys7 ys7Var, Throwable th) {
        ys7Var.c(new pb6(4), 4);
        Object f = ys7Var.f();
        f.getClass();
        hi6 hi6Var = (hi6) f;
        ?? r1 = 0;
        while (!hi6Var.equals(ys7Var)) {
            if ((hi6Var instanceof qz5) && ((qz5) hi6Var).k()) {
                try {
                    ((qz5) hi6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        wse.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + hi6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            hi6Var = hi6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(u44 u44Var) {
        it5 it5Var;
        ?? hi6Var = new hi6();
        if (u44Var.a) {
            it5Var = hi6Var;
        } else {
            it5Var = new it5(hi6Var);
        }
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            a06 a06Var = this;
            u44 u44Var2 = u44Var;
            if (unsafe.compareAndSwapObject(a06Var, j, u44Var2, it5Var) || unsafe.getObjectVolatile(a06Var, j) != u44Var2) {
                return;
            }
            this = a06Var;
            u44Var = u44Var2;
        }
    }

    public final void J(qz5 qz5Var) {
        qz5 qz5Var2;
        a06 a06Var;
        hi6 hi6Var = new hi6();
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(hi6Var, hi6.b, qz5Var);
        long j = hi6.a;
        unsafe.putObjectVolatile(hi6Var, j, qz5Var);
        loop0: while (true) {
            if (qz5Var.f() != qz5Var) {
                qz5Var2 = qz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                qz5Var2 = qz5Var;
                if (unsafe2.compareAndSwapObject(qz5Var2, hi6.a, qz5Var, hi6Var)) {
                    hi6Var.e(qz5Var2);
                    break loop0;
                }
                a06Var = this;
                qz5Var = qz5Var2;
                if (unsafe2.getObjectVolatile(qz5Var2, j) != qz5Var2) {
                    break;
                }
                this = a06Var;
            }
            this = a06Var;
        }
        hi6 g = qz5Var2.g();
        while (true) {
            Unsafe unsafe3 = rx.a;
            long j2 = b;
            a06 a06Var2 = this;
            if (unsafe3.compareAndSwapObject(a06Var2, j2, qz5Var2, g) || unsafe3.getObjectVolatile(a06Var2, j2) != qz5Var2) {
                return;
            }
            this = a06Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof u44;
        long j = b;
        if (z) {
            if (((u44) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                a06 a06Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(a06Var, b, obj2, lnd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(a06Var, j) == obj2) {
                    this = a06Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            a06 a06Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof it5) {
                ys7 ys7Var = ((it5) obj3).a;
                do {
                    a06 a06Var3 = a06Var2;
                    unsafe = rx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(a06Var3, b, obj4, ys7Var);
                    a06Var2 = a06Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(a06Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        kt5 kt5Var;
        tz5 tz5Var;
        pr2 pr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof jt5)) {
            return lnd.a;
        }
        if (((obj instanceof u44) || (obj instanceof qz5)) && !(obj instanceof ni2) && !(obj2 instanceof pr2)) {
            jt5 jt5Var = (jt5) obj;
            if (obj2 instanceof jt5) {
                kt5Var = new kt5((jt5) obj2);
            } else {
                kt5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                long j2 = b;
                a06 a06Var = this;
                if (unsafe2.compareAndSwapObject(a06Var, j2, jt5Var, kt5Var)) {
                    a06Var.G(obj2);
                    a06Var.n(jt5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(a06Var, j2) != jt5Var) {
                    return lnd.c;
                } else {
                    this = a06Var;
                }
            }
        } else {
            a06 a06Var2 = this;
            jt5 jt5Var2 = (jt5) obj;
            ys7 u = a06Var2.u(jt5Var2);
            if (u == null) {
                return lnd.c;
            }
            Throwable th = null;
            if (jt5Var2 instanceof tz5) {
                tz5Var = (tz5) jt5Var2;
            } else {
                tz5Var = null;
            }
            if (tz5Var == null) {
                tz5Var = new tz5(u, null);
            }
            tz5 tz5Var2 = tz5Var;
            synchronized (tz5Var2) {
                if (tz5Var2.e()) {
                    return lnd.a;
                }
                rx.a.putIntVolatile(tz5Var2, tz5.c, 1);
                if (tz5Var2 != jt5Var2) {
                    do {
                        unsafe = rx.a;
                        j = b;
                        a06 a06Var3 = a06Var2;
                        a06Var2 = a06Var3;
                        if (!unsafe.compareAndSwapObject(a06Var3, j, jt5Var2, tz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(a06Var2, j) == jt5Var2);
                    return lnd.c;
                }
                boolean d = tz5Var2.d();
                if (obj2 instanceof pr2) {
                    pr2Var = (pr2) obj2;
                } else {
                    pr2Var = null;
                }
                if (pr2Var != null) {
                    tz5Var2.a(pr2Var.a);
                }
                Throwable c2 = tz5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    a06Var2.F(u, th);
                }
                ni2 E = E(u);
                if (E != null && a06Var2.O(tz5Var2, E, obj2)) {
                    return lnd.b;
                }
                u.c(new pb6(2), 2);
                ni2 E2 = E(u);
                if (E2 != null && a06Var2.O(tz5Var2, E2, obj2)) {
                    return lnd.b;
                }
                return a06Var2.p(tz5Var2, obj2);
            }
        }
    }

    public final boolean O(tz5 tz5Var, ni2 ni2Var, Object obj) {
        while (tye.c(ni2Var.e, false, new sz5(this, tz5Var, ni2Var, obj)) == zs7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final mi2 attachChild(pi2 pi2Var) {
        a06 a06Var;
        pr2 pr2Var;
        pr2 pr2Var2;
        ni2 ni2Var = new ni2(pi2Var);
        ni2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        a06Var = this;
                        if (unsafe.compareAndSwapObject(a06Var, j, v, ni2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(a06Var, j) == v) {
                            this = a06Var;
                        }
                    }
                } else {
                    a06Var = this;
                    a06Var.I(u44Var);
                }
                this = a06Var;
            } else {
                a06Var = this;
                boolean z = v instanceof jt5;
                zs7 zs7Var = zs7.a;
                Throwable th = null;
                if (z) {
                    ys7 b2 = ((jt5) v).b();
                    if (b2 == null) {
                        a06Var.J((qz5) v);
                        this = a06Var;
                    } else if (!b2.c(ni2Var, 7)) {
                        boolean c2 = b2.c(ni2Var, 3);
                        Object v2 = a06Var.v();
                        if (v2 instanceof tz5) {
                            th = ((tz5) v2).c();
                        } else {
                            if (v2 instanceof pr2) {
                                pr2Var2 = (pr2) v2;
                            } else {
                                pr2Var2 = null;
                            }
                            if (pr2Var2 != null) {
                                th = pr2Var2.a;
                            }
                        }
                        ni2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return zs7Var;
                    }
                } else {
                    Object v3 = a06Var.v();
                    if (v3 instanceof pr2) {
                        pr2Var = (pr2) v3;
                    } else {
                        pr2Var = null;
                    }
                    if (pr2Var != null) {
                        th = pr2Var.a;
                    }
                    ni2Var.l(th);
                    return zs7Var;
                }
            }
        }
        return ni2Var;
    }

    public final Object await(wy2 wy2Var) {
        return h(wy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new nz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return yle.a(this, iz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof tz5) {
            Throwable c2 = ((tz5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new nz5(concat, c2, this);
                }
                return cancellationException;
            }
            ea5.i(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof jt5)) {
            if (v instanceof pr2) {
                return M(this, ((pr2) v).a);
            }
            return new nz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ea5.i(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final zea getChildren() {
        return new ffa(new wz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        pr2 pr2Var;
        Object v = v();
        if (!(v instanceof jt5)) {
            if (v instanceof pr2) {
                pr2Var = (pr2) v;
            } else {
                pr2Var = null;
            }
            if (pr2Var == null) {
                return null;
            }
            return pr2Var.a;
        }
        xob.c("This job has not completed yet");
        return null;
    }

    @Override
    public final iz2 getKey() {
        return tj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof jt5)) {
                if (!(v instanceof pr2)) {
                    return lnd.a(v);
                }
                throw ((pr2) v).a;
            }
        } while (K(v) < 0);
        rz5 rz5Var = new rz5(hye.a(wy2Var), this);
        rz5Var.s();
        rz5Var.v(new rb1(tye.c(this, true, new el9(rz5Var)), (byte) 2));
        return rz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a06.i(java.lang.Object):boolean");
    }

    @Override
    public final gr3 invokeOnCompletion(boolean z, boolean z2, vu4 vu4Var) {
        qz5 tx5Var;
        if (z) {
            tx5Var = new sx5(vu4Var);
        } else {
            tx5Var = new tx5(vu4Var);
        }
        return z(z2, tx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof jt5) && ((jt5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof pr2)) {
            if (!(v instanceof tz5) || !((tz5) v).d()) {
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
    public final Object join(wy2 wy2Var) {
        Object v;
        vgc vgcVar;
        do {
            v = v();
            boolean z = v instanceof jt5;
            vgcVar = vgc.a;
            if (!z) {
                tye.a(wy2Var.getContext());
                return vgcVar;
            }
        } while (K(v) < 0);
        wb1 wb1Var = new wb1(1, hye.a(wy2Var));
        wb1Var.s();
        wb1Var.v(new rb1(tye.c(this, true, new fl9(wb1Var)), (byte) 2));
        Object q = wb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = vgcVar;
        }
        if (q == sz2Var) {
            return q;
        }
        return vgcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            mi2 mi2Var = (mi2) rx.a.getObjectVolatile(this, a);
            if (mi2Var != null && mi2Var != zs7.a) {
                if (!mi2Var.a(th) && !z) {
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
    public final jz2 minusKey(iz2 iz2Var) {
        return yle.b(this, iz2Var);
    }

    public final void n(jt5 jt5Var, Object obj) {
        pr2 pr2Var;
        Throwable th;
        Unsafe unsafe = rx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile((Object) this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, zs7.a);
        }
        ?? r1 = 0;
        if (obj instanceof pr2) {
            pr2Var = (pr2) obj;
        } else {
            pr2Var = null;
        }
        if (pr2Var != null) {
            th = pr2Var.a;
        } else {
            th = null;
        }
        if (jt5Var instanceof qz5) {
            try {
                ((qz5) jt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + jt5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        ys7 b2 = jt5Var.b();
        if (b2 != null) {
            b2.c(new pb6(1), 1);
            Object f = b2.f();
            f.getClass();
            hi6 hi6Var = (hi6) f;
            while (!hi6Var.equals(b2)) {
                if (hi6Var instanceof qz5) {
                    try {
                        ((qz5) hi6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            wse.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + hi6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                hi6Var = hi6Var.g();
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
        a06 a06Var = (a06) obj;
        Object v = a06Var.v();
        CancellationException cancellationException = null;
        if (v instanceof tz5) {
            th = ((tz5) v).c();
        } else if (v instanceof pr2) {
            th = ((pr2) v).a;
        } else if (!(v instanceof jt5)) {
            th = null;
        } else {
            ea5.i(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new nz5("Parent job is ".concat(L(v)), th, a06Var);
        }
        return cancellationException;
    }

    public final Object p(tz5 tz5Var, Object obj) {
        pr2 pr2Var;
        tz5 tz5Var2;
        Throwable th;
        Throwable r;
        kt5 kt5Var;
        a06 a06Var;
        tz5 tz5Var3;
        Throwable th2 = null;
        if (obj instanceof pr2) {
            pr2Var = (pr2) obj;
        } else {
            pr2Var = null;
        }
        if (pr2Var != null) {
            th2 = pr2Var.a;
        }
        synchronized (tz5Var) {
            try {
                tz5Var.d();
                ArrayList f = tz5Var.f(th2);
                r = r(tz5Var, f);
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
                                    wse.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        tz5Var2 = tz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                tz5Var2 = tz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new pr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            rx.a.compareAndSwapInt((pr2) obj, pr2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof jt5) {
            kt5Var = new kt5((jt5) obj);
        } else {
            kt5Var = obj;
        }
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            a06Var = this;
            tz5Var3 = tz5Var;
            if (unsafe.compareAndSwapObject(a06Var, j, tz5Var3, kt5Var) || unsafe.getObjectVolatile(a06Var, j) != tz5Var3) {
                break;
            }
            this = a06Var;
            tz5Var = tz5Var3;
        }
        a06Var.n(tz5Var3, obj);
        return obj;
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return yle.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof jt5)) {
            if (!(v instanceof pr2)) {
                return lnd.a(v);
            }
            throw ((pr2) v).a;
        }
        xob.c("This job has not completed yet");
        return null;
    }

    public final Throwable r(tz5 tz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!tz5Var.d()) {
                return null;
            }
            return new nz5(l(), null, this);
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
        if (th2 instanceof zzb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof zzb)) {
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
        return this instanceof mr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + kb3.a(this);
    }

    public final ys7 u(jt5 jt5Var) {
        ys7 b2 = jt5Var.b();
        if (b2 == null) {
            if (jt5Var instanceof u44) {
                return new hi6();
            }
            if (jt5Var instanceof qz5) {
                J((qz5) jt5Var);
                return null;
            }
            ea5.i(jt5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return rx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(mz5 mz5Var) {
        long j = a;
        zs7 zs7Var = zs7.a;
        if (mz5Var == null) {
            rx.a.putObjectVolatile(this, j, zs7Var);
            return;
        }
        mz5Var.start();
        mi2 attachChild = mz5Var.attachChild(this);
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof jt5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, zs7Var);
        }
    }

    public final defpackage.gr3 z(boolean r7, defpackage.qz5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a06.z(boolean, qz5):gr3");
    }

    @Override
    public final gr3 invokeOnCompletion(vu4 vu4Var) {
        return z(true, new tx5(vu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(qr2 qr2Var) {
        throw qr2Var;
    }
}
