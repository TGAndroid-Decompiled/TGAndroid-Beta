package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class oz5 implements az5, pi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = qx.a;
        b = unsafe.objectFieldOffset(oz5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(oz5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public oz5(boolean z) {
        t44 t44Var;
        if (z) {
            t44Var = vld.g;
        } else {
            t44Var = vld.f;
        }
        this._state$volatile = t44Var;
    }

    public static ni2 E(vh6 vh6Var) {
        while (vh6Var.i()) {
            vh6Var = vh6Var.h();
        }
        while (true) {
            vh6Var = vh6Var.g();
            if (!vh6Var.i()) {
                if (vh6Var instanceof ni2) {
                    return (ni2) vh6Var;
                }
                if (vh6Var instanceof kr7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof hz5) {
            hz5 hz5Var = (hz5) obj;
            if (hz5Var.d()) {
                return "Cancelling";
            }
            if (hz5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof at5) {
            if (((at5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof or2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(oz5 oz5Var, Throwable th) {
        CancellationException cancellationException;
        oz5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new bz5(oz5Var.l(), th, oz5Var);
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
        or2 or2Var;
        do {
            N = N(v(), obj);
            if (N == vld.a) {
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
        } while (N == vld.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(kr7 kr7Var, Throwable th) {
        kr7Var.c(new db6(4), 4);
        Object f = kr7Var.f();
        f.getClass();
        vh6 vh6Var = (vh6) f;
        ?? r1 = 0;
        while (!vh6Var.equals(kr7Var)) {
            if ((vh6Var instanceof ez5) && ((ez5) vh6Var).k()) {
                try {
                    ((ez5) vh6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        gre.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + vh6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            vh6Var = vh6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(t44 t44Var) {
        zs5 zs5Var;
        ?? vh6Var = new vh6();
        if (t44Var.a) {
            zs5Var = vh6Var;
        } else {
            zs5Var = new zs5(vh6Var);
        }
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            oz5 oz5Var = this;
            t44 t44Var2 = t44Var;
            if (unsafe.compareAndSwapObject(oz5Var, j, t44Var2, zs5Var) || unsafe.getObjectVolatile(oz5Var, j) != t44Var2) {
                return;
            }
            this = oz5Var;
            t44Var = t44Var2;
        }
    }

    public final void J(ez5 ez5Var) {
        ez5 ez5Var2;
        oz5 oz5Var;
        vh6 vh6Var = new vh6();
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(vh6Var, vh6.b, ez5Var);
        long j = vh6.a;
        unsafe.putObjectVolatile(vh6Var, j, ez5Var);
        loop0: while (true) {
            if (ez5Var.f() != ez5Var) {
                ez5Var2 = ez5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                ez5Var2 = ez5Var;
                if (unsafe2.compareAndSwapObject(ez5Var2, vh6.a, ez5Var, vh6Var)) {
                    vh6Var.e(ez5Var2);
                    break loop0;
                }
                oz5Var = this;
                ez5Var = ez5Var2;
                if (unsafe2.getObjectVolatile(ez5Var2, j) != ez5Var2) {
                    break;
                }
                this = oz5Var;
            }
            this = oz5Var;
        }
        vh6 g = ez5Var2.g();
        while (true) {
            Unsafe unsafe3 = qx.a;
            long j2 = b;
            oz5 oz5Var2 = this;
            if (unsafe3.compareAndSwapObject(oz5Var2, j2, ez5Var2, g) || unsafe3.getObjectVolatile(oz5Var2, j2) != ez5Var2) {
                return;
            }
            this = oz5Var2;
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
                oz5 oz5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(oz5Var, b, obj2, vld.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(oz5Var, j) == obj2) {
                    this = oz5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            oz5 oz5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof zs5) {
                kr7 kr7Var = ((zs5) obj3).a;
                do {
                    oz5 oz5Var3 = oz5Var2;
                    unsafe = qx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(oz5Var3, b, obj4, kr7Var);
                    oz5Var2 = oz5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(oz5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        bt5 bt5Var;
        hz5 hz5Var;
        or2 or2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof at5)) {
            return vld.a;
        }
        if (((obj instanceof t44) || (obj instanceof ez5)) && !(obj instanceof ni2) && !(obj2 instanceof or2)) {
            at5 at5Var = (at5) obj;
            if (obj2 instanceof at5) {
                bt5Var = new bt5((at5) obj2);
            } else {
                bt5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                long j2 = b;
                oz5 oz5Var = this;
                if (unsafe2.compareAndSwapObject(oz5Var, j2, at5Var, bt5Var)) {
                    oz5Var.G(obj2);
                    oz5Var.n(at5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(oz5Var, j2) != at5Var) {
                    return vld.c;
                } else {
                    this = oz5Var;
                }
            }
        } else {
            oz5 oz5Var2 = this;
            at5 at5Var2 = (at5) obj;
            kr7 u = oz5Var2.u(at5Var2);
            if (u == null) {
                return vld.c;
            }
            Throwable th = null;
            if (at5Var2 instanceof hz5) {
                hz5Var = (hz5) at5Var2;
            } else {
                hz5Var = null;
            }
            if (hz5Var == null) {
                hz5Var = new hz5(u, null);
            }
            hz5 hz5Var2 = hz5Var;
            synchronized (hz5Var2) {
                if (hz5Var2.e()) {
                    return vld.a;
                }
                qx.a.putIntVolatile(hz5Var2, hz5.c, 1);
                if (hz5Var2 != at5Var2) {
                    do {
                        unsafe = qx.a;
                        j = b;
                        oz5 oz5Var3 = oz5Var2;
                        oz5Var2 = oz5Var3;
                        if (!unsafe.compareAndSwapObject(oz5Var3, j, at5Var2, hz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(oz5Var2, j) == at5Var2);
                    return vld.c;
                }
                boolean d = hz5Var2.d();
                if (obj2 instanceof or2) {
                    or2Var = (or2) obj2;
                } else {
                    or2Var = null;
                }
                if (or2Var != null) {
                    hz5Var2.a(or2Var.a);
                }
                Throwable c2 = hz5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    oz5Var2.F(u, th);
                }
                ni2 E = E(u);
                if (E != null && oz5Var2.O(hz5Var2, E, obj2)) {
                    return vld.b;
                }
                u.c(new db6(2), 2);
                ni2 E2 = E(u);
                if (E2 != null && oz5Var2.O(hz5Var2, E2, obj2)) {
                    return vld.b;
                }
                return oz5Var2.p(hz5Var2, obj2);
            }
        }
    }

    public final boolean O(hz5 hz5Var, ni2 ni2Var, Object obj) {
        while (cxe.c(ni2Var.e, false, new gz5(this, hz5Var, ni2Var, obj)) == lr7.a) {
            ni2Var = E(ni2Var);
            if (ni2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final mi2 attachChild(pi2 pi2Var) {
        oz5 oz5Var;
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
                        oz5Var = this;
                        if (unsafe.compareAndSwapObject(oz5Var, j, v, ni2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(oz5Var, j) == v) {
                            this = oz5Var;
                        }
                    }
                } else {
                    oz5Var = this;
                    oz5Var.I(t44Var);
                }
                this = oz5Var;
            } else {
                oz5Var = this;
                boolean z = v instanceof at5;
                lr7 lr7Var = lr7.a;
                Throwable th = null;
                if (z) {
                    kr7 b2 = ((at5) v).b();
                    if (b2 == null) {
                        oz5Var.J((ez5) v);
                        this = oz5Var;
                    } else if (!b2.c(ni2Var, 7)) {
                        boolean c2 = b2.c(ni2Var, 3);
                        Object v2 = oz5Var.v();
                        if (v2 instanceof hz5) {
                            th = ((hz5) v2).c();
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
                        return lr7Var;
                    }
                } else {
                    Object v3 = oz5Var.v();
                    if (v3 instanceof or2) {
                        or2Var = (or2) v3;
                    } else {
                        or2Var = null;
                    }
                    if (or2Var != null) {
                        th = or2Var.a;
                    }
                    ni2Var.l(th);
                    return lr7Var;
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
            cancellationException = new bz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof hz5) {
            Throwable c2 = ((hz5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new bz5(concat, c2, this);
                }
                return cancellationException;
            }
            u95.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof at5)) {
            if (v instanceof or2) {
                return M(this, ((or2) v).a);
            }
            return new bz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            u95.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final rda getChildren() {
        return new xda(new kz5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        or2 or2Var;
        Object v = v();
        if (!(v instanceof at5)) {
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
        jnb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final iz2 getKey() {
        return jj5.c;
    }

    public final Object h(wy2 wy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof at5)) {
                if (!(v instanceof or2)) {
                    return vld.a(v);
                }
                throw ((or2) v).a;
            }
        } while (K(v) < 0);
        fz5 fz5Var = new fz5(qwe.a(wy2Var), this);
        fz5Var.s();
        fz5Var.v(new qb1(cxe.c(this, true, new xj9(fz5Var)), (byte) 2));
        return fz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz5.i(java.lang.Object):boolean");
    }

    @Override
    public final fr3 invokeOnCompletion(boolean z, boolean z2, lu4 lu4Var) {
        ez5 jx5Var;
        if (z) {
            jx5Var = new ix5(lu4Var);
        } else {
            jx5Var = new jx5(lu4Var);
        }
        return z(z2, jx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof at5) && ((at5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof or2)) {
            if (!(v instanceof hz5) || !((hz5) v).d()) {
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
        ffc ffcVar;
        do {
            v = v();
            boolean z = v instanceof at5;
            ffcVar = ffc.a;
            if (!z) {
                cxe.a(wy2Var.getContext());
                return ffcVar;
            }
        } while (K(v) < 0);
        vb1 vb1Var = new vb1(1, qwe.a(wy2Var));
        vb1Var.s();
        vb1Var.v(new qb1(cxe.c(this, true, new yj9(vb1Var)), (byte) 2));
        Object q = vb1Var.q();
        sz2 sz2Var = sz2.a;
        if (q != sz2Var) {
            q = ffcVar;
        }
        if (q == sz2Var) {
            return q;
        }
        return ffcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            mi2 mi2Var = (mi2) qx.a.getObjectVolatile(this, a);
            if (mi2Var != null && mi2Var != lr7.a) {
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
        return jke.b(this, iz2Var);
    }

    public final void n(at5 at5Var, Object obj) {
        or2 or2Var;
        Throwable th;
        Unsafe unsafe = qx.a;
        long j = a;
        mi2 mi2Var = (mi2) unsafe.getObjectVolatile((Object) this, j);
        if (mi2Var != null) {
            mi2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, lr7.a);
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
        if (at5Var instanceof ez5) {
            try {
                ((ez5) at5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + at5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        kr7 b2 = at5Var.b();
        if (b2 != null) {
            b2.c(new db6(1), 1);
            Object f = b2.f();
            f.getClass();
            vh6 vh6Var = (vh6) f;
            while (!vh6Var.equals(b2)) {
                if (vh6Var instanceof ez5) {
                    try {
                        ((ez5) vh6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            gre.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + vh6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                vh6Var = vh6Var.g();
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
        oz5 oz5Var = (oz5) obj;
        Object v = oz5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof hz5) {
            th = ((hz5) v).c();
        } else if (v instanceof or2) {
            th = ((or2) v).a;
        } else if (!(v instanceof at5)) {
            th = null;
        } else {
            u95.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new bz5("Parent job is ".concat(L(v)), th, oz5Var);
        }
        return cancellationException;
    }

    public final Object p(hz5 hz5Var, Object obj) {
        or2 or2Var;
        hz5 hz5Var2;
        Throwable th;
        Throwable r;
        bt5 bt5Var;
        oz5 oz5Var;
        hz5 hz5Var3;
        Throwable th2 = null;
        if (obj instanceof or2) {
            or2Var = (or2) obj;
        } else {
            or2Var = null;
        }
        if (or2Var != null) {
            th2 = or2Var.a;
        }
        synchronized (hz5Var) {
            try {
                hz5Var.d();
                ArrayList f = hz5Var.f(th2);
                r = r(hz5Var, f);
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
                        hz5Var2 = hz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                hz5Var2 = hz5Var;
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
        if (obj instanceof at5) {
            bt5Var = new bt5((at5) obj);
        } else {
            bt5Var = obj;
        }
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            oz5Var = this;
            hz5Var3 = hz5Var;
            if (unsafe.compareAndSwapObject(oz5Var, j, hz5Var3, bt5Var) || unsafe.getObjectVolatile(oz5Var, j) != hz5Var3) {
                break;
            }
            this = oz5Var;
            hz5Var = hz5Var3;
        }
        oz5Var.n(hz5Var3, obj);
        return obj;
    }

    @Override
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof at5)) {
            if (!(v instanceof or2)) {
                return vld.a(v);
            }
            throw ((or2) v).a;
        }
        jnb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(hz5 hz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!hz5Var.d()) {
                return null;
            }
            return new bz5(l(), null, this);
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
        return this instanceof lr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + kb3.a(this);
    }

    public final kr7 u(at5 at5Var) {
        kr7 b2 = at5Var.b();
        if (b2 == null) {
            if (at5Var instanceof t44) {
                return new vh6();
            }
            if (at5Var instanceof ez5) {
                J((ez5) at5Var);
                return null;
            }
            u95.h(at5Var, "State should have list: ");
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

    public final void y(az5 az5Var) {
        long j = a;
        lr7 lr7Var = lr7.a;
        if (az5Var == null) {
            qx.a.putObjectVolatile(this, j, lr7Var);
            return;
        }
        az5Var.start();
        mi2 attachChild = az5Var.attachChild(this);
        Unsafe unsafe = qx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof at5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, lr7Var);
        }
    }

    public final defpackage.fr3 z(boolean r7, defpackage.ez5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz5.z(boolean, ez5):fr3");
    }

    @Override
    public final fr3 invokeOnCompletion(lu4 lu4Var) {
        return z(true, new jx5(lu4Var));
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
