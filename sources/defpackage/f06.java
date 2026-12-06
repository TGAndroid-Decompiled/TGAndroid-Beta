package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class f06 implements rz5, ui2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = wx.a;
        b = unsafe.objectFieldOffset(f06.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(f06.class.getDeclaredField("_parentHandle$volatile"));
    }

    public f06(boolean z) {
        y44 y44Var;
        if (z) {
            y44Var = qnd.g;
        } else {
            y44Var = qnd.f;
        }
        this._state$volatile = y44Var;
    }

    public static si2 E(mi6 mi6Var) {
        while (mi6Var.i()) {
            mi6Var = mi6Var.h();
        }
        while (true) {
            mi6Var = mi6Var.g();
            if (!mi6Var.i()) {
                if (mi6Var instanceof si2) {
                    return (si2) mi6Var;
                }
                if (mi6Var instanceof ft7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof yz5) {
            yz5 yz5Var = (yz5) obj;
            if (yz5Var.d()) {
                return "Cancelling";
            }
            if (yz5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof qt5) {
            if (((qt5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof tr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(f06 f06Var, Throwable th) {
        CancellationException cancellationException;
        f06Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new sz5(f06Var.l(), th, f06Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof tl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == qnd.a) {
                return false;
            }
            if (N == qnd.b) {
                return true;
            }
        } while (N == qnd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        tr2 tr2Var;
        do {
            N = N(v(), obj);
            if (N == qnd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof tr2) {
                    tr2Var = (tr2) obj;
                } else {
                    tr2Var = null;
                }
                if (tr2Var != null) {
                    th = tr2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == qnd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ft7 ft7Var, Throwable th) {
        ft7Var.c(new ub6(4), 4);
        Object f = ft7Var.f();
        f.getClass();
        mi6 mi6Var = (mi6) f;
        ?? r1 = 0;
        while (!mi6Var.equals(ft7Var)) {
            if ((mi6Var instanceof vz5) && ((vz5) mi6Var).k()) {
                try {
                    ((vz5) mi6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        bte.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + mi6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            mi6Var = mi6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(y44 y44Var) {
        pt5 pt5Var;
        ?? mi6Var = new mi6();
        if (y44Var.a) {
            pt5Var = mi6Var;
        } else {
            pt5Var = new pt5(mi6Var);
        }
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            f06 f06Var = this;
            y44 y44Var2 = y44Var;
            if (unsafe.compareAndSwapObject(f06Var, j, y44Var2, pt5Var) || unsafe.getObjectVolatile(f06Var, j) != y44Var2) {
                return;
            }
            this = f06Var;
            y44Var = y44Var2;
        }
    }

    public final void J(vz5 vz5Var) {
        vz5 vz5Var2;
        f06 f06Var;
        mi6 mi6Var = new mi6();
        Unsafe unsafe = wx.a;
        unsafe.putObjectVolatile(mi6Var, mi6.b, vz5Var);
        long j = mi6.a;
        unsafe.putObjectVolatile(mi6Var, j, vz5Var);
        loop0: while (true) {
            if (vz5Var.f() != vz5Var) {
                vz5Var2 = vz5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                vz5Var2 = vz5Var;
                if (unsafe2.compareAndSwapObject(vz5Var2, mi6.a, vz5Var, mi6Var)) {
                    mi6Var.e(vz5Var2);
                    break loop0;
                }
                f06Var = this;
                vz5Var = vz5Var2;
                if (unsafe2.getObjectVolatile(vz5Var2, j) != vz5Var2) {
                    break;
                }
                this = f06Var;
            }
            this = f06Var;
        }
        mi6 g = vz5Var2.g();
        while (true) {
            Unsafe unsafe3 = wx.a;
            long j2 = b;
            f06 f06Var2 = this;
            if (unsafe3.compareAndSwapObject(f06Var2, j2, vz5Var2, g) || unsafe3.getObjectVolatile(f06Var2, j2) != vz5Var2) {
                return;
            }
            this = f06Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y44;
        long j = b;
        if (z) {
            if (((y44) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                f06 f06Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(f06Var, b, obj2, qnd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(f06Var, j) == obj2) {
                    this = f06Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            f06 f06Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof pt5) {
                ft7 ft7Var = ((pt5) obj3).a;
                do {
                    f06 f06Var3 = f06Var2;
                    unsafe = wx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(f06Var3, b, obj4, ft7Var);
                    f06Var2 = f06Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(f06Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        rt5 rt5Var;
        yz5 yz5Var;
        tr2 tr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof qt5)) {
            return qnd.a;
        }
        if (((obj instanceof y44) || (obj instanceof vz5)) && !(obj instanceof si2) && !(obj2 instanceof tr2)) {
            qt5 qt5Var = (qt5) obj;
            if (obj2 instanceof qt5) {
                rt5Var = new rt5((qt5) obj2);
            } else {
                rt5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                long j2 = b;
                f06 f06Var = this;
                if (unsafe2.compareAndSwapObject(f06Var, j2, qt5Var, rt5Var)) {
                    f06Var.G(obj2);
                    f06Var.n(qt5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(f06Var, j2) != qt5Var) {
                    return qnd.c;
                } else {
                    this = f06Var;
                }
            }
        } else {
            f06 f06Var2 = this;
            qt5 qt5Var2 = (qt5) obj;
            ft7 u = f06Var2.u(qt5Var2);
            if (u == null) {
                return qnd.c;
            }
            Throwable th = null;
            if (qt5Var2 instanceof yz5) {
                yz5Var = (yz5) qt5Var2;
            } else {
                yz5Var = null;
            }
            if (yz5Var == null) {
                yz5Var = new yz5(u, null);
            }
            yz5 yz5Var2 = yz5Var;
            synchronized (yz5Var2) {
                if (yz5Var2.e()) {
                    return qnd.a;
                }
                wx.a.putIntVolatile(yz5Var2, yz5.c, 1);
                if (yz5Var2 != qt5Var2) {
                    do {
                        unsafe = wx.a;
                        j = b;
                        f06 f06Var3 = f06Var2;
                        f06Var2 = f06Var3;
                        if (!unsafe.compareAndSwapObject(f06Var3, j, qt5Var2, yz5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(f06Var2, j) == qt5Var2);
                    return qnd.c;
                }
                boolean d = yz5Var2.d();
                if (obj2 instanceof tr2) {
                    tr2Var = (tr2) obj2;
                } else {
                    tr2Var = null;
                }
                if (tr2Var != null) {
                    yz5Var2.a(tr2Var.a);
                }
                Throwable c2 = yz5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    f06Var2.F(u, th);
                }
                si2 E = E(u);
                if (E != null && f06Var2.O(yz5Var2, E, obj2)) {
                    return qnd.b;
                }
                u.c(new ub6(2), 2);
                si2 E2 = E(u);
                if (E2 != null && f06Var2.O(yz5Var2, E2, obj2)) {
                    return qnd.b;
                }
                return f06Var2.p(yz5Var2, obj2);
            }
        }
    }

    public final boolean O(yz5 yz5Var, si2 si2Var, Object obj) {
        while (xye.c(si2Var.e, false, new xz5(this, yz5Var, si2Var, obj)) == gt7.a) {
            si2Var = E(si2Var);
            if (si2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final ri2 attachChild(ui2 ui2Var) {
        f06 f06Var;
        tr2 tr2Var;
        tr2 tr2Var2;
        si2 si2Var = new si2(ui2Var);
        si2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y44) {
                y44 y44Var = (y44) v;
                if (y44Var.a) {
                    while (true) {
                        Unsafe unsafe = wx.a;
                        long j = b;
                        f06Var = this;
                        if (unsafe.compareAndSwapObject(f06Var, j, v, si2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(f06Var, j) == v) {
                            this = f06Var;
                        }
                    }
                } else {
                    f06Var = this;
                    f06Var.I(y44Var);
                }
                this = f06Var;
            } else {
                f06Var = this;
                boolean z = v instanceof qt5;
                gt7 gt7Var = gt7.a;
                Throwable th = null;
                if (z) {
                    ft7 b2 = ((qt5) v).b();
                    if (b2 == null) {
                        f06Var.J((vz5) v);
                        this = f06Var;
                    } else if (!b2.c(si2Var, 7)) {
                        boolean c2 = b2.c(si2Var, 3);
                        Object v2 = f06Var.v();
                        if (v2 instanceof yz5) {
                            th = ((yz5) v2).c();
                        } else {
                            if (v2 instanceof tr2) {
                                tr2Var2 = (tr2) v2;
                            } else {
                                tr2Var2 = null;
                            }
                            if (tr2Var2 != null) {
                                th = tr2Var2.a;
                            }
                        }
                        si2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return gt7Var;
                    }
                } else {
                    Object v3 = f06Var.v();
                    if (v3 instanceof tr2) {
                        tr2Var = (tr2) v3;
                    } else {
                        tr2Var = null;
                    }
                    if (tr2Var != null) {
                        th = tr2Var.a;
                    }
                    si2Var.l(th);
                    return gt7Var;
                }
            }
        }
        return si2Var;
    }

    public final Object await(bz2 bz2Var) {
        return h(bz2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new sz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final mz2 get(nz2 nz2Var) {
        return eme.a(this, nz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof yz5) {
            Throwable c2 = ((yz5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new sz5(concat, c2, this);
                }
                return cancellationException;
            }
            ka5.i(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof qt5)) {
            if (v instanceof tr2) {
                return M(this, ((tr2) v).a);
            }
            return new sz5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ka5.i(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final kfa getChildren() {
        return new qfa(new b06(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        tr2 tr2Var;
        Object v = v();
        if (!(v instanceof qt5)) {
            if (v instanceof tr2) {
                tr2Var = (tr2) v;
            } else {
                tr2Var = null;
            }
            if (tr2Var == null) {
                return null;
            }
            return tr2Var.a;
        }
        fpb.c("This job has not completed yet");
        return null;
    }

    @Override
    public final nz2 getKey() {
        return zj5.c;
    }

    public final Object h(bz2 bz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof qt5)) {
                if (!(v instanceof tr2)) {
                    return qnd.a(v);
                }
                throw ((tr2) v).a;
            }
        } while (K(v) < 0);
        wz5 wz5Var = new wz5(lye.a(bz2Var), this);
        wz5Var.s();
        wz5Var.v(new wb1(xye.c(this, true, new pl9(wz5Var)), (byte) 2));
        return wz5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f06.i(java.lang.Object):boolean");
    }

    @Override
    public final lr3 invokeOnCompletion(boolean z, boolean z2, av4 av4Var) {
        vz5 yx5Var;
        if (z) {
            yx5Var = new xx5(av4Var);
        } else {
            yx5Var = new yx5(av4Var);
        }
        return z(z2, yx5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof qt5) && ((qt5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof tr2)) {
            if (!(v instanceof yz5) || !((yz5) v).d()) {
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
    public final Object join(bz2 bz2Var) {
        Object v;
        chc chcVar;
        do {
            v = v();
            boolean z = v instanceof qt5;
            chcVar = chc.a;
            if (!z) {
                xye.a(bz2Var.getContext());
                return chcVar;
            }
        } while (K(v) < 0);
        bc1 bc1Var = new bc1(1, lye.a(bz2Var));
        bc1Var.s();
        bc1Var.v(new wb1(xye.c(this, true, new ql9(bc1Var)), (byte) 2));
        Object q = bc1Var.q();
        xz2 xz2Var = xz2.a;
        if (q != xz2Var) {
            q = chcVar;
        }
        if (q == xz2Var) {
            return q;
        }
        return chcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            ri2 ri2Var = (ri2) wx.a.getObjectVolatile(this, a);
            if (ri2Var != null && ri2Var != gt7.a) {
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
    public final oz2 minusKey(nz2 nz2Var) {
        return eme.b(this, nz2Var);
    }

    public final void n(qt5 qt5Var, Object obj) {
        tr2 tr2Var;
        Throwable th;
        Unsafe unsafe = wx.a;
        long j = a;
        ri2 ri2Var = (ri2) unsafe.getObjectVolatile((Object) this, j);
        if (ri2Var != null) {
            ri2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, gt7.a);
        }
        ?? r1 = 0;
        if (obj instanceof tr2) {
            tr2Var = (tr2) obj;
        } else {
            tr2Var = null;
        }
        if (tr2Var != null) {
            th = tr2Var.a;
        } else {
            th = null;
        }
        if (qt5Var instanceof vz5) {
            try {
                ((vz5) qt5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + qt5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        ft7 b2 = qt5Var.b();
        if (b2 != null) {
            b2.c(new ub6(1), 1);
            Object f = b2.f();
            f.getClass();
            mi6 mi6Var = (mi6) f;
            while (!mi6Var.equals(b2)) {
                if (mi6Var instanceof vz5) {
                    try {
                        ((vz5) mi6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            bte.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + mi6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                mi6Var = mi6Var.g();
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
        f06 f06Var = (f06) obj;
        Object v = f06Var.v();
        CancellationException cancellationException = null;
        if (v instanceof yz5) {
            th = ((yz5) v).c();
        } else if (v instanceof tr2) {
            th = ((tr2) v).a;
        } else if (!(v instanceof qt5)) {
            th = null;
        } else {
            ka5.i(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new sz5("Parent job is ".concat(L(v)), th, f06Var);
        }
        return cancellationException;
    }

    public final Object p(yz5 yz5Var, Object obj) {
        tr2 tr2Var;
        yz5 yz5Var2;
        Throwable th;
        Throwable r;
        rt5 rt5Var;
        f06 f06Var;
        yz5 yz5Var3;
        Throwable th2 = null;
        if (obj instanceof tr2) {
            tr2Var = (tr2) obj;
        } else {
            tr2Var = null;
        }
        if (tr2Var != null) {
            th2 = tr2Var.a;
        }
        synchronized (yz5Var) {
            try {
                yz5Var.d();
                ArrayList f = yz5Var.f(th2);
                r = r(yz5Var, f);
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
                                    bte.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        yz5Var2 = yz5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                yz5Var2 = yz5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new tr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            wx.a.compareAndSwapInt((tr2) obj, tr2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof qt5) {
            rt5Var = new rt5((qt5) obj);
        } else {
            rt5Var = obj;
        }
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            f06Var = this;
            yz5Var3 = yz5Var;
            if (unsafe.compareAndSwapObject(f06Var, j, yz5Var3, rt5Var) || unsafe.getObjectVolatile(f06Var, j) != yz5Var3) {
                break;
            }
            this = f06Var;
            yz5Var = yz5Var3;
        }
        f06Var.n(yz5Var3, obj);
        return obj;
    }

    @Override
    public final oz2 plus(oz2 oz2Var) {
        return eme.c(this, oz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof qt5)) {
            if (!(v instanceof tr2)) {
                return qnd.a(v);
            }
            throw ((tr2) v).a;
        }
        fpb.c("This job has not completed yet");
        return null;
    }

    public final Throwable r(yz5 yz5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!yz5Var.d()) {
                return null;
            }
            return new sz5(l(), null, this);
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
        if (th2 instanceof g0c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof g0c)) {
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
        return this instanceof qr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + pb3.a(this);
    }

    public final ft7 u(qt5 qt5Var) {
        ft7 b2 = qt5Var.b();
        if (b2 == null) {
            if (qt5Var instanceof y44) {
                return new mi6();
            }
            if (qt5Var instanceof vz5) {
                J((vz5) qt5Var);
                return null;
            }
            ka5.i(qt5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return wx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(rz5 rz5Var) {
        long j = a;
        gt7 gt7Var = gt7.a;
        if (rz5Var == null) {
            wx.a.putObjectVolatile(this, j, gt7Var);
            return;
        }
        rz5Var.start();
        ri2 attachChild = rz5Var.attachChild(this);
        Unsafe unsafe = wx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof qt5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, gt7Var);
        }
    }

    public final defpackage.lr3 z(boolean r7, defpackage.vz5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f06.z(boolean, vz5):lr3");
    }

    @Override
    public final lr3 invokeOnCompletion(av4 av4Var) {
        return z(true, new yx5(av4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(ur2 ur2Var) {
        throw ur2Var;
    }
}
