package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class qz5 implements cz5, qi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = rx.a;
        b = unsafe.objectFieldOffset(qz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(qz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public qz5(boolean z) {
        u44 u44Var;
        if (z) {
            u44Var = vld.g;
        } else {
            u44Var = vld.f;
        }
        this._state$volatile = u44Var;
    }

    public static oi2 E(xh6 xh6Var) {
        while (xh6Var.i()) {
            xh6Var = xh6Var.h();
        }
        while (true) {
            xh6Var = xh6Var.g();
            if (!xh6Var.i()) {
                if (xh6Var instanceof oi2) {
                    return (oi2) xh6Var;
                }
                if (xh6Var instanceof lr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof jz5) {
            jz5 jz5Var = (jz5) obj;
            if (jz5Var.d()) {
                return "Cancelling";
            }
            if (jz5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof ct5) {
            if (((ct5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof pr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(qz5 qz5Var, Throwable th) {
        CancellationException cancellationException;
        qz5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new dz5(qz5Var.l(), th, qz5Var);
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
            if (N == vld.a) {
                return false;
            }
            if (N == vld.b) {
                return true;
            }
        } while (N == vld.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        pr2 pr2Var;
        do {
            N = N(v(), obj);
            if (N == vld.a) {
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
        } while (N == vld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lr7 lr7Var, Throwable th) {
        lr7Var.c(new fb6(4), 4);
        Object f = lr7Var.f();
        f.getClass();
        xh6 xh6Var = (xh6) f;
        ?? r1 = 0;
        while (!xh6Var.equals(lr7Var)) {
            if ((xh6Var instanceof gz5) && ((gz5) xh6Var).k()) {
                try {
                    ((gz5) xh6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        gre.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + xh6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            xh6Var = xh6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(u44 u44Var) {
        bt5 bt5Var;
        ?? xh6Var = new xh6();
        if (u44Var.a) {
            bt5Var = xh6Var;
        } else {
            bt5Var = new bt5(xh6Var);
        }
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            qz5 qz5Var = this;
            u44 u44Var2 = u44Var;
            if (unsafe.compareAndSwapObject(qz5Var, j, u44Var2, bt5Var) || unsafe.getObjectVolatile(qz5Var, j) != u44Var2) {
                return;
            }
            this = qz5Var;
            u44Var = u44Var2;
        }
    }

    public final void J(gz5 gz5Var) {
        gz5 gz5Var2;
        qz5 qz5Var;
        xh6 xh6Var = new xh6();
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(xh6Var, xh6.b, gz5Var);
        long j = xh6.a;
        unsafe.putObjectVolatile(xh6Var, j, gz5Var);
        loop0: while (true) {
            if (gz5Var.f() != gz5Var) {
                gz5Var2 = gz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                gz5Var2 = gz5Var;
                if (unsafe2.compareAndSwapObject(gz5Var2, xh6.a, gz5Var, xh6Var)) {
                    xh6Var.e(gz5Var2);
                    break loop0;
                }
                qz5Var = this;
                gz5Var = gz5Var2;
                if (unsafe2.getObjectVolatile(gz5Var2, j) != gz5Var2) {
                    break;
                }
                this = qz5Var;
            }
            this = qz5Var;
        }
        xh6 g = gz5Var2.g();
        while (true) {
            Unsafe unsafe3 = rx.a;
            long j2 = b;
            qz5 qz5Var2 = this;
            if (unsafe3.compareAndSwapObject(qz5Var2, j2, gz5Var2, g) || unsafe3.getObjectVolatile(qz5Var2, j2) != gz5Var2) {
                return;
            }
            this = qz5Var2;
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
                qz5 qz5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(qz5Var, b, obj2, vld.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(qz5Var, j) == obj2) {
                    this = qz5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            qz5 qz5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof bt5) {
                lr7 lr7Var = ((bt5) obj3).a;
                do {
                    qz5 qz5Var3 = qz5Var2;
                    unsafe = rx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(qz5Var3, b, obj4, lr7Var);
                    qz5Var2 = qz5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(qz5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        dt5 dt5Var;
        jz5 jz5Var;
        pr2 pr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof ct5)) {
            return vld.a;
        }
        if (((obj instanceof u44) || (obj instanceof gz5)) && !(obj instanceof oi2) && !(obj2 instanceof pr2)) {
            ct5 ct5Var = (ct5) obj;
            if (obj2 instanceof ct5) {
                dt5Var = new dt5((ct5) obj2);
            } else {
                dt5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                long j2 = b;
                qz5 qz5Var = this;
                if (unsafe2.compareAndSwapObject(qz5Var, j2, ct5Var, dt5Var)) {
                    qz5Var.G(obj2);
                    qz5Var.n(ct5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(qz5Var, j2) != ct5Var) {
                    return vld.c;
                } else {
                    this = qz5Var;
                }
            }
        } else {
            qz5 qz5Var2 = this;
            ct5 ct5Var2 = (ct5) obj;
            lr7 u = qz5Var2.u(ct5Var2);
            if (u == null) {
                return vld.c;
            }
            Throwable th = null;
            if (ct5Var2 instanceof jz5) {
                jz5Var = (jz5) ct5Var2;
            } else {
                jz5Var = null;
            }
            if (jz5Var == null) {
                jz5Var = new jz5(u, null);
            }
            jz5 jz5Var2 = jz5Var;
            synchronized (jz5Var2) {
                if (jz5Var2.e()) {
                    return vld.a;
                }
                rx.a.putIntVolatile(jz5Var2, jz5.c, 1);
                if (jz5Var2 != ct5Var2) {
                    do {
                        unsafe = rx.a;
                        j = b;
                        qz5 qz5Var3 = qz5Var2;
                        qz5Var2 = qz5Var3;
                        if (!unsafe.compareAndSwapObject(qz5Var3, j, ct5Var2, jz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(qz5Var2, j) == ct5Var2);
                    return vld.c;
                }
                boolean d = jz5Var2.d();
                if (obj2 instanceof pr2) {
                    pr2Var = (pr2) obj2;
                } else {
                    pr2Var = null;
                }
                if (pr2Var != null) {
                    jz5Var2.a(pr2Var.a);
                }
                Throwable c2 = jz5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    qz5Var2.F(u, th);
                }
                oi2 E = E(u);
                if (E != null && qz5Var2.O(jz5Var2, E, obj2)) {
                    return vld.b;
                }
                u.c(new fb6(2), 2);
                oi2 E2 = E(u);
                if (E2 != null && qz5Var2.O(jz5Var2, E2, obj2)) {
                    return vld.b;
                }
                return qz5Var2.p(jz5Var2, obj2);
            }
        }
    }

    public final boolean O(jz5 jz5Var, oi2 oi2Var, Object obj) {
        while (cxe.c(oi2Var.e, false, new iz5(this, jz5Var, oi2Var, obj)) == mr7.a) {
            oi2Var = E(oi2Var);
            if (oi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final ni2 attachChild(qi2 qi2Var) {
        qz5 qz5Var;
        pr2 pr2Var;
        pr2 pr2Var2;
        oi2 oi2Var = new oi2(qi2Var);
        oi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof u44) {
                u44 u44Var = (u44) v;
                if (u44Var.a) {
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j = b;
                        qz5Var = this;
                        if (unsafe.compareAndSwapObject(qz5Var, j, v, oi2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(qz5Var, j) == v) {
                            this = qz5Var;
                        }
                    }
                } else {
                    qz5Var = this;
                    qz5Var.I(u44Var);
                }
                this = qz5Var;
            } else {
                qz5Var = this;
                boolean z = v instanceof ct5;
                mr7 mr7Var = mr7.a;
                Throwable th = null;
                if (z) {
                    lr7 b2 = ((ct5) v).b();
                    if (b2 == null) {
                        qz5Var.J((gz5) v);
                        this = qz5Var;
                    } else if (!b2.c(oi2Var, 7)) {
                        boolean c2 = b2.c(oi2Var, 3);
                        Object v2 = qz5Var.v();
                        if (v2 instanceof jz5) {
                            th = ((jz5) v2).c();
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
                        oi2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return mr7Var;
                    }
                } else {
                    Object v3 = qz5Var.v();
                    if (v3 instanceof pr2) {
                        pr2Var = (pr2) v3;
                    } else {
                        pr2Var = null;
                    }
                    if (pr2Var != null) {
                        th = pr2Var.a;
                    }
                    oi2Var.l(th);
                    return mr7Var;
                }
            }
        }
        return oi2Var;
    }

    public final Object await(xy2 xy2Var) {
        return h(xy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new dz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof jz5) {
            Throwable c2 = ((jz5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new dz5(concat, c2, this);
                }
                return cancellationException;
            }
            w95.i(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof ct5)) {
            if (v instanceof pr2) {
                return M(this, ((pr2) v).a);
            }
            return new dz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            w95.i(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final sda getChildren() {
        return new yda(new mz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        pr2 pr2Var;
        Object v = v();
        if (!(v instanceof ct5)) {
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
        knb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final jz2 getKey() {
        return lj5.c;
    }

    public final Object h(xy2 xy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof ct5)) {
                if (!(v instanceof pr2)) {
                    return vld.a(v);
                }
                throw ((pr2) v).a;
            }
        } while (K(v) < 0);
        hz5 hz5Var = new hz5(qwe.a(xy2Var), this);
        hz5Var.s();
        hz5Var.v(new rb1(cxe.c(this, true, new yj9(hz5Var)), (byte) 2));
        return hz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.i(java.lang.Object):boolean");
    }

    @Override
    public final gr3 invokeOnCompletion(boolean z, boolean z2, nu4 nu4Var) {
        gz5 lx5Var;
        if (z) {
            lx5Var = new kx5(nu4Var);
        } else {
            lx5Var = new lx5(nu4Var);
        }
        return z(z2, lx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof ct5) && ((ct5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof pr2)) {
            if (!(v instanceof jz5) || !((jz5) v).d()) {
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
    public final Object join(xy2 xy2Var) {
        Object v;
        gfc gfcVar;
        do {
            v = v();
            boolean z = v instanceof ct5;
            gfcVar = gfc.a;
            if (!z) {
                cxe.a(xy2Var.getContext());
                return gfcVar;
            }
        } while (K(v) < 0);
        wb1 wb1Var = new wb1(1, qwe.a(xy2Var));
        wb1Var.s();
        wb1Var.v(new rb1(cxe.c(this, true, new zj9(wb1Var)), (byte) 2));
        Object q = wb1Var.q();
        tz2 tz2Var = tz2.a;
        if (q != tz2Var) {
            q = gfcVar;
        }
        if (q == tz2Var) {
            return q;
        }
        return gfcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            ni2 ni2Var = (ni2) rx.a.getObjectVolatile(this, a);
            if (ni2Var != null && ni2Var != mr7.a) {
                if (!ni2Var.a(th) && !z) {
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
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    public final void n(ct5 ct5Var, Object obj) {
        pr2 pr2Var;
        Throwable th;
        Unsafe unsafe = rx.a;
        long j = a;
        ni2 ni2Var = (ni2) unsafe.getObjectVolatile((Object) this, j);
        if (ni2Var != null) {
            ni2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, mr7.a);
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
        if (ct5Var instanceof gz5) {
            try {
                ((gz5) ct5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + ct5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        lr7 b2 = ct5Var.b();
        if (b2 != null) {
            b2.c(new fb6(1), 1);
            Object f = b2.f();
            f.getClass();
            xh6 xh6Var = (xh6) f;
            while (!xh6Var.equals(b2)) {
                if (xh6Var instanceof gz5) {
                    try {
                        ((gz5) xh6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            gre.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + xh6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                xh6Var = xh6Var.g();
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
        qz5 qz5Var = (qz5) obj;
        Object v = qz5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof jz5) {
            th = ((jz5) v).c();
        } else if (v instanceof pr2) {
            th = ((pr2) v).a;
        } else if (!(v instanceof ct5)) {
            th = null;
        } else {
            w95.i(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new dz5("Parent job is ".concat(L(v)), th, qz5Var);
        }
        return cancellationException;
    }

    public final Object p(jz5 jz5Var, Object obj) {
        pr2 pr2Var;
        jz5 jz5Var2;
        Throwable th;
        Throwable r;
        dt5 dt5Var;
        qz5 qz5Var;
        jz5 jz5Var3;
        Throwable th2 = null;
        if (obj instanceof pr2) {
            pr2Var = (pr2) obj;
        } else {
            pr2Var = null;
        }
        if (pr2Var != null) {
            th2 = pr2Var.a;
        }
        synchronized (jz5Var) {
            try {
                jz5Var.d();
                ArrayList f = jz5Var.f(th2);
                r = r(jz5Var, f);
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
                                    gre.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        jz5Var2 = jz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                jz5Var2 = jz5Var;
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
        if (obj instanceof ct5) {
            dt5Var = new dt5((ct5) obj);
        } else {
            dt5Var = obj;
        }
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            qz5Var = this;
            jz5Var3 = jz5Var;
            if (unsafe.compareAndSwapObject(qz5Var, j, jz5Var3, dt5Var) || unsafe.getObjectVolatile(qz5Var, j) != jz5Var3) {
                break;
            }
            this = qz5Var;
            jz5Var = jz5Var3;
        }
        qz5Var.n(jz5Var3, obj);
        return obj;
    }

    @Override
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof ct5)) {
            if (!(v instanceof pr2)) {
                return vld.a(v);
            }
            throw ((pr2) v).a;
        }
        knb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(jz5 jz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!jz5Var.d()) {
                return null;
            }
            return new dz5(l(), null, this);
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
        if (th2 instanceof jyb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof jyb)) {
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
        return (D() + '{' + L(v()) + '}') + '@' + lb3.a(this);
    }

    public final lr7 u(ct5 ct5Var) {
        lr7 b2 = ct5Var.b();
        if (b2 == null) {
            if (ct5Var instanceof u44) {
                return new xh6();
            }
            if (ct5Var instanceof gz5) {
                J((gz5) ct5Var);
                return null;
            }
            w95.i(ct5Var, "State should have list: ");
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

    public final void y(cz5 cz5Var) {
        long j = a;
        mr7 mr7Var = mr7.a;
        if (cz5Var == null) {
            rx.a.putObjectVolatile(this, j, mr7Var);
            return;
        }
        cz5Var.start();
        ni2 attachChild = cz5Var.attachChild(this);
        Unsafe unsafe = rx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof ct5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, mr7Var);
        }
    }

    public final defpackage.gr3 z(boolean r7, defpackage.gz5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz5.z(boolean, gz5):gr3");
    }

    @Override
    public final gr3 invokeOnCompletion(nu4 nu4Var) {
        return z(true, new lx5(nu4Var));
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
