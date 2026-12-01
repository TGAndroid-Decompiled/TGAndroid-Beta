package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class uy5 implements gy5, ci2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = dx.a;
        b = unsafe.objectFieldOffset(uy5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(uy5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public uy5(boolean z) {
        y34 y34Var;
        if (z) {
            y34Var = wkd.g;
        } else {
            y34Var = wkd.f;
        }
        this._state$volatile = y34Var;
    }

    public static ai2 E(bh6 bh6Var) {
        while (bh6Var.i()) {
            bh6Var = bh6Var.h();
        }
        while (true) {
            bh6Var = bh6Var.g();
            if (!bh6Var.i()) {
                if (bh6Var instanceof ai2) {
                    return (ai2) bh6Var;
                }
                if (bh6Var instanceof vq7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof ny5) {
            ny5 ny5Var = (ny5) obj;
            if (ny5Var.d()) {
                return "Cancelling";
            }
            if (ny5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof gs5) {
            if (((gs5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof br2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(uy5 uy5Var, Throwable th) {
        CancellationException cancellationException;
        uy5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new hy5(uy5Var.l(), th, uy5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof al0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == wkd.a) {
                return false;
            }
            if (N == wkd.b) {
                return true;
            }
        } while (N == wkd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        br2 br2Var;
        do {
            N = N(v(), obj);
            if (N == wkd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof br2) {
                    br2Var = (br2) obj;
                } else {
                    br2Var = null;
                }
                if (br2Var != null) {
                    th = br2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == wkd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(vq7 vq7Var, Throwable th) {
        vq7Var.c(new ka6(4), 4);
        Object f = vq7Var.f();
        f.getClass();
        bh6 bh6Var = (bh6) f;
        ?? r1 = 0;
        while (!bh6Var.equals(vq7Var)) {
            if ((bh6Var instanceof ky5) && ((ky5) bh6Var).k()) {
                try {
                    ((ky5) bh6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        iqe.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + bh6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            bh6Var = bh6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(y34 y34Var) {
        fs5 fs5Var;
        ?? bh6Var = new bh6();
        if (y34Var.a) {
            fs5Var = bh6Var;
        } else {
            fs5Var = new fs5(bh6Var);
        }
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            uy5 uy5Var = this;
            y34 y34Var2 = y34Var;
            if (unsafe.compareAndSwapObject(uy5Var, j, y34Var2, fs5Var) || unsafe.getObjectVolatile(uy5Var, j) != y34Var2) {
                return;
            }
            this = uy5Var;
            y34Var = y34Var2;
        }
    }

    public final void J(ky5 ky5Var) {
        ky5 ky5Var2;
        uy5 uy5Var;
        bh6 bh6Var = new bh6();
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(bh6Var, bh6.b, ky5Var);
        long j = bh6.a;
        unsafe.putObjectVolatile(bh6Var, j, ky5Var);
        loop0: while (true) {
            if (ky5Var.f() != ky5Var) {
                ky5Var2 = ky5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ky5Var2 = ky5Var;
                if (unsafe2.compareAndSwapObject(ky5Var2, bh6.a, ky5Var, bh6Var)) {
                    bh6Var.e(ky5Var2);
                    break loop0;
                }
                uy5Var = this;
                ky5Var = ky5Var2;
                if (unsafe2.getObjectVolatile(ky5Var2, j) != ky5Var2) {
                    break;
                }
                this = uy5Var;
            }
            this = uy5Var;
        }
        bh6 g = ky5Var2.g();
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j2 = b;
            uy5 uy5Var2 = this;
            if (unsafe3.compareAndSwapObject(uy5Var2, j2, ky5Var2, g) || unsafe3.getObjectVolatile(uy5Var2, j2) != ky5Var2) {
                return;
            }
            this = uy5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof y34;
        long j = b;
        if (z) {
            if (((y34) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                uy5 uy5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(uy5Var, b, obj2, wkd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(uy5Var, j) == obj2) {
                    this = uy5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            uy5 uy5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof fs5) {
                vq7 vq7Var = ((fs5) obj3).a;
                do {
                    uy5 uy5Var3 = uy5Var2;
                    unsafe = dx.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(uy5Var3, b, obj4, vq7Var);
                    uy5Var2 = uy5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(uy5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        hs5 hs5Var;
        ny5 ny5Var;
        br2 br2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof gs5)) {
            return wkd.a;
        }
        if (((obj instanceof y34) || (obj instanceof ky5)) && !(obj instanceof ai2) && !(obj2 instanceof br2)) {
            gs5 gs5Var = (gs5) obj;
            if (obj2 instanceof gs5) {
                hs5Var = new hs5((gs5) obj2);
            } else {
                hs5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                long j2 = b;
                uy5 uy5Var = this;
                if (unsafe2.compareAndSwapObject(uy5Var, j2, gs5Var, hs5Var)) {
                    uy5Var.G(obj2);
                    uy5Var.n(gs5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(uy5Var, j2) != gs5Var) {
                    return wkd.c;
                } else {
                    this = uy5Var;
                }
            }
        } else {
            uy5 uy5Var2 = this;
            gs5 gs5Var2 = (gs5) obj;
            vq7 u = uy5Var2.u(gs5Var2);
            if (u == null) {
                return wkd.c;
            }
            Throwable th = null;
            if (gs5Var2 instanceof ny5) {
                ny5Var = (ny5) gs5Var2;
            } else {
                ny5Var = null;
            }
            if (ny5Var == null) {
                ny5Var = new ny5(u, null);
            }
            ny5 ny5Var2 = ny5Var;
            synchronized (ny5Var2) {
                if (ny5Var2.e()) {
                    return wkd.a;
                }
                dx.a.putIntVolatile(ny5Var2, ny5.c, 1);
                if (ny5Var2 != gs5Var2) {
                    do {
                        unsafe = dx.a;
                        j = b;
                        uy5 uy5Var3 = uy5Var2;
                        uy5Var2 = uy5Var3;
                        if (!unsafe.compareAndSwapObject(uy5Var3, j, gs5Var2, ny5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(uy5Var2, j) == gs5Var2);
                    return wkd.c;
                }
                boolean d = ny5Var2.d();
                if (obj2 instanceof br2) {
                    br2Var = (br2) obj2;
                } else {
                    br2Var = null;
                }
                if (br2Var != null) {
                    ny5Var2.a(br2Var.a);
                }
                Throwable c2 = ny5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    uy5Var2.F(u, th);
                }
                ai2 E = E(u);
                if (E != null && uy5Var2.O(ny5Var2, E, obj2)) {
                    return wkd.b;
                }
                u.c(new ka6(2), 2);
                ai2 E2 = E(u);
                if (E2 != null && uy5Var2.O(ny5Var2, E2, obj2)) {
                    return wkd.b;
                }
                return uy5Var2.p(ny5Var2, obj2);
            }
        }
    }

    public final boolean O(ny5 ny5Var, ai2 ai2Var, Object obj) {
        while (fwe.c(ai2Var.e, false, new my5(this, ny5Var, ai2Var, obj)) == wq7.a) {
            ai2Var = E(ai2Var);
            if (ai2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final zh2 attachChild(ci2 ci2Var) {
        uy5 uy5Var;
        br2 br2Var;
        br2 br2Var2;
        ai2 ai2Var = new ai2(ci2Var);
        ai2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof y34) {
                y34 y34Var = (y34) v;
                if (y34Var.a) {
                    while (true) {
                        Unsafe unsafe = dx.a;
                        long j = b;
                        uy5Var = this;
                        if (unsafe.compareAndSwapObject(uy5Var, j, v, ai2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(uy5Var, j) == v) {
                            this = uy5Var;
                        }
                    }
                } else {
                    uy5Var = this;
                    uy5Var.I(y34Var);
                }
                this = uy5Var;
            } else {
                uy5Var = this;
                boolean z = v instanceof gs5;
                wq7 wq7Var = wq7.a;
                Throwable th = null;
                if (z) {
                    vq7 b2 = ((gs5) v).b();
                    if (b2 == null) {
                        uy5Var.J((ky5) v);
                        this = uy5Var;
                    } else if (!b2.c(ai2Var, 7)) {
                        boolean c2 = b2.c(ai2Var, 3);
                        Object v2 = uy5Var.v();
                        if (v2 instanceof ny5) {
                            th = ((ny5) v2).c();
                        } else {
                            if (v2 instanceof br2) {
                                br2Var2 = (br2) v2;
                            } else {
                                br2Var2 = null;
                            }
                            if (br2Var2 != null) {
                                th = br2Var2.a;
                            }
                        }
                        ai2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return wq7Var;
                    }
                } else {
                    Object v3 = uy5Var.v();
                    if (v3 instanceof br2) {
                        br2Var = (br2) v3;
                    } else {
                        br2Var = null;
                    }
                    if (br2Var != null) {
                        th = br2Var.a;
                    }
                    ai2Var.l(th);
                    return wq7Var;
                }
            }
        }
        return ai2Var;
    }

    public final Object await(dy2 dy2Var) {
        return h(dy2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new hy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final oy2 get(py2 py2Var) {
        return lje.a(this, py2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof ny5) {
            Throwable c2 = ((ny5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new hy5(concat, c2, this);
                }
                return cancellationException;
            }
            a95.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof gs5)) {
            if (v instanceof br2) {
                return M(this, ((br2) v).a);
            }
            return new hy5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            a95.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final dda getChildren() {
        return new jda(new qy5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        br2 br2Var;
        Object v = v();
        if (!(v instanceof gs5)) {
            if (v instanceof br2) {
                br2Var = (br2) v;
            } else {
                br2Var = null;
            }
            if (br2Var == null) {
                return null;
            }
            return br2Var.a;
        }
        rmb.g("This job has not completed yet");
        return null;
    }

    @Override
    public final py2 getKey() {
        return pi5.c;
    }

    public final Object h(dy2 dy2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof gs5)) {
                if (!(v instanceof br2)) {
                    return wkd.a(v);
                }
                throw ((br2) v).a;
            }
        } while (K(v) < 0);
        ly5 ly5Var = new ly5(tve.a(dy2Var), this);
        ly5Var.s();
        ly5Var.v(new eb1(fwe.c(this, true, new ij9(ly5Var)), (byte) 2));
        return ly5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy5.i(java.lang.Object):boolean");
    }

    @Override
    public final kq3 invokeOnCompletion(boolean z, boolean z2, st4 st4Var) {
        ky5 pw5Var;
        if (z) {
            pw5Var = new ow5(st4Var);
        } else {
            pw5Var = new pw5(st4Var);
        }
        return z(z2, pw5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof gs5) && ((gs5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof br2)) {
            if (!(v instanceof ny5) || !((ny5) v).d()) {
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
    public final Object join(dy2 dy2Var) {
        Object v;
        lec lecVar;
        do {
            v = v();
            boolean z = v instanceof gs5;
            lecVar = lec.a;
            if (!z) {
                fwe.a(dy2Var.getContext());
                return lecVar;
            }
        } while (K(v) < 0);
        jb1 jb1Var = new jb1(1, tve.a(dy2Var));
        jb1Var.s();
        jb1Var.v(new eb1(fwe.c(this, true, new jj9(jb1Var)), (byte) 2));
        Object q = jb1Var.q();
        zy2 zy2Var = zy2.a;
        if (q != zy2Var) {
            q = lecVar;
        }
        if (q == zy2Var) {
            return q;
        }
        return lecVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            zh2 zh2Var = (zh2) dx.a.getObjectVolatile(this, a);
            if (zh2Var != null && zh2Var != wq7.a) {
                if (!zh2Var.a(th) && !z) {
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
    public final qy2 minusKey(py2 py2Var) {
        return lje.b(this, py2Var);
    }

    public final void n(gs5 gs5Var, Object obj) {
        br2 br2Var;
        Throwable th;
        Unsafe unsafe = dx.a;
        long j = a;
        zh2 zh2Var = (zh2) unsafe.getObjectVolatile((Object) this, j);
        if (zh2Var != null) {
            zh2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, wq7.a);
        }
        ?? r1 = 0;
        if (obj instanceof br2) {
            br2Var = (br2) obj;
        } else {
            br2Var = null;
        }
        if (br2Var != null) {
            th = br2Var.a;
        } else {
            th = null;
        }
        if (gs5Var instanceof ky5) {
            try {
                ((ky5) gs5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + gs5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        vq7 b2 = gs5Var.b();
        if (b2 != null) {
            b2.c(new ka6(1), 1);
            Object f = b2.f();
            f.getClass();
            bh6 bh6Var = (bh6) f;
            while (!bh6Var.equals(b2)) {
                if (bh6Var instanceof ky5) {
                    try {
                        ((ky5) bh6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            iqe.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + bh6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                bh6Var = bh6Var.g();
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
        uy5 uy5Var = (uy5) obj;
        Object v = uy5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof ny5) {
            th = ((ny5) v).c();
        } else if (v instanceof br2) {
            th = ((br2) v).a;
        } else if (!(v instanceof gs5)) {
            th = null;
        } else {
            a95.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new hy5("Parent job is ".concat(L(v)), th, uy5Var);
        }
        return cancellationException;
    }

    public final Object p(ny5 ny5Var, Object obj) {
        br2 br2Var;
        ny5 ny5Var2;
        Throwable th;
        Throwable r;
        hs5 hs5Var;
        uy5 uy5Var;
        ny5 ny5Var3;
        Throwable th2 = null;
        if (obj instanceof br2) {
            br2Var = (br2) obj;
        } else {
            br2Var = null;
        }
        if (br2Var != null) {
            th2 = br2Var.a;
        }
        synchronized (ny5Var) {
            try {
                ny5Var.d();
                ArrayList f = ny5Var.f(th2);
                r = r(ny5Var, f);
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
                                    iqe.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ny5Var2 = ny5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                ny5Var2 = ny5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new br2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            dx.a.compareAndSwapInt((br2) obj, br2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof gs5) {
            hs5Var = new hs5((gs5) obj);
        } else {
            hs5Var = obj;
        }
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            uy5Var = this;
            ny5Var3 = ny5Var;
            if (unsafe.compareAndSwapObject(uy5Var, j, ny5Var3, hs5Var) || unsafe.getObjectVolatile(uy5Var, j) != ny5Var3) {
                break;
            }
            this = uy5Var;
            ny5Var = ny5Var3;
        }
        uy5Var.n(ny5Var3, obj);
        return obj;
    }

    @Override
    public final qy2 plus(qy2 qy2Var) {
        return lje.c(this, qy2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof gs5)) {
            if (!(v instanceof br2)) {
                return wkd.a(v);
            }
            throw ((br2) v).a;
        }
        rmb.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(ny5 ny5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!ny5Var.d()) {
                return null;
            }
            return new hy5(l(), null, this);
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
        if (th2 instanceof rxb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof rxb)) {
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
        return this instanceof yq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ra3.a(this);
    }

    public final vq7 u(gs5 gs5Var) {
        vq7 b2 = gs5Var.b();
        if (b2 == null) {
            if (gs5Var instanceof y34) {
                return new bh6();
            }
            if (gs5Var instanceof ky5) {
                J((ky5) gs5Var);
                return null;
            }
            a95.h(gs5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return dx.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(gy5 gy5Var) {
        long j = a;
        wq7 wq7Var = wq7.a;
        if (gy5Var == null) {
            dx.a.putObjectVolatile(this, j, wq7Var);
            return;
        }
        gy5Var.start();
        zh2 attachChild = gy5Var.attachChild(this);
        Unsafe unsafe = dx.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof gs5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, wq7Var);
        }
    }

    public final defpackage.kq3 z(boolean r7, defpackage.ky5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uy5.z(boolean, ky5):kq3");
    }

    @Override
    public final kq3 invokeOnCompletion(st4 st4Var) {
        return z(true, new pw5(st4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(cr2 cr2Var) {
        throw cr2Var;
    }
}
