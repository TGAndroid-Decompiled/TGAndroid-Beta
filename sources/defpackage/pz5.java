package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class pz5 implements bz5, pi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = qx.a;
        b = unsafe.objectFieldOffset(pz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(pz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public pz5(boolean z) {
        t44 t44Var;
        if (z) {
            t44Var = wld.g;
        } else {
            t44Var = wld.f;
        }
        this._state$volatile = t44Var;
    }

    public static ni2 E(wh6 wh6Var) {
        while (wh6Var.i()) {
            wh6Var = wh6Var.h();
        }
        while (true) {
            wh6Var = wh6Var.g();
            if (!wh6Var.i()) {
                if (wh6Var instanceof ni2) {
                    return (ni2) wh6Var;
                }
                if (wh6Var instanceof lr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof iz5) {
            iz5 iz5Var = (iz5) obj;
            if (iz5Var.d()) {
                return "Cancelling";
            }
            if (iz5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof bt5) {
            if (((bt5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof or2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(pz5 pz5Var, Throwable th) {
        CancellationException cancellationException;
        pz5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new cz5(pz5Var.l(), th, pz5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof ml0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wld.a) {
                return false;
            }
            if (N == wld.b) {
                return true;
            }
        } while (N == wld.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        or2 or2Var;
        do {
            N = N(v(), obj);
            if (N == wld.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof or2) {
                    or2Var = (or2) obj;
                } else {
                    or2Var = null;
                }
                if (or2Var != null) {
                    th = or2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == wld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lr7 lr7Var, Throwable th) {
        lr7Var.c(new eb6(4), 4);
        Object f = lr7Var.f();
        f.getClass();
        wh6 wh6Var = (wh6) f;
        ?? r1 = 0;
        while (!wh6Var.equals(lr7Var)) {
            if ((wh6Var instanceof fz5) && ((fz5) wh6Var).k()) {
                try {
                    ((fz5) wh6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        hre.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + wh6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            wh6Var = wh6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(t44 t44Var) {
        at5 at5Var;
        ?? wh6Var = new wh6();
        if (t44Var.a) {
            at5Var = wh6Var;
        } else {
            at5Var = new at5(wh6Var);
        }
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            pz5 pz5Var = this;
            t44 t44Var2 = t44Var;
            if (unsafe.compareAndSwapObject(pz5Var, j, t44Var2, at5Var) || unsafe.getObjectVolatile(pz5Var, j) != t44Var2) {
                return;
            }
            this = pz5Var;
            t44Var = t44Var2;
        }
    }

    public final void J(fz5 fz5Var) {
        fz5 fz5Var2;
        pz5 pz5Var;
        wh6 wh6Var = new wh6();
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(wh6Var, wh6.b, fz5Var);
        long j = wh6.a;
        unsafe.putObjectVolatile(wh6Var, j, fz5Var);
        loop0: while (true) {
            if (fz5Var.f() != fz5Var) {
                fz5Var2 = fz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                fz5Var2 = fz5Var;
                if (unsafe2.compareAndSwapObject(fz5Var2, wh6.a, fz5Var, wh6Var)) {
                    wh6Var.e(fz5Var2);
                    break loop0;
                }
                pz5Var = this;
                fz5Var = fz5Var2;
                if (unsafe2.getObjectVolatile(fz5Var2, j) != fz5Var2) {
                    break;
                }
                this = pz5Var;
            }
            this = pz5Var;
        }
        wh6 g = fz5Var2.g();
        while (true) {
            Unsafe unsafe3 = qx.a;
            long j2 = b;
            pz5 pz5Var2 = this;
            if (unsafe3.compareAndSwapObject(pz5Var2, j2, fz5Var2, g) || unsafe3.getObjectVolatile(pz5Var2, j2) != fz5Var2) {
                return;
            }
            this = pz5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof t44;
        long j = b;
        if (z) {
            if (((t44) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                pz5 pz5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(pz5Var, b, obj2, wld.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(pz5Var, j) == obj2) {
                    this = pz5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            pz5 pz5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof at5) {
                lr7 lr7Var = ((at5) obj3).a;
                do {
                    pz5 pz5Var3 = pz5Var2;
                    unsafe = qx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(pz5Var3, b, obj4, lr7Var);
                    pz5Var2 = pz5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(pz5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        ct5 ct5Var;
        iz5 iz5Var;
        or2 or2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof bt5)) {
            return wld.a;
        }
        if (((obj instanceof t44) || (obj instanceof fz5)) && !(obj instanceof ni2) && !(obj2 instanceof or2)) {
            bt5 bt5Var = (bt5) obj;
            if (obj2 instanceof bt5) {
                ct5Var = new ct5((bt5) obj2);
            } else {
                ct5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                long j2 = b;
                pz5 pz5Var = this;
                if (unsafe2.compareAndSwapObject(pz5Var, j2, bt5Var, ct5Var)) {
                    pz5Var.G(obj2);
                    pz5Var.n(bt5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(pz5Var, j2) != bt5Var) {
                    return wld.c;
                } else {
                    this = pz5Var;
                }
            }
        } else {
            pz5 pz5Var2 = this;
            bt5 bt5Var2 = (bt5) obj;
            lr7 u = pz5Var2.u(bt5Var2);
            if (u == null) {
                return wld.c;
            }
            Throwable th = null;
            if (bt5Var2 instanceof iz5) {
                iz5Var = (iz5) bt5Var2;
            } else {
                iz5Var = null;
            }
            if (iz5Var == null) {
                iz5Var = new iz5(u, null);
            }
            iz5 iz5Var2 = iz5Var;
            synchronized (iz5Var2) {
                if (iz5Var2.e()) {
                    return wld.a;
                }
                qx.a.putIntVolatile(iz5Var2, iz5.c, 1);
                if (iz5Var2 != bt5Var2) {
                    do {
                        unsafe = qx.a;
                        j = b;
                        pz5 pz5Var3 = pz5Var2;
                        pz5Var2 = pz5Var3;
                        if (!unsafe.compareAndSwapObject(pz5Var3, j, bt5Var2, iz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(pz5Var2, j) == bt5Var2);
                    return wld.c;
                }
                boolean d = iz5Var2.d();
                if (obj2 instanceof or2) {
                    or2Var = (or2) obj2;
                } else {
                    or2Var = null;
                }
                if (or2Var != null) {
                    iz5Var2.a(or2Var.a);
                }
                Throwable c2 = iz5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    pz5Var2.F(u, th);
                }
                ni2 E = E(u);
                if (E != null && pz5Var2.O(iz5Var2, E, obj2)) {
                    return wld.b;
                }
                u.c(new eb6(2), 2);
                ni2 E2 = E(u);
                if (E2 != null && pz5Var2.O(iz5Var2, E2, obj2)) {
                    return wld.b;
                }
                return pz5Var2.p(iz5Var2, obj2);
            }
        }
    }

    public final boolean O(iz5 iz5Var, ni2 ni2Var, Object obj) {
        while (dxe.c(ni2Var.e, false, new hz5(this, iz5Var, ni2Var, obj)) == mr7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final mi2 attachChild(pi2 pi2Var) {
        pz5 pz5Var;
        or2 or2Var;
        or2 or2Var2;
        ni2 ni2Var = new ni2(pi2Var);
        ni2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof t44) {
                t44 t44Var = (t44) v;
                if (t44Var.a) {
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j = b;
                        pz5Var = this;
                        if (unsafe.compareAndSwapObject(pz5Var, j, v, ni2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(pz5Var, j) == v) {
                            this = pz5Var;
                        }
                    }
                } else {
                    pz5Var = this;
                    pz5Var.I(t44Var);
                }
                this = pz5Var;
            } else {
                pz5Var = this;
                boolean z = v instanceof bt5;
                mr7 mr7Var = mr7.a;
                Throwable th = null;
                if (z) {
                    lr7 b2 = ((bt5) v).b();
                    if (b2 == null) {
                        pz5Var.J((fz5) v);
                        this = pz5Var;
                    } else if (!b2.c(ni2Var, 7)) {
                        boolean c2 = b2.c(ni2Var, 3);
                        Object v2 = pz5Var.v();
                        if (v2 instanceof iz5) {
                            th = ((iz5) v2).c();
                        } else {
                            if (v2 instanceof or2) {
                                or2Var2 = (or2) v2;
                            } else {
                                or2Var2 = null;
                            }
                            if (or2Var2 != null) {
                                th = or2Var2.a;
                            }
                        }
                        ni2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return mr7Var;
                    }
                } else {
                    Object v3 = pz5Var.v();
                    if (v3 instanceof or2) {
                        or2Var = (or2) v3;
                    } else {
                        or2Var = null;
                    }
                    if (or2Var != null) {
                        th = or2Var.a;
                    }
                    ni2Var.l(th);
                    return mr7Var;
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
            cancellationException = new cz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, av4 av4Var) {
        return av4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return kke.a(this, iz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof iz5) {
            Throwable c2 = ((iz5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new cz5(concat, c2, this);
                }
                return cancellationException;
            }
            v95.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof bt5)) {
            if (v instanceof or2) {
                return M(this, ((or2) v).a);
            }
            return new cz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            v95.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final sda getChildren() {
        return new yda(new lz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        or2 or2Var;
        Object v = v();
        if (!(v instanceof bt5)) {
            if (v instanceof or2) {
                or2Var = (or2) v;
            } else {
                or2Var = null;
            }
            if (or2Var == null) {
                return null;
            }
            return or2Var.a;
        }
        knb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final iz2 getKey() {
        return kj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof bt5)) {
                if (!(v instanceof or2)) {
                    return wld.a(v);
                }
                throw ((or2) v).a;
            }
        } while (K(v) < 0);
        gz5 gz5Var = new gz5(rwe.a(wy2Var), this);
        gz5Var.s();
        gz5Var.v(new qb1(dxe.c(this, true, new yj9(gz5Var)), (byte) 2));
        return gz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz5.i(java.lang.Object):boolean");
    }

    @Override
    public final fr3 invokeOnCompletion(boolean z, boolean z2, mu4 mu4Var) {
        fz5 kx5Var;
        if (z) {
            kx5Var = new jx5(mu4Var);
        } else {
            kx5Var = new kx5(mu4Var);
        }
        return z(z2, kx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof bt5) && ((bt5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof or2)) {
            if (!(v instanceof iz5) || !((iz5) v).d()) {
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
        gfc gfcVar;
        do {
            v = v();
            boolean z = v instanceof bt5;
            gfcVar = gfc.a;
            if (!z) {
                dxe.a(wy2Var.getContext());
                return gfcVar;
            }
        } while (K(v) < 0);
        vb1 vb1Var = new vb1(1, rwe.a(wy2Var));
        vb1Var.s();
        vb1Var.v(new qb1(dxe.c(this, true, new zj9(vb1Var)), (byte) 2));
        Object q = vb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = gfcVar;
        }
        if (q == sz2Var) {
            return q;
        }
        return gfcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            mi2 mi2Var = (mi2) qx.a.getObjectVolatile(this, a);
            if (mi2Var != null && mi2Var != mr7.a) {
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
        return kke.b(this, iz2Var);
    }

    public final void n(bt5 bt5Var, Object obj) {
        or2 or2Var;
        Throwable th;
        Unsafe unsafe = qx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile((Object) this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, mr7.a);
        }
        ?? r1 = 0;
        if (obj instanceof or2) {
            or2Var = (or2) obj;
        } else {
            or2Var = null;
        }
        if (or2Var != null) {
            th = or2Var.a;
        } else {
            th = null;
        }
        if (bt5Var instanceof fz5) {
            try {
                ((fz5) bt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + bt5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        lr7 b2 = bt5Var.b();
        if (b2 != null) {
            b2.c(new eb6(1), 1);
            Object f = b2.f();
            f.getClass();
            wh6 wh6Var = (wh6) f;
            while (!wh6Var.equals(b2)) {
                if (wh6Var instanceof fz5) {
                    try {
                        ((fz5) wh6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            hre.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + wh6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                wh6Var = wh6Var.g();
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
        pz5 pz5Var = (pz5) obj;
        Object v = pz5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof iz5) {
            th = ((iz5) v).c();
        } else if (v instanceof or2) {
            th = ((or2) v).a;
        } else if (!(v instanceof bt5)) {
            th = null;
        } else {
            v95.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new cz5("Parent job is ".concat(L(v)), th, pz5Var);
        }
        return cancellationException;
    }

    public final Object p(iz5 iz5Var, Object obj) {
        or2 or2Var;
        iz5 iz5Var2;
        Throwable th;
        Throwable r;
        ct5 ct5Var;
        pz5 pz5Var;
        iz5 iz5Var3;
        Throwable th2 = null;
        if (obj instanceof or2) {
            or2Var = (or2) obj;
        } else {
            or2Var = null;
        }
        if (or2Var != null) {
            th2 = or2Var.a;
        }
        synchronized (iz5Var) {
            try {
                iz5Var.d();
                ArrayList f = iz5Var.f(th2);
                r = r(iz5Var, f);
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
                                    hre.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        iz5Var2 = iz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                iz5Var2 = iz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new or2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            qx.a.compareAndSwapInt((or2) obj, or2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof bt5) {
            ct5Var = new ct5((bt5) obj);
        } else {
            ct5Var = obj;
        }
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            pz5Var = this;
            iz5Var3 = iz5Var;
            if (unsafe.compareAndSwapObject(pz5Var, j, iz5Var3, ct5Var) || unsafe.getObjectVolatile(pz5Var, j) != iz5Var3) {
                break;
            }
            this = pz5Var;
            iz5Var = iz5Var3;
        }
        pz5Var.n(iz5Var3, obj);
        return obj;
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return kke.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof bt5)) {
            if (!(v instanceof or2)) {
                return wld.a(v);
            }
            throw ((or2) v).a;
        }
        knb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(iz5 iz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!iz5Var.d()) {
                return null;
            }
            return new cz5(l(), null, this);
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
        if (th2 instanceof kyb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof kyb)) {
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
        return this instanceof lr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + kb3.a(this);
    }

    public final lr7 u(bt5 bt5Var) {
        lr7 b2 = bt5Var.b();
        if (b2 == null) {
            if (bt5Var instanceof t44) {
                return new wh6();
            }
            if (bt5Var instanceof fz5) {
                J((fz5) bt5Var);
                return null;
            }
            v95.h(bt5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return qx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(bz5 bz5Var) {
        long j = a;
        mr7 mr7Var = mr7.a;
        if (bz5Var == null) {
            qx.a.putObjectVolatile(this, j, mr7Var);
            return;
        }
        bz5Var.start();
        mi2 attachChild = bz5Var.attachChild(this);
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof bt5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, mr7Var);
        }
    }

    public final defpackage.fr3 z(boolean r7, defpackage.fz5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz5.z(boolean, fz5):fr3");
    }

    @Override
    public final fr3 invokeOnCompletion(mu4 mu4Var) {
        return z(true, new kx5(mu4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(pr2 pr2Var) {
        throw pr2Var;
    }
}
