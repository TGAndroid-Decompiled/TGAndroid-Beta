package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class ox5 implements ax5, hi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = fy.a;
        b = unsafe.objectFieldOffset(ox5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(ox5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ox5(boolean z) {
        v34 v34Var;
        if (z) {
            v34Var = mid.g;
        } else {
            v34Var = mid.f;
        }
        this._state$volatile = v34Var;
    }

    public static fi2 E(uf6 uf6Var) {
        while (uf6Var.i()) {
            uf6Var = uf6Var.h();
        }
        while (true) {
            uf6Var = uf6Var.g();
            if (!uf6Var.i()) {
                if (uf6Var instanceof fi2) {
                    return (fi2) uf6Var;
                }
                if (uf6Var instanceof vo7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof hx5) {
            hx5 hx5Var = (hx5) obj;
            if (hx5Var.d()) {
                return "Cancelling";
            }
            if (hx5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof cr5) {
            if (((cr5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof er2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(ox5 ox5Var, Throwable th) {
        CancellationException cancellationException;
        ox5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new bx5(ox5Var.l(), th, ox5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof pl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == mid.a) {
                return false;
            }
            if (N == mid.b) {
                return true;
            }
        } while (N == mid.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        er2 er2Var;
        do {
            N = N(v(), obj);
            if (N == mid.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof er2) {
                    er2Var = (er2) obj;
                } else {
                    er2Var = null;
                }
                if (er2Var != null) {
                    th = er2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == mid.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(vo7 vo7Var, Throwable th) {
        vo7Var.c(new e96(4), 4);
        Object f = vo7Var.f();
        f.getClass();
        uf6 uf6Var = (uf6) f;
        ?? r1 = 0;
        while (!uf6Var.equals(vo7Var)) {
            if ((uf6Var instanceof ex5) && ((ex5) uf6Var).k()) {
                try {
                    ((ex5) uf6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        une.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + uf6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            uf6Var = uf6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(v34 v34Var) {
        br5 br5Var;
        ?? uf6Var = new uf6();
        if (v34Var.a) {
            br5Var = uf6Var;
        } else {
            br5Var = new br5(uf6Var);
        }
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            ox5 ox5Var = this;
            v34 v34Var2 = v34Var;
            if (unsafe.compareAndSwapObject(ox5Var, j, v34Var2, br5Var) || unsafe.getObjectVolatile(ox5Var, j) != v34Var2) {
                return;
            }
            this = ox5Var;
            v34Var = v34Var2;
        }
    }

    public final void J(ex5 ex5Var) {
        ex5 ex5Var2;
        ox5 ox5Var;
        uf6 uf6Var = new uf6();
        Unsafe unsafe = fy.a;
        unsafe.putObjectVolatile(uf6Var, uf6.b, ex5Var);
        long j = uf6.a;
        unsafe.putObjectVolatile(uf6Var, j, ex5Var);
        loop0: while (true) {
            if (ex5Var.f() != ex5Var) {
                ex5Var2 = ex5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                ex5Var2 = ex5Var;
                if (unsafe2.compareAndSwapObject(ex5Var2, uf6.a, ex5Var, uf6Var)) {
                    uf6Var.e(ex5Var2);
                    break loop0;
                }
                ox5Var = this;
                ex5Var = ex5Var2;
                if (unsafe2.getObjectVolatile(ex5Var2, j) != ex5Var2) {
                    break;
                }
                this = ox5Var;
            }
            this = ox5Var;
        }
        uf6 g = ex5Var2.g();
        while (true) {
            Unsafe unsafe3 = fy.a;
            long j2 = b;
            ox5 ox5Var2 = this;
            if (unsafe3.compareAndSwapObject(ox5Var2, j2, ex5Var2, g) || unsafe3.getObjectVolatile(ox5Var2, j2) != ex5Var2) {
                return;
            }
            this = ox5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof v34;
        long j = b;
        if (z) {
            if (((v34) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                ox5 ox5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(ox5Var, b, obj2, mid.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(ox5Var, j) == obj2) {
                    this = ox5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            ox5 ox5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof br5) {
                vo7 vo7Var = ((br5) obj3).a;
                do {
                    ox5 ox5Var3 = ox5Var2;
                    unsafe = fy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(ox5Var3, b, obj4, vo7Var);
                    ox5Var2 = ox5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(ox5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        dr5 dr5Var;
        hx5 hx5Var;
        er2 er2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof cr5)) {
            return mid.a;
        }
        if (((obj instanceof v34) || (obj instanceof ex5)) && !(obj instanceof fi2) && !(obj2 instanceof er2)) {
            cr5 cr5Var = (cr5) obj;
            if (obj2 instanceof cr5) {
                dr5Var = new dr5((cr5) obj2);
            } else {
                dr5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                long j2 = b;
                ox5 ox5Var = this;
                if (unsafe2.compareAndSwapObject(ox5Var, j2, cr5Var, dr5Var)) {
                    ox5Var.G(obj2);
                    ox5Var.n(cr5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(ox5Var, j2) != cr5Var) {
                    return mid.c;
                } else {
                    this = ox5Var;
                }
            }
        } else {
            ox5 ox5Var2 = this;
            cr5 cr5Var2 = (cr5) obj;
            vo7 u = ox5Var2.u(cr5Var2);
            if (u == null) {
                return mid.c;
            }
            Throwable th = null;
            if (cr5Var2 instanceof hx5) {
                hx5Var = (hx5) cr5Var2;
            } else {
                hx5Var = null;
            }
            if (hx5Var == null) {
                hx5Var = new hx5(u, null);
            }
            hx5 hx5Var2 = hx5Var;
            synchronized (hx5Var2) {
                if (hx5Var2.e()) {
                    return mid.a;
                }
                fy.a.putIntVolatile(hx5Var2, hx5.c, 1);
                if (hx5Var2 != cr5Var2) {
                    do {
                        unsafe = fy.a;
                        j = b;
                        ox5 ox5Var3 = ox5Var2;
                        ox5Var2 = ox5Var3;
                        if (!unsafe.compareAndSwapObject(ox5Var3, j, cr5Var2, hx5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(ox5Var2, j) == cr5Var2);
                    return mid.c;
                }
                boolean d = hx5Var2.d();
                if (obj2 instanceof er2) {
                    er2Var = (er2) obj2;
                } else {
                    er2Var = null;
                }
                if (er2Var != null) {
                    hx5Var2.a(er2Var.a);
                }
                Throwable c2 = hx5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    ox5Var2.F(u, th);
                }
                fi2 E = E(u);
                if (E != null && ox5Var2.O(hx5Var2, E, obj2)) {
                    return mid.b;
                }
                u.c(new e96(2), 2);
                fi2 E2 = E(u);
                if (E2 != null && ox5Var2.O(hx5Var2, E2, obj2)) {
                    return mid.b;
                }
                return ox5Var2.p(hx5Var2, obj2);
            }
        }
    }

    public final boolean O(hx5 hx5Var, fi2 fi2Var, Object obj) {
        while (qte.c(fi2Var.e, false, new gx5(this, hx5Var, fi2Var, obj)) == wo7.a) {
            fi2Var = E(fi2Var);
            if (fi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final ei2 attachChild(hi2 hi2Var) {
        ox5 ox5Var;
        er2 er2Var;
        er2 er2Var2;
        fi2 fi2Var = new fi2(hi2Var);
        fi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof v34) {
                v34 v34Var = (v34) v;
                if (v34Var.a) {
                    while (true) {
                        Unsafe unsafe = fy.a;
                        long j = b;
                        ox5Var = this;
                        if (unsafe.compareAndSwapObject(ox5Var, j, v, fi2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(ox5Var, j) == v) {
                            this = ox5Var;
                        }
                    }
                } else {
                    ox5Var = this;
                    ox5Var.I(v34Var);
                }
                this = ox5Var;
            } else {
                ox5Var = this;
                boolean z = v instanceof cr5;
                wo7 wo7Var = wo7.a;
                Throwable th = null;
                if (z) {
                    vo7 b2 = ((cr5) v).b();
                    if (b2 == null) {
                        ox5Var.J((ex5) v);
                        this = ox5Var;
                    } else if (!b2.c(fi2Var, 7)) {
                        boolean c2 = b2.c(fi2Var, 3);
                        Object v2 = ox5Var.v();
                        if (v2 instanceof hx5) {
                            th = ((hx5) v2).c();
                        } else {
                            if (v2 instanceof er2) {
                                er2Var2 = (er2) v2;
                            } else {
                                er2Var2 = null;
                            }
                            if (er2Var2 != null) {
                                th = er2Var2.a;
                            }
                        }
                        fi2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return wo7Var;
                    }
                } else {
                    Object v3 = ox5Var.v();
                    if (v3 instanceof er2) {
                        er2Var = (er2) v3;
                    } else {
                        er2Var = null;
                    }
                    if (er2Var != null) {
                        th = er2Var.a;
                    }
                    fi2Var.l(th);
                    return wo7Var;
                }
            }
        }
        return fi2Var;
    }

    public final Object await(fy2 fy2Var) {
        return h(fy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new bx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, kt4 kt4Var) {
        return kt4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        return r7e.a(this, ry2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof hx5) {
            Throwable c2 = ((hx5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new bx5(concat, c2, this);
                }
                return cancellationException;
            }
            no5.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof cr5)) {
            if (v instanceof er2) {
                return M(this, ((er2) v).a);
            }
            return new bx5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            no5.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final yaa getChildren() {
        return new eba(new kx5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        er2 er2Var;
        Object v = v();
        if (!(v instanceof cr5)) {
            if (v instanceof er2) {
                er2Var = (er2) v;
            } else {
                er2Var = null;
            }
            if (er2Var == null) {
                return null;
            }
            return er2Var.a;
        }
        okb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final ry2 getKey() {
        return jh5.c;
    }

    public final Object h(fy2 fy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof cr5)) {
                if (!(v instanceof er2)) {
                    return mid.a(v);
                }
                throw ((er2) v).a;
            }
        } while (K(v) < 0);
        fx5 fx5Var = new fx5(hte.a(fy2Var), this);
        fx5Var.s();
        fx5Var.v(new sb1(qte.c(this, true, new hh9(fx5Var)), (byte) 2));
        return fx5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox5.i(java.lang.Object):boolean");
    }

    @Override
    public final lq3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var) {
        ex5 jv5Var;
        if (z) {
            jv5Var = new iv5(ws4Var);
        } else {
            jv5Var = new jv5(ws4Var);
        }
        return z(z2, jv5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof cr5) && ((cr5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof er2)) {
            if (!(v instanceof hx5) || !((hx5) v).d()) {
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
    public final Object join(fy2 fy2Var) {
        Object v;
        icc iccVar;
        do {
            v = v();
            boolean z = v instanceof cr5;
            iccVar = icc.a;
            if (!z) {
                qte.a(fy2Var.getContext());
                return iccVar;
            }
        } while (K(v) < 0);
        xb1 xb1Var = new xb1(1, hte.a(fy2Var));
        xb1Var.s();
        xb1Var.v(new sb1(qte.c(this, true, new ih9(xb1Var)), (byte) 2));
        Object q = xb1Var.q();
        bz2 bz2Var = bz2.a;
        if (q != bz2Var) {
            q = iccVar;
        }
        if (q == bz2Var) {
            return q;
        }
        return iccVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            ei2 ei2Var = (ei2) fy.a.getObjectVolatile(this, a);
            if (ei2Var != null && ei2Var != wo7.a) {
                if (!ei2Var.a(th) && !z) {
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
    public final sy2 minusKey(ry2 ry2Var) {
        return r7e.b(this, ry2Var);
    }

    public final void n(cr5 cr5Var, Object obj) {
        er2 er2Var;
        Throwable th;
        Unsafe unsafe = fy.a;
        long j = a;
        ei2 ei2Var = (ei2) unsafe.getObjectVolatile((Object) this, j);
        if (ei2Var != null) {
            ei2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, wo7.a);
        }
        ?? r1 = 0;
        if (obj instanceof er2) {
            er2Var = (er2) obj;
        } else {
            er2Var = null;
        }
        if (er2Var != null) {
            th = er2Var.a;
        } else {
            th = null;
        }
        if (cr5Var instanceof ex5) {
            try {
                ((ex5) cr5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + cr5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        vo7 b2 = cr5Var.b();
        if (b2 != null) {
            b2.c(new e96(1), 1);
            Object f = b2.f();
            f.getClass();
            uf6 uf6Var = (uf6) f;
            while (!uf6Var.equals(b2)) {
                if (uf6Var instanceof ex5) {
                    try {
                        ((ex5) uf6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            une.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + uf6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                uf6Var = uf6Var.g();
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
        ox5 ox5Var = (ox5) obj;
        Object v = ox5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof hx5) {
            th = ((hx5) v).c();
        } else if (v instanceof er2) {
            th = ((er2) v).a;
        } else if (!(v instanceof cr5)) {
            th = null;
        } else {
            no5.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new bx5("Parent job is ".concat(L(v)), th, ox5Var);
        }
        return cancellationException;
    }

    public final Object p(hx5 hx5Var, Object obj) {
        er2 er2Var;
        hx5 hx5Var2;
        Throwable th;
        Throwable r;
        dr5 dr5Var;
        ox5 ox5Var;
        hx5 hx5Var3;
        Throwable th2 = null;
        if (obj instanceof er2) {
            er2Var = (er2) obj;
        } else {
            er2Var = null;
        }
        if (er2Var != null) {
            th2 = er2Var.a;
        }
        synchronized (hx5Var) {
            try {
                hx5Var.d();
                ArrayList f = hx5Var.f(th2);
                r = r(hx5Var, f);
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
                                    une.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        hx5Var2 = hx5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                hx5Var2 = hx5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new er2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            fy.a.compareAndSwapInt((er2) obj, er2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof cr5) {
            dr5Var = new dr5((cr5) obj);
        } else {
            dr5Var = obj;
        }
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            ox5Var = this;
            hx5Var3 = hx5Var;
            if (unsafe.compareAndSwapObject(ox5Var, j, hx5Var3, dr5Var) || unsafe.getObjectVolatile(ox5Var, j) != hx5Var3) {
                break;
            }
            this = ox5Var;
            hx5Var = hx5Var3;
        }
        ox5Var.n(hx5Var3, obj);
        return obj;
    }

    @Override
    public final sy2 plus(sy2 sy2Var) {
        return r7e.c(this, sy2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof cr5)) {
            if (!(v instanceof er2)) {
                return mid.a(v);
            }
            throw ((er2) v).a;
        }
        okb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(hx5 hx5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!hx5Var.d()) {
                return null;
            }
            return new bx5(l(), null, this);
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
        if (th2 instanceof ovb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof ovb)) {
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
        return this instanceof br2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ta3.a(this);
    }

    public final vo7 u(cr5 cr5Var) {
        vo7 b2 = cr5Var.b();
        if (b2 == null) {
            if (cr5Var instanceof v34) {
                return new uf6();
            }
            if (cr5Var instanceof ex5) {
                J((ex5) cr5Var);
                return null;
            }
            no5.h(cr5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return fy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(ax5 ax5Var) {
        long j = a;
        wo7 wo7Var = wo7.a;
        if (ax5Var == null) {
            fy.a.putObjectVolatile(this, j, wo7Var);
            return;
        }
        ax5Var.start();
        ei2 attachChild = ax5Var.attachChild(this);
        Unsafe unsafe = fy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof cr5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, wo7Var);
        }
    }

    public final defpackage.lq3 z(boolean r7, defpackage.ex5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox5.z(boolean, ex5):lq3");
    }

    @Override
    public final lq3 invokeOnCompletion(ws4 ws4Var) {
        return z(true, new jv5(ws4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(fr2 fr2Var) {
        throw fr2Var;
    }
}
