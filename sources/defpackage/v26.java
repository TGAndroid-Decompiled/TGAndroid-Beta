package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class v26 implements h26, ui2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ny.a;
        b = unsafe.objectFieldOffset(v26.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(v26.class.getDeclaredField("_parentHandle$volatile"));
    }

    public v26(boolean z) {
        v54 v54Var;
        if (z) {
            v54Var = ycg.g;
        } else {
            v54Var = ycg.f;
        }
        this._state$volatile = v54Var;
    }

    public static si2 E(rk6 rk6Var) {
        while (rk6Var.i()) {
            rk6Var = rk6Var.h();
        }
        while (true) {
            rk6Var = rk6Var.g();
            if (!rk6Var.i()) {
                if (rk6Var instanceof si2) {
                    return (si2) rk6Var;
                }
                if (rk6Var instanceof ev7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof o26) {
            o26 o26Var = (o26) obj;
            if (o26Var.d()) {
                return "Cancelling";
            }
            if (o26Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof xv5) {
            if (((xv5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof ur2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(v26 v26Var, Throwable th) {
        CancellationException cancellationException;
        v26Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new i26(v26Var.l(), th, v26Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof qm0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == ycg.a) {
                return false;
            }
            if (N == ycg.b) {
                return true;
            }
        } while (N == ycg.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        ur2 ur2Var;
        do {
            N = N(v(), obj);
            if (N == ycg.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof ur2) {
                    ur2Var = (ur2) obj;
                } else {
                    ur2Var = null;
                }
                if (ur2Var != null) {
                    th = ur2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == ycg.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ev7 ev7Var, Throwable th) {
        ev7Var.c(new be6(4), 4);
        Object f = ev7Var.f();
        f.getClass();
        rk6 rk6Var = (rk6) f;
        ?? r1 = 0;
        while (!rk6Var.equals(ev7Var)) {
            if ((rk6Var instanceof l26) && ((l26) rk6Var).k()) {
                try {
                    ((l26) rk6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        dkh.a(r1, th2);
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

    public final void I(v54 v54Var) {
        wv5 wv5Var;
        ?? rk6Var = new rk6();
        if (v54Var.a) {
            wv5Var = rk6Var;
        } else {
            wv5Var = new wv5(rk6Var);
        }
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            v26 v26Var = this;
            v54 v54Var2 = v54Var;
            if (unsafe.compareAndSwapObject(v26Var, j, v54Var2, wv5Var) || unsafe.getObjectVolatile(v26Var, j) != v54Var2) {
                return;
            }
            this = v26Var;
            v54Var = v54Var2;
        }
    }

    public final void J(l26 l26Var) {
        l26 l26Var2;
        v26 v26Var;
        rk6 rk6Var = new rk6();
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(rk6Var, rk6.b, l26Var);
        long j = rk6.a;
        unsafe.putObjectVolatile(rk6Var, j, l26Var);
        loop0: while (true) {
            if (l26Var.f() != l26Var) {
                l26Var2 = l26Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                l26Var2 = l26Var;
                if (unsafe2.compareAndSwapObject(l26Var2, rk6.a, l26Var, rk6Var)) {
                    rk6Var.e(l26Var2);
                    break loop0;
                }
                v26Var = this;
                l26Var = l26Var2;
                if (unsafe2.getObjectVolatile(l26Var2, j) != l26Var2) {
                    break;
                }
                this = v26Var;
            }
            this = v26Var;
        }
        rk6 g = l26Var2.g();
        while (true) {
            Unsafe unsafe3 = ny.a;
            long j2 = b;
            v26 v26Var2 = this;
            if (unsafe3.compareAndSwapObject(v26Var2, j2, l26Var2, g) || unsafe3.getObjectVolatile(v26Var2, j2) != l26Var2) {
                return;
            }
            this = v26Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof v54;
        long j = b;
        if (z) {
            if (((v54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                v26 v26Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(v26Var, b, obj2, ycg.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(v26Var, j) == obj2) {
                    this = v26Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            v26 v26Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof wv5) {
                ev7 ev7Var = ((wv5) obj3).a;
                do {
                    v26 v26Var3 = v26Var2;
                    unsafe = ny.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(v26Var3, b, obj4, ev7Var);
                    v26Var2 = v26Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(v26Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        yv5 yv5Var;
        o26 o26Var;
        ur2 ur2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof xv5)) {
            return ycg.a;
        }
        if (((obj instanceof v54) || (obj instanceof l26)) && !(obj instanceof si2) && !(obj2 instanceof ur2)) {
            xv5 xv5Var = (xv5) obj;
            if (obj2 instanceof xv5) {
                yv5Var = new yv5((xv5) obj2);
            } else {
                yv5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                long j2 = b;
                v26 v26Var = this;
                if (unsafe2.compareAndSwapObject(v26Var, j2, xv5Var, yv5Var)) {
                    v26Var.G(obj2);
                    v26Var.n(xv5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(v26Var, j2) != xv5Var) {
                    return ycg.c;
                } else {
                    this = v26Var;
                }
            }
        } else {
            v26 v26Var2 = this;
            xv5 xv5Var2 = (xv5) obj;
            ev7 u = v26Var2.u(xv5Var2);
            if (u == null) {
                return ycg.c;
            }
            Throwable th = null;
            if (xv5Var2 instanceof o26) {
                o26Var = (o26) xv5Var2;
            } else {
                o26Var = null;
            }
            if (o26Var == null) {
                o26Var = new o26(u, null);
            }
            o26 o26Var2 = o26Var;
            synchronized (o26Var2) {
                if (o26Var2.e()) {
                    return ycg.a;
                }
                ny.a.putIntVolatile(o26Var2, o26.c, 1);
                if (o26Var2 != xv5Var2) {
                    do {
                        unsafe = ny.a;
                        j = b;
                        v26 v26Var3 = v26Var2;
                        v26Var2 = v26Var3;
                        if (!unsafe.compareAndSwapObject(v26Var3, j, xv5Var2, o26Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(v26Var2, j) == xv5Var2);
                    return ycg.c;
                }
                boolean d = o26Var2.d();
                if (obj2 instanceof ur2) {
                    ur2Var = (ur2) obj2;
                } else {
                    ur2Var = null;
                }
                if (ur2Var != null) {
                    o26Var2.a(ur2Var.a);
                }
                Throwable c2 = o26Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    v26Var2.F(u, th);
                }
                si2 E = E(u);
                if (E != null && v26Var2.O(o26Var2, E, obj2)) {
                    return ycg.b;
                }
                u.c(new be6(2), 2);
                si2 E2 = E(u);
                if (E2 != null && v26Var2.O(o26Var2, E2, obj2)) {
                    return ycg.b;
                }
                return v26Var2.p(o26Var2, obj2);
            }
        }
    }

    public final boolean O(o26 o26Var, si2 si2Var, Object obj) {
        while (tph.c(si2Var.e, false, new n26(this, o26Var, si2Var, obj)) == fv7.a) {
            si2Var = E(si2Var);
            if (si2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final ri2 attachChild(ui2 ui2Var) {
        v26 v26Var;
        ur2 ur2Var;
        ur2 ur2Var2;
        si2 si2Var = new si2(ui2Var);
        si2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v54) {
                v54 v54Var = (v54) v;
                if (v54Var.a) {
                    while (true) {
                        Unsafe unsafe = ny.a;
                        long j = b;
                        v26Var = this;
                        if (unsafe.compareAndSwapObject(v26Var, j, v, si2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(v26Var, j) == v) {
                            this = v26Var;
                        }
                    }
                } else {
                    v26Var = this;
                    v26Var.I(v54Var);
                }
                this = v26Var;
            } else {
                v26Var = this;
                boolean z = v instanceof xv5;
                fv7 fv7Var = fv7.a;
                Throwable th = null;
                if (z) {
                    ev7 b2 = ((xv5) v).b();
                    if (b2 == null) {
                        v26Var.J((l26) v);
                        this = v26Var;
                    } else if (!b2.c(si2Var, 7)) {
                        boolean c2 = b2.c(si2Var, 3);
                        Object v2 = v26Var.v();
                        if (v2 instanceof o26) {
                            th = ((o26) v2).c();
                        } else {
                            if (v2 instanceof ur2) {
                                ur2Var2 = (ur2) v2;
                            } else {
                                ur2Var2 = null;
                            }
                            if (ur2Var2 != null) {
                                th = ur2Var2.a;
                            }
                        }
                        si2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return fv7Var;
                    }
                } else {
                    Object v3 = v26Var.v();
                    if (v3 instanceof ur2) {
                        ur2Var = (ur2) v3;
                    } else {
                        ur2Var = null;
                    }
                    if (ur2Var != null) {
                        th = ur2Var.a;
                    }
                    si2Var.l(th);
                    return fv7Var;
                }
            }
        }
        return si2Var;
    }

    public final Object await(uy2 uy2Var) {
        return h(uy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new i26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof o26) {
            Throwable c2 = ((o26) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new i26(concat, c2, this);
                }
                return cancellationException;
            }
            ua5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof xv5)) {
            if (v instanceof ur2) {
                return M(this, ((ur2) v).a);
            }
            return new i26(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ua5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final iga getChildren() {
        return new rga(new r26(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        ur2 ur2Var;
        Object v = v();
        if (!(v instanceof xv5)) {
            if (v instanceof ur2) {
                ur2Var = (ur2) v;
            } else {
                ur2Var = null;
            }
            if (ur2Var == null) {
                return null;
            }
            return ur2Var.a;
        }
        vce.b("This job has not completed yet");
        return null;
    }

    @Override
    public final gz2 getKey() {
        return gn7.b;
    }

    public final Object h(uy2 uy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof xv5)) {
                if (!(v instanceof ur2)) {
                    return ycg.a(v);
                }
                throw ((ur2) v).a;
            }
        } while (K(v) < 0);
        m26 m26Var = new m26(dph.a(uy2Var), this);
        m26Var.s();
        m26Var.v(new gc1(tph.c(this, true, new pm9(m26Var)), (byte) 2));
        return m26Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v26.i(java.lang.Object):boolean");
    }

    @Override
    public final ts3 invokeOnCompletion(boolean z, boolean z2, ww4 ww4Var) {
        l26 n06Var;
        if (z) {
            n06Var = new m06(ww4Var);
        } else {
            n06Var = new n06(ww4Var);
        }
        return z(z2, n06Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof xv5) && ((xv5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof ur2)) {
            if (!(v instanceof o26) || !((o26) v).d()) {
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
    public final Object join(uy2 uy2Var) {
        Object v;
        j4f j4fVar;
        do {
            v = v();
            boolean z = v instanceof xv5;
            j4fVar = j4f.a;
            if (!z) {
                tph.a(uy2Var.getContext());
                return j4fVar;
            }
        } while (K(v) < 0);
        lc1 lc1Var = new lc1(1, dph.a(uy2Var));
        lc1Var.s();
        lc1Var.v(new gc1(tph.c(this, true, new qm9(lc1Var)), (byte) 2));
        Object q = lc1Var.q();
        qz2 qz2Var = qz2.a;
        if (q != qz2Var) {
            q = j4fVar;
        }
        if (q == qz2Var) {
            return q;
        }
        return j4fVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            ri2 ri2Var = (ri2) ny.a.getObjectVolatile(this, a);
            if (ri2Var != null && ri2Var != fv7.a) {
                if (!ri2Var.a(th) && !z) {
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
    public final hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    public final void n(xv5 xv5Var, Object obj) {
        ur2 ur2Var;
        Throwable th;
        Unsafe unsafe = ny.a;
        long j = a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile((Object) this, j);
        if (ri2Var != null) {
            ri2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, fv7.a);
        }
        ?? r1 = 0;
        if (obj instanceof ur2) {
            ur2Var = (ur2) obj;
        } else {
            ur2Var = null;
        }
        if (ur2Var != null) {
            th = ur2Var.a;
        } else {
            th = null;
        }
        if (xv5Var instanceof l26) {
            try {
                ((l26) xv5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + xv5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        ev7 b2 = xv5Var.b();
        if (b2 != null) {
            b2.c(new be6(1), 1);
            Object f = b2.f();
            f.getClass();
            rk6 rk6Var = (rk6) f;
            while (!rk6Var.equals(b2)) {
                if (rk6Var instanceof l26) {
                    try {
                        ((l26) rk6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            dkh.a(r1, th3);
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
        v26 v26Var = (v26) obj;
        Object v = v26Var.v();
        CancellationException cancellationException = null;
        if (v instanceof o26) {
            th = ((o26) v).c();
        } else if (v instanceof ur2) {
            th = ((ur2) v).a;
        } else if (!(v instanceof xv5)) {
            th = null;
        } else {
            ua5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new i26("Parent job is ".concat(L(v)), th, v26Var);
        }
        return cancellationException;
    }

    public final Object p(o26 o26Var, Object obj) {
        ur2 ur2Var;
        o26 o26Var2;
        Throwable th;
        Throwable r;
        yv5 yv5Var;
        v26 v26Var;
        o26 o26Var3;
        Throwable th2 = null;
        if (obj instanceof ur2) {
            ur2Var = (ur2) obj;
        } else {
            ur2Var = null;
        }
        if (ur2Var != null) {
            th2 = ur2Var.a;
        }
        synchronized (o26Var) {
            try {
                o26Var.d();
                ArrayList f = o26Var.f(th2);
                r = r(o26Var, f);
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
                                    dkh.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        o26Var2 = o26Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                o26Var2 = o26Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ur2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ny.a.compareAndSwapInt((ur2) obj, ur2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof xv5) {
            yv5Var = new yv5((xv5) obj);
        } else {
            yv5Var = obj;
        }
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            v26Var = this;
            o26Var3 = o26Var;
            if (unsafe.compareAndSwapObject(v26Var, j, o26Var3, yv5Var) || unsafe.getObjectVolatile(v26Var, j) != o26Var3) {
                break;
            }
            this = v26Var;
            o26Var = o26Var3;
        }
        v26Var.n(o26Var3, obj);
        return obj;
    }

    @Override
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof xv5)) {
            if (!(v instanceof ur2)) {
                return ycg.a(v);
            }
            throw ((ur2) v).a;
        }
        vce.b("This job has not completed yet");
        return null;
    }

    public final Throwable r(o26 o26Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!o26Var.d()) {
                return null;
            }
            return new i26(l(), null, this);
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
        if (th2 instanceof sne) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof sne)) {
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
        return this instanceof rr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + lb3.a(this);
    }

    public final ev7 u(xv5 xv5Var) {
        ev7 b2 = xv5Var.b();
        if (b2 == null) {
            if (xv5Var instanceof v54) {
                return new rk6();
            }
            if (xv5Var instanceof l26) {
                J((l26) xv5Var);
                return null;
            }
            ua5.j(xv5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ny.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(h26 h26Var) {
        long j = a;
        fv7 fv7Var = fv7.a;
        if (h26Var == null) {
            ny.a.putObjectVolatile(this, j, fv7Var);
            return;
        }
        h26Var.start();
        ri2 attachChild = h26Var.attachChild(this);
        Unsafe unsafe = ny.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof xv5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, fv7Var);
        }
    }

    public final defpackage.ts3 z(boolean r7, defpackage.l26 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v26.z(boolean, l26):ts3");
    }

    @Override
    public final ts3 invokeOnCompletion(ww4 ww4Var) {
        return z(true, new n06(ww4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(vr2 vr2Var) {
        throw vr2Var;
    }
}
