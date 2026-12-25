package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class s86 implements e86, ol2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ez.a;
        b = unsafe.objectFieldOffset(s86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(s86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public s86(boolean z) {
        p94 p94Var;
        if (z) {
            p94Var = w1e.g;
        } else {
            p94Var = w1e.f;
        }
        this._state$volatile = p94Var;
    }

    public static ml2 E(cr6 cr6Var) {
        while (cr6Var.i()) {
            cr6Var = cr6Var.h();
        }
        while (true) {
            cr6Var = cr6Var.g();
            if (!cr6Var.i()) {
                if (cr6Var instanceof ml2) {
                    return (ml2) cr6Var;
                }
                if (cr6Var instanceof b28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof l86) {
            l86 l86Var = (l86) obj;
            if (l86Var.d()) {
                return "Cancelling";
            }
            if (l86Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof r16) {
            if (((r16) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof pu2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(s86 s86Var, Throwable th) {
        CancellationException cancellationException;
        s86Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new f86(s86Var.l(), th, s86Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof pn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == w1e.a) {
                return false;
            }
            if (N == w1e.b) {
                return true;
            }
        } while (N == w1e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        pu2 pu2Var;
        do {
            N = N(v(), obj);
            if (N == w1e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof pu2) {
                    pu2Var = (pu2) obj;
                } else {
                    pu2Var = null;
                }
                if (pu2Var != null) {
                    th = pu2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == w1e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(b28 b28Var, Throwable th) {
        b28Var.c(new kk6(4), 4);
        Object f = b28Var.f();
        f.getClass();
        cr6 cr6Var = (cr6) f;
        ?? r1 = 0;
        while (!cr6Var.equals(b28Var)) {
            if ((cr6Var instanceof i86) && ((i86) cr6Var).k()) {
                try {
                    ((i86) cr6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        b8f.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + cr6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            cr6Var = cr6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(p94 p94Var) {
        q16 q16Var;
        ?? cr6Var = new cr6();
        if (p94Var.a) {
            q16Var = cr6Var;
        } else {
            q16Var = new q16(cr6Var);
        }
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            s86 s86Var = this;
            p94 p94Var2 = p94Var;
            if (unsafe.compareAndSwapObject(s86Var, j, p94Var2, q16Var) || unsafe.getObjectVolatile(s86Var, j) != p94Var2) {
                return;
            }
            this = s86Var;
            p94Var = p94Var2;
        }
    }

    public final void J(i86 i86Var) {
        i86 i86Var2;
        s86 s86Var;
        cr6 cr6Var = new cr6();
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(cr6Var, cr6.b, i86Var);
        long j = cr6.a;
        unsafe.putObjectVolatile(cr6Var, j, i86Var);
        loop0: while (true) {
            if (i86Var.f() != i86Var) {
                i86Var2 = i86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                i86Var2 = i86Var;
                if (unsafe2.compareAndSwapObject(i86Var2, cr6.a, i86Var, cr6Var)) {
                    cr6Var.e(i86Var2);
                    break loop0;
                }
                s86Var = this;
                i86Var = i86Var2;
                if (unsafe2.getObjectVolatile(i86Var2, j) != i86Var2) {
                    break;
                }
                this = s86Var;
            }
            this = s86Var;
        }
        cr6 g = i86Var2.g();
        while (true) {
            Unsafe unsafe3 = ez.a;
            long j2 = b;
            s86 s86Var2 = this;
            if (unsafe3.compareAndSwapObject(s86Var2, j2, i86Var2, g) || unsafe3.getObjectVolatile(s86Var2, j2) != i86Var2) {
                return;
            }
            this = s86Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof p94;
        long j = b;
        if (z) {
            if (((p94) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                s86 s86Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(s86Var, b, obj2, w1e.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(s86Var, j) == obj2) {
                    this = s86Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            s86 s86Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof q16) {
                b28 b28Var = ((q16) obj3).a;
                do {
                    s86 s86Var3 = s86Var2;
                    unsafe = ez.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(s86Var3, b, obj4, b28Var);
                    s86Var2 = s86Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(s86Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        s16 s16Var;
        l86 l86Var;
        pu2 pu2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof r16)) {
            return w1e.a;
        }
        if (((obj instanceof p94) || (obj instanceof i86)) && !(obj instanceof ml2) && !(obj2 instanceof pu2)) {
            r16 r16Var = (r16) obj;
            if (obj2 instanceof r16) {
                s16Var = new s16((r16) obj2);
            } else {
                s16Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                long j2 = b;
                s86 s86Var = this;
                if (unsafe2.compareAndSwapObject(s86Var, j2, r16Var, s16Var)) {
                    s86Var.G(obj2);
                    s86Var.n(r16Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(s86Var, j2) != r16Var) {
                    return w1e.c;
                } else {
                    this = s86Var;
                }
            }
        } else {
            s86 s86Var2 = this;
            r16 r16Var2 = (r16) obj;
            b28 u = s86Var2.u(r16Var2);
            if (u == null) {
                return w1e.c;
            }
            Throwable th = null;
            if (r16Var2 instanceof l86) {
                l86Var = (l86) r16Var2;
            } else {
                l86Var = null;
            }
            if (l86Var == null) {
                l86Var = new l86(u, null);
            }
            l86 l86Var2 = l86Var;
            synchronized (l86Var2) {
                if (l86Var2.e()) {
                    return w1e.a;
                }
                ez.a.putIntVolatile(l86Var2, l86.c, 1);
                if (l86Var2 != r16Var2) {
                    do {
                        unsafe = ez.a;
                        j = b;
                        s86 s86Var3 = s86Var2;
                        s86Var2 = s86Var3;
                        if (!unsafe.compareAndSwapObject(s86Var3, j, r16Var2, l86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(s86Var2, j) == r16Var2);
                    return w1e.c;
                }
                boolean d = l86Var2.d();
                if (obj2 instanceof pu2) {
                    pu2Var = (pu2) obj2;
                } else {
                    pu2Var = null;
                }
                if (pu2Var != null) {
                    l86Var2.a(pu2Var.a);
                }
                Throwable c2 = l86Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    s86Var2.F(u, th);
                }
                ml2 E = E(u);
                if (E != null && s86Var2.O(l86Var2, E, obj2)) {
                    return w1e.b;
                }
                u.c(new kk6(2), 2);
                ml2 E2 = E(u);
                if (E2 != null && s86Var2.O(l86Var2, E2, obj2)) {
                    return w1e.b;
                }
                return s86Var2.p(l86Var2, obj2);
            }
        }
    }

    public final boolean O(l86 l86Var, ml2 ml2Var, Object obj) {
        while (ief.c(ml2Var.e, false, new k86(this, l86Var, ml2Var, obj)) == c28.a) {
            ml2Var = E(ml2Var);
            if (ml2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final ll2 attachChild(ol2 ol2Var) {
        s86 s86Var;
        pu2 pu2Var;
        pu2 pu2Var2;
        ml2 ml2Var = new ml2(ol2Var);
        ml2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof p94) {
                p94 p94Var = (p94) v;
                if (p94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        s86Var = this;
                        if (unsafe.compareAndSwapObject(s86Var, j, v, ml2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(s86Var, j) == v) {
                            this = s86Var;
                        }
                    }
                } else {
                    s86Var = this;
                    s86Var.I(p94Var);
                }
                this = s86Var;
            } else {
                s86Var = this;
                boolean z = v instanceof r16;
                c28 c28Var = c28.a;
                Throwable th = null;
                if (z) {
                    b28 b2 = ((r16) v).b();
                    if (b2 == null) {
                        s86Var.J((i86) v);
                        this = s86Var;
                    } else if (!b2.c(ml2Var, 7)) {
                        boolean c2 = b2.c(ml2Var, 3);
                        Object v2 = s86Var.v();
                        if (v2 instanceof l86) {
                            th = ((l86) v2).c();
                        } else {
                            if (v2 instanceof pu2) {
                                pu2Var2 = (pu2) v2;
                            } else {
                                pu2Var2 = null;
                            }
                            if (pu2Var2 != null) {
                                th = pu2Var2.a;
                            }
                        }
                        ml2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return c28Var;
                    }
                } else {
                    Object v3 = s86Var.v();
                    if (v3 instanceof pu2) {
                        pu2Var = (pu2) v3;
                    } else {
                        pu2Var = null;
                    }
                    if (pu2Var != null) {
                        th = pu2Var.a;
                    }
                    ml2Var.l(th);
                    return c28Var;
                }
            }
        }
        return ml2Var;
    }

    public final Object await(v13 v13Var) {
        return h(v13Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new f86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final g23 get(h23 h23Var) {
        return q1f.a(this, h23Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof l86) {
            Throwable c2 = ((l86) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new f86(concat, c2, this);
                }
                return cancellationException;
            }
            bf5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof r16)) {
            if (v instanceof pu2) {
                return M(this, ((pu2) v).a);
            }
            return new f86(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            bf5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final tpa getChildren() {
        return new cqa(new o86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        pu2 pu2Var;
        Object v = v();
        if (!(v instanceof r16)) {
            if (v instanceof pu2) {
                pu2Var = (pu2) v;
            } else {
                pu2Var = null;
            }
            if (pu2Var == null) {
                return null;
            }
            return pu2Var.a;
        }
        qac.g("This job has not completed yet");
        return null;
    }

    @Override
    public final h23 getKey() {
        return zt7.b;
    }

    public final Object h(v13 v13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof r16)) {
                if (!(v instanceof pu2)) {
                    return w1e.a(v);
                }
                throw ((pu2) v).a;
            }
        } while (K(v) < 0);
        j86 j86Var = new j86(fdf.a(v13Var), this);
        j86Var.s();
        j86Var.v(new sd1(ief.c(this, true, new av9(j86Var)), (byte) 2));
        return j86Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s86.i(java.lang.Object):boolean");
    }

    @Override
    public final yv3 invokeOnCompletion(boolean z, boolean z2, a15 a15Var) {
        i86 k66Var;
        if (z) {
            k66Var = new j66(a15Var);
        } else {
            k66Var = new k66(a15Var);
        }
        return z(z2, k66Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof r16) && ((r16) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof pu2)) {
            if (!(v instanceof l86) || !((l86) v).d()) {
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
    public final Object join(v13 v13Var) {
        Object v;
        etc etcVar;
        do {
            v = v();
            boolean z = v instanceof r16;
            etcVar = etc.a;
            if (!z) {
                ief.a(v13Var.getContext());
                return etcVar;
            }
        } while (K(v) < 0);
        xd1 xd1Var = new xd1(1, fdf.a(v13Var));
        xd1Var.s();
        xd1Var.v(new sd1(ief.c(this, true, new bv9(xd1Var)), (byte) 2));
        Object q = xd1Var.q();
        r23 r23Var = r23.a;
        if (q != r23Var) {
            q = etcVar;
        }
        if (q == r23Var) {
            return q;
        }
        return etcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            ll2 ll2Var = (ll2) ez.a.getObjectVolatile(this, a);
            if (ll2Var != null && ll2Var != c28.a) {
                if (!ll2Var.a(th) && !z) {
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
    public final i23 minusKey(h23 h23Var) {
        return q1f.b(this, h23Var);
    }

    public final void n(r16 r16Var, Object obj) {
        pu2 pu2Var;
        Throwable th;
        Unsafe unsafe = ez.a;
        long j = a;
        ll2 ll2Var = (ll2) unsafe.getObjectVolatile((Object) this, j);
        if (ll2Var != null) {
            ll2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, c28.a);
        }
        ?? r1 = 0;
        if (obj instanceof pu2) {
            pu2Var = (pu2) obj;
        } else {
            pu2Var = null;
        }
        if (pu2Var != null) {
            th = pu2Var.a;
        } else {
            th = null;
        }
        if (r16Var instanceof i86) {
            try {
                ((i86) r16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + r16Var + " for " + ((Object) this), th2));
                return;
            }
        }
        b28 b2 = r16Var.b();
        if (b2 != null) {
            b2.c(new kk6(1), 1);
            Object f = b2.f();
            f.getClass();
            cr6 cr6Var = (cr6) f;
            while (!cr6Var.equals(b2)) {
                if (cr6Var instanceof i86) {
                    try {
                        ((i86) cr6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            b8f.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + cr6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                cr6Var = cr6Var.g();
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
        s86 s86Var = (s86) obj;
        Object v = s86Var.v();
        CancellationException cancellationException = null;
        if (v instanceof l86) {
            th = ((l86) v).c();
        } else if (v instanceof pu2) {
            th = ((pu2) v).a;
        } else if (!(v instanceof r16)) {
            th = null;
        } else {
            bf5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new f86("Parent job is ".concat(L(v)), th, s86Var);
        }
        return cancellationException;
    }

    public final Object p(l86 l86Var, Object obj) {
        pu2 pu2Var;
        l86 l86Var2;
        Throwable th;
        Throwable r;
        s16 s16Var;
        s86 s86Var;
        l86 l86Var3;
        Throwable th2 = null;
        if (obj instanceof pu2) {
            pu2Var = (pu2) obj;
        } else {
            pu2Var = null;
        }
        if (pu2Var != null) {
            th2 = pu2Var.a;
        }
        synchronized (l86Var) {
            try {
                l86Var.d();
                ArrayList f = l86Var.f(th2);
                r = r(l86Var, f);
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
                                    b8f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        l86Var2 = l86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                l86Var2 = l86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new pu2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ez.a.compareAndSwapInt((pu2) obj, pu2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof r16) {
            s16Var = new s16((r16) obj);
        } else {
            s16Var = obj;
        }
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            s86Var = this;
            l86Var3 = l86Var;
            if (unsafe.compareAndSwapObject(s86Var, j, l86Var3, s16Var) || unsafe.getObjectVolatile(s86Var, j) != l86Var3) {
                break;
            }
            this = s86Var;
            l86Var = l86Var3;
        }
        s86Var.n(l86Var3, obj);
        return obj;
    }

    @Override
    public final i23 plus(i23 i23Var) {
        return q1f.c(this, i23Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof r16)) {
            if (!(v instanceof pu2)) {
                return w1e.a(v);
            }
            throw ((pu2) v).a;
        }
        qac.g("This job has not completed yet");
        return null;
    }

    public final Throwable r(l86 l86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!l86Var.d()) {
                return null;
            }
            return new f86(l(), null, this);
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
        if (th2 instanceof ccc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof ccc)) {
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
        return this instanceof mu2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + oe3.a(this);
    }

    public final b28 u(r16 r16Var) {
        b28 b2 = r16Var.b();
        if (b2 == null) {
            if (r16Var instanceof p94) {
                return new cr6();
            }
            if (r16Var instanceof i86) {
                J((i86) r16Var);
                return null;
            }
            bf5.j(r16Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return ez.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(e86 e86Var) {
        long j = a;
        c28 c28Var = c28.a;
        if (e86Var == null) {
            ez.a.putObjectVolatile(this, j, c28Var);
            return;
        }
        e86Var.start();
        ll2 attachChild = e86Var.attachChild(this);
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof r16)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, c28Var);
        }
    }

    public final defpackage.yv3 z(boolean r7, defpackage.i86 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s86.z(boolean, i86):yv3");
    }

    @Override
    public final yv3 invokeOnCompletion(a15 a15Var) {
        return z(true, new k66(a15Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(qu2 qu2Var) {
        throw qu2Var;
    }
}
