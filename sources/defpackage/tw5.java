package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class tw5 implements fw5, ih2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ex.a;
        b = unsafe.objectFieldOffset(tw5.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(tw5.class.getDeclaredField("_parentHandle$volatile"));
    }

    public tw5(boolean z) {
        z24 z24Var;
        if (z) {
            z24Var = vhd.g;
        } else {
            z24Var = vhd.f;
        }
        this._state$volatile = z24Var;
    }

    public static gh2 E(ze6 ze6Var) {
        while (ze6Var.i()) {
            ze6Var = ze6Var.h();
        }
        while (true) {
            ze6Var = ze6Var.g();
            if (!ze6Var.i()) {
                if (ze6Var instanceof gh2) {
                    return (gh2) ze6Var;
                }
                if (ze6Var instanceof lo7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof mw5) {
            mw5 mw5Var = (mw5) obj;
            if (mw5Var.d()) {
                return "Cancelling";
            }
            if (mw5Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof gq5) {
            if (((gq5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof hq2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(tw5 tw5Var, Throwable th) {
        CancellationException cancellationException;
        tw5Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new gw5(tw5Var.l(), th, tw5Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof pk0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == vhd.a) {
                return false;
            }
            if (N == vhd.b) {
                return true;
            }
        } while (N == vhd.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        hq2 hq2Var;
        do {
            N = N(v(), obj);
            if (N == vhd.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof hq2) {
                    hq2Var = (hq2) obj;
                } else {
                    hq2Var = null;
                }
                if (hq2Var != null) {
                    th = hq2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == vhd.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(lo7 lo7Var, Throwable th) {
        lo7Var.c(new j86(4), 4);
        Object f = lo7Var.f();
        f.getClass();
        ze6 ze6Var = (ze6) f;
        ?? r1 = 0;
        while (!ze6Var.equals(lo7Var)) {
            if ((ze6Var instanceof jw5) && ((jw5) ze6Var).k()) {
                try {
                    ((jw5) ze6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        hne.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + ze6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            ze6Var = ze6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(z24 z24Var) {
        fq5 fq5Var;
        ?? ze6Var = new ze6();
        if (z24Var.a) {
            fq5Var = ze6Var;
        } else {
            fq5Var = new fq5(ze6Var);
        }
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            tw5 tw5Var = this;
            z24 z24Var2 = z24Var;
            if (unsafe.compareAndSwapObject(tw5Var, j, z24Var2, fq5Var) || unsafe.getObjectVolatile(tw5Var, j) != z24Var2) {
                return;
            }
            this = tw5Var;
            z24Var = z24Var2;
        }
    }

    public final void J(jw5 jw5Var) {
        jw5 jw5Var2;
        tw5 tw5Var;
        ze6 ze6Var = new ze6();
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(ze6Var, ze6.b, jw5Var);
        long j = ze6.a;
        unsafe.putObjectVolatile(ze6Var, j, jw5Var);
        loop0: while (true) {
            if (jw5Var.f() != jw5Var) {
                jw5Var2 = jw5Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                jw5Var2 = jw5Var;
                if (unsafe2.compareAndSwapObject(jw5Var2, ze6.a, jw5Var, ze6Var)) {
                    ze6Var.e(jw5Var2);
                    break loop0;
                }
                tw5Var = this;
                jw5Var = jw5Var2;
                if (unsafe2.getObjectVolatile(jw5Var2, j) != jw5Var2) {
                    break;
                }
                this = tw5Var;
            }
            this = tw5Var;
        }
        ze6 g = jw5Var2.g();
        while (true) {
            Unsafe unsafe3 = ex.a;
            long j2 = b;
            tw5 tw5Var2 = this;
            if (unsafe3.compareAndSwapObject(tw5Var2, j2, jw5Var2, g) || unsafe3.getObjectVolatile(tw5Var2, j2) != jw5Var2) {
                return;
            }
            this = tw5Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof z24;
        long j = b;
        if (z) {
            if (((z24) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                tw5 tw5Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(tw5Var, b, obj2, vhd.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(tw5Var, j) == obj2) {
                    this = tw5Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            tw5 tw5Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof fq5) {
                lo7 lo7Var = ((fq5) obj3).a;
                do {
                    tw5 tw5Var3 = tw5Var2;
                    unsafe = ex.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(tw5Var3, b, obj4, lo7Var);
                    tw5Var2 = tw5Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(tw5Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        hq5 hq5Var;
        mw5 mw5Var;
        hq2 hq2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof gq5)) {
            return vhd.a;
        }
        if (((obj instanceof z24) || (obj instanceof jw5)) && !(obj instanceof gh2) && !(obj2 instanceof hq2)) {
            gq5 gq5Var = (gq5) obj;
            if (obj2 instanceof gq5) {
                hq5Var = new hq5((gq5) obj2);
            } else {
                hq5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                long j2 = b;
                tw5 tw5Var = this;
                if (unsafe2.compareAndSwapObject(tw5Var, j2, gq5Var, hq5Var)) {
                    tw5Var.G(obj2);
                    tw5Var.n(gq5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(tw5Var, j2) != gq5Var) {
                    return vhd.c;
                } else {
                    this = tw5Var;
                }
            }
        } else {
            tw5 tw5Var2 = this;
            gq5 gq5Var2 = (gq5) obj;
            lo7 u = tw5Var2.u(gq5Var2);
            if (u == null) {
                return vhd.c;
            }
            Throwable th = null;
            if (gq5Var2 instanceof mw5) {
                mw5Var = (mw5) gq5Var2;
            } else {
                mw5Var = null;
            }
            if (mw5Var == null) {
                mw5Var = new mw5(u, null);
            }
            mw5 mw5Var2 = mw5Var;
            synchronized (mw5Var2) {
                if (mw5Var2.e()) {
                    return vhd.a;
                }
                ex.a.putIntVolatile(mw5Var2, mw5.c, 1);
                if (mw5Var2 != gq5Var2) {
                    do {
                        unsafe = ex.a;
                        j = b;
                        tw5 tw5Var3 = tw5Var2;
                        tw5Var2 = tw5Var3;
                        if (!unsafe.compareAndSwapObject(tw5Var3, j, gq5Var2, mw5Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(tw5Var2, j) == gq5Var2);
                    return vhd.c;
                }
                boolean d = mw5Var2.d();
                if (obj2 instanceof hq2) {
                    hq2Var = (hq2) obj2;
                } else {
                    hq2Var = null;
                }
                if (hq2Var != null) {
                    mw5Var2.a(hq2Var.a);
                }
                Throwable c2 = mw5Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    tw5Var2.F(u, th);
                }
                gh2 E = E(u);
                if (E != null && tw5Var2.O(mw5Var2, E, obj2)) {
                    return vhd.b;
                }
                u.c(new j86(2), 2);
                gh2 E2 = E(u);
                if (E2 != null && tw5Var2.O(mw5Var2, E2, obj2)) {
                    return vhd.b;
                }
                return tw5Var2.p(mw5Var2, obj2);
            }
        }
    }

    public final boolean O(mw5 mw5Var, gh2 gh2Var, Object obj) {
        while (dte.c(gh2Var.e, false, new lw5(this, mw5Var, gh2Var, obj)) == mo7.a) {
            gh2Var = E(gh2Var);
            if (gh2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final fh2 attachChild(ih2 ih2Var) {
        tw5 tw5Var;
        hq2 hq2Var;
        hq2 hq2Var2;
        gh2 gh2Var = new gh2(ih2Var);
        gh2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof z24) {
                z24 z24Var = (z24) v;
                if (z24Var.a) {
                    while (true) {
                        Unsafe unsafe = ex.a;
                        long j = b;
                        tw5Var = this;
                        if (unsafe.compareAndSwapObject(tw5Var, j, v, gh2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(tw5Var, j) == v) {
                            this = tw5Var;
                        }
                    }
                } else {
                    tw5Var = this;
                    tw5Var.I(z24Var);
                }
                this = tw5Var;
            } else {
                tw5Var = this;
                boolean z = v instanceof gq5;
                mo7 mo7Var = mo7.a;
                Throwable th = null;
                if (z) {
                    lo7 b2 = ((gq5) v).b();
                    if (b2 == null) {
                        tw5Var.J((jw5) v);
                        this = tw5Var;
                    } else if (!b2.c(gh2Var, 7)) {
                        boolean c2 = b2.c(gh2Var, 3);
                        Object v2 = tw5Var.v();
                        if (v2 instanceof mw5) {
                            th = ((mw5) v2).c();
                        } else {
                            if (v2 instanceof hq2) {
                                hq2Var2 = (hq2) v2;
                            } else {
                                hq2Var2 = null;
                            }
                            if (hq2Var2 != null) {
                                th = hq2Var2.a;
                            }
                        }
                        gh2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return mo7Var;
                    }
                } else {
                    Object v3 = tw5Var.v();
                    if (v3 instanceof hq2) {
                        hq2Var = (hq2) v3;
                    } else {
                        hq2Var = null;
                    }
                    if (hq2Var != null) {
                        th = hq2Var.a;
                    }
                    gh2Var.l(th);
                    return mo7Var;
                }
            }
        }
        return gh2Var;
    }

    public final Object await(ix2 ix2Var) {
        return h(ix2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new gw5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof mw5) {
            Throwable c2 = ((mw5) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new gw5(concat, c2, this);
                }
                return cancellationException;
            }
            kr5.h(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof gq5)) {
            if (v instanceof hq2) {
                return M(this, ((hq2) v).a);
            }
            return new gw5(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            kr5.h(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final saa getChildren() {
        return new yaa(new pw5(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        hq2 hq2Var;
        Object v = v();
        if (!(v instanceof gq5)) {
            if (v instanceof hq2) {
                hq2Var = (hq2) v;
            } else {
                hq2Var = null;
            }
            if (hq2Var == null) {
                return null;
            }
            return hq2Var.a;
        }
        wtb.i("This job has not completed yet");
        return null;
    }

    @Override
    public final ux2 getKey() {
        return og5.c;
    }

    public final Object h(ix2 ix2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof gq5)) {
                if (!(v instanceof hq2)) {
                    return vhd.a(v);
                }
                throw ((hq2) v).a;
            }
        } while (K(v) < 0);
        kw5 kw5Var = new kw5(use.a(ix2Var), this);
        kw5Var.s();
        kw5Var.v(new sa1(dte.c(this, true, new xg9(kw5Var)), (byte) 2));
        return kw5Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw5.i(java.lang.Object):boolean");
    }

    @Override
    public final op3 invokeOnCompletion(boolean z, boolean z2, rs4 rs4Var) {
        jw5 ou5Var;
        if (z) {
            ou5Var = new nu5(rs4Var);
        } else {
            ou5Var = new ou5(rs4Var);
        }
        return z(z2, ou5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof gq5) && ((gq5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof hq2)) {
            if (!(v instanceof mw5) || !((mw5) v).d()) {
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
    public final Object join(ix2 ix2Var) {
        Object v;
        xbc xbcVar;
        do {
            v = v();
            boolean z = v instanceof gq5;
            xbcVar = xbc.a;
            if (!z) {
                dte.a(ix2Var.getContext());
                return xbcVar;
            }
        } while (K(v) < 0);
        xa1 xa1Var = new xa1(1, use.a(ix2Var));
        xa1Var.s();
        xa1Var.v(new sa1(dte.c(this, true, new yg9(xa1Var)), (byte) 2));
        Object q = xa1Var.q();
        ey2 ey2Var = ey2.a;
        if (q != ey2Var) {
            q = xbcVar;
        }
        if (q == ey2Var) {
            return q;
        }
        return xbcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            fh2 fh2Var = (fh2) ex.a.getObjectVolatile(this, a);
            if (fh2Var != null && fh2Var != mo7.a) {
                if (!fh2Var.a(th) && !z) {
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
    public final vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    public final void n(gq5 gq5Var, Object obj) {
        hq2 hq2Var;
        Throwable th;
        Unsafe unsafe = ex.a;
        long j = a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile((Object) this, j);
        if (fh2Var != null) {
            fh2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, mo7.a);
        }
        ?? r1 = 0;
        if (obj instanceof hq2) {
            hq2Var = (hq2) obj;
        } else {
            hq2Var = null;
        }
        if (hq2Var != null) {
            th = hq2Var.a;
        } else {
            th = null;
        }
        if (gq5Var instanceof jw5) {
            try {
                ((jw5) gq5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + gq5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        lo7 b2 = gq5Var.b();
        if (b2 != null) {
            b2.c(new j86(1), 1);
            Object f = b2.f();
            f.getClass();
            ze6 ze6Var = (ze6) f;
            while (!ze6Var.equals(b2)) {
                if (ze6Var instanceof jw5) {
                    try {
                        ((jw5) ze6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            hne.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + ze6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                ze6Var = ze6Var.g();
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
        tw5 tw5Var = (tw5) obj;
        Object v = tw5Var.v();
        CancellationException cancellationException = null;
        if (v instanceof mw5) {
            th = ((mw5) v).c();
        } else if (v instanceof hq2) {
            th = ((hq2) v).a;
        } else if (!(v instanceof gq5)) {
            th = null;
        } else {
            kr5.h(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new gw5("Parent job is ".concat(L(v)), th, tw5Var);
        }
        return cancellationException;
    }

    public final Object p(mw5 mw5Var, Object obj) {
        hq2 hq2Var;
        mw5 mw5Var2;
        Throwable th;
        Throwable r;
        hq5 hq5Var;
        tw5 tw5Var;
        mw5 mw5Var3;
        Throwable th2 = null;
        if (obj instanceof hq2) {
            hq2Var = (hq2) obj;
        } else {
            hq2Var = null;
        }
        if (hq2Var != null) {
            th2 = hq2Var.a;
        }
        synchronized (mw5Var) {
            try {
                mw5Var.d();
                ArrayList f = mw5Var.f(th2);
                r = r(mw5Var, f);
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
                                    hne.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        mw5Var2 = mw5Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                mw5Var2 = mw5Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new hq2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ex.a.compareAndSwapInt((hq2) obj, hq2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof gq5) {
            hq5Var = new hq5((gq5) obj);
        } else {
            hq5Var = obj;
        }
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            tw5Var = this;
            mw5Var3 = mw5Var;
            if (unsafe.compareAndSwapObject(tw5Var, j, mw5Var3, hq5Var) || unsafe.getObjectVolatile(tw5Var, j) != mw5Var3) {
                break;
            }
            this = tw5Var;
            mw5Var = mw5Var3;
        }
        tw5Var.n(mw5Var3, obj);
        return obj;
    }

    @Override
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof gq5)) {
            if (!(v instanceof hq2)) {
                return vhd.a(v);
            }
            throw ((hq2) v).a;
        }
        wtb.i("This job has not completed yet");
        return null;
    }

    public final Throwable r(mw5 mw5Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!mw5Var.d()) {
                return null;
            }
            return new gw5(l(), null, this);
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
        if (th2 instanceof cvb) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof cvb)) {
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
        return this instanceof eq2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + u93.a(this);
    }

    public final lo7 u(gq5 gq5Var) {
        lo7 b2 = gq5Var.b();
        if (b2 == null) {
            if (gq5Var instanceof z24) {
                return new ze6();
            }
            if (gq5Var instanceof jw5) {
                J((jw5) gq5Var);
                return null;
            }
            kr5.h(gq5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ex.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(fw5 fw5Var) {
        long j = a;
        mo7 mo7Var = mo7.a;
        if (fw5Var == null) {
            ex.a.putObjectVolatile(this, j, mo7Var);
            return;
        }
        fw5Var.start();
        fh2 attachChild = fw5Var.attachChild(this);
        Unsafe unsafe = ex.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof gq5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, mo7Var);
        }
    }

    public final defpackage.op3 z(boolean r7, defpackage.jw5 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw5.z(boolean, jw5):op3");
    }

    @Override
    public final op3 invokeOnCompletion(rs4 rs4Var) {
        return z(true, new ou5(rs4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(iq2 iq2Var) {
        throw iq2Var;
    }
}
