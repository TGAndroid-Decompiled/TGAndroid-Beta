package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class v86 implements h86, ql2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = ez.a;
        b = unsafe.objectFieldOffset(v86.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(v86.class.getDeclaredField("_parentHandle$volatile"));
    }

    public v86(boolean z) {
        r94 r94Var;
        if (z) {
            r94Var = e3e.g;
        } else {
            r94Var = e3e.f;
        }
        this._state$volatile = r94Var;
    }

    public static ol2 E(fr6 fr6Var) {
        while (fr6Var.i()) {
            fr6Var = fr6Var.h();
        }
        while (true) {
            fr6Var = fr6Var.g();
            if (!fr6Var.i()) {
                if (fr6Var instanceof ol2) {
                    return (ol2) fr6Var;
                }
                if (fr6Var instanceof o28) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof o86) {
            o86 o86Var = (o86) obj;
            if (o86Var.d()) {
                return "Cancelling";
            }
            if (o86Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof v16) {
            if (((v16) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof ru2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(v86 v86Var, Throwable th) {
        CancellationException cancellationException;
        v86Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new i86(v86Var.l(), th, v86Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof qn0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == e3e.a) {
                return false;
            }
            if (N == e3e.b) {
                return true;
            }
        } while (N == e3e.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        ru2 ru2Var;
        do {
            N = N(v(), obj);
            if (N == e3e.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof ru2) {
                    ru2Var = (ru2) obj;
                } else {
                    ru2Var = null;
                }
                if (ru2Var != null) {
                    th = ru2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == e3e.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(o28 o28Var, Throwable th) {
        o28Var.c(new mk6(4), 4);
        Object f = o28Var.f();
        f.getClass();
        fr6 fr6Var = (fr6) f;
        ?? r1 = 0;
        while (!fr6Var.equals(o28Var)) {
            if ((fr6Var instanceof l86) && ((l86) fr6Var).k()) {
                try {
                    ((l86) fr6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        i9f.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + fr6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            fr6Var = fr6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(r94 r94Var) {
        u16 u16Var;
        ?? fr6Var = new fr6();
        if (r94Var.a) {
            u16Var = fr6Var;
        } else {
            u16Var = new u16(fr6Var);
        }
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            v86 v86Var = this;
            r94 r94Var2 = r94Var;
            if (unsafe.compareAndSwapObject(v86Var, j, r94Var2, u16Var) || unsafe.getObjectVolatile(v86Var, j) != r94Var2) {
                return;
            }
            this = v86Var;
            r94Var = r94Var2;
        }
    }

    public final void J(l86 l86Var) {
        l86 l86Var2;
        v86 v86Var;
        fr6 fr6Var = new fr6();
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(fr6Var, fr6.b, l86Var);
        long j = fr6.a;
        unsafe.putObjectVolatile(fr6Var, j, l86Var);
        loop0: while (true) {
            if (l86Var.f() != l86Var) {
                l86Var2 = l86Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                l86Var2 = l86Var;
                if (unsafe2.compareAndSwapObject(l86Var2, fr6.a, l86Var, fr6Var)) {
                    fr6Var.e(l86Var2);
                    break loop0;
                }
                v86Var = this;
                l86Var = l86Var2;
                if (unsafe2.getObjectVolatile(l86Var2, j) != l86Var2) {
                    break;
                }
                this = v86Var;
            }
            this = v86Var;
        }
        fr6 g = l86Var2.g();
        while (true) {
            Unsafe unsafe3 = ez.a;
            long j2 = b;
            v86 v86Var2 = this;
            if (unsafe3.compareAndSwapObject(v86Var2, j2, l86Var2, g) || unsafe3.getObjectVolatile(v86Var2, j2) != l86Var2) {
                return;
            }
            this = v86Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof r94;
        long j = b;
        if (z) {
            if (((r94) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                v86 v86Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(v86Var, b, obj2, e3e.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(v86Var, j) == obj2) {
                    this = v86Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            v86 v86Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof u16) {
                o28 o28Var = ((u16) obj3).a;
                do {
                    v86 v86Var3 = v86Var2;
                    unsafe = ez.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(v86Var3, b, obj4, o28Var);
                    v86Var2 = v86Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(v86Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        w16 w16Var;
        o86 o86Var;
        ru2 ru2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof v16)) {
            return e3e.a;
        }
        if (((obj instanceof r94) || (obj instanceof l86)) && !(obj instanceof ol2) && !(obj2 instanceof ru2)) {
            v16 v16Var = (v16) obj;
            if (obj2 instanceof v16) {
                w16Var = new w16((v16) obj2);
            } else {
                w16Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                long j2 = b;
                v86 v86Var = this;
                if (unsafe2.compareAndSwapObject(v86Var, j2, v16Var, w16Var)) {
                    v86Var.G(obj2);
                    v86Var.n(v16Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(v86Var, j2) != v16Var) {
                    return e3e.c;
                } else {
                    this = v86Var;
                }
            }
        } else {
            v86 v86Var2 = this;
            v16 v16Var2 = (v16) obj;
            o28 u = v86Var2.u(v16Var2);
            if (u == null) {
                return e3e.c;
            }
            Throwable th = null;
            if (v16Var2 instanceof o86) {
                o86Var = (o86) v16Var2;
            } else {
                o86Var = null;
            }
            if (o86Var == null) {
                o86Var = new o86(u, null);
            }
            o86 o86Var2 = o86Var;
            synchronized (o86Var2) {
                if (o86Var2.e()) {
                    return e3e.a;
                }
                ez.a.putIntVolatile(o86Var2, o86.c, 1);
                if (o86Var2 != v16Var2) {
                    do {
                        unsafe = ez.a;
                        j = b;
                        v86 v86Var3 = v86Var2;
                        v86Var2 = v86Var3;
                        if (!unsafe.compareAndSwapObject(v86Var3, j, v16Var2, o86Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(v86Var2, j) == v16Var2);
                    return e3e.c;
                }
                boolean d = o86Var2.d();
                if (obj2 instanceof ru2) {
                    ru2Var = (ru2) obj2;
                } else {
                    ru2Var = null;
                }
                if (ru2Var != null) {
                    o86Var2.a(ru2Var.a);
                }
                Throwable c2 = o86Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    v86Var2.F(u, th);
                }
                ol2 E = E(u);
                if (E != null && v86Var2.O(o86Var2, E, obj2)) {
                    return e3e.b;
                }
                u.c(new mk6(2), 2);
                ol2 E2 = E(u);
                if (E2 != null && v86Var2.O(o86Var2, E2, obj2)) {
                    return e3e.b;
                }
                return v86Var2.p(o86Var2, obj2);
            }
        }
    }

    public final boolean O(o86 o86Var, ol2 ol2Var, Object obj) {
        while (qff.c(ol2Var.e, false, new n86(this, o86Var, ol2Var, obj)) == p28.a) {
            ol2Var = E(ol2Var);
            if (ol2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final nl2 attachChild(ql2 ql2Var) {
        v86 v86Var;
        ru2 ru2Var;
        ru2 ru2Var2;
        ol2 ol2Var = new ol2(ql2Var);
        ol2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof r94) {
                r94 r94Var = (r94) v;
                if (r94Var.a) {
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j = b;
                        v86Var = this;
                        if (unsafe.compareAndSwapObject(v86Var, j, v, ol2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(v86Var, j) == v) {
                            this = v86Var;
                        }
                    }
                } else {
                    v86Var = this;
                    v86Var.I(r94Var);
                }
                this = v86Var;
            } else {
                v86Var = this;
                boolean z = v instanceof v16;
                p28 p28Var = p28.a;
                Throwable th = null;
                if (z) {
                    o28 b2 = ((v16) v).b();
                    if (b2 == null) {
                        v86Var.J((l86) v);
                        this = v86Var;
                    } else if (!b2.c(ol2Var, 7)) {
                        boolean c2 = b2.c(ol2Var, 3);
                        Object v2 = v86Var.v();
                        if (v2 instanceof o86) {
                            th = ((o86) v2).c();
                        } else {
                            if (v2 instanceof ru2) {
                                ru2Var2 = (ru2) v2;
                            } else {
                                ru2Var2 = null;
                            }
                            if (ru2Var2 != null) {
                                th = ru2Var2.a;
                            }
                        }
                        ol2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return p28Var;
                    }
                } else {
                    Object v3 = v86Var.v();
                    if (v3 instanceof ru2) {
                        ru2Var = (ru2) v3;
                    } else {
                        ru2Var = null;
                    }
                    if (ru2Var != null) {
                        th = ru2Var.a;
                    }
                    ol2Var.l(th);
                    return p28Var;
                }
            }
        }
        return ol2Var;
    }

    public final Object await(x13 x13Var) {
        return h(x13Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new i86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof o86) {
            Throwable c2 = ((o86) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new i86(concat, c2, this);
                }
                return cancellationException;
            }
            ff5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof v16)) {
            if (v instanceof ru2) {
                return M(this, ((ru2) v).a);
            }
            return new i86(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            ff5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final tqa getChildren() {
        return new cra(new r86(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        ru2 ru2Var;
        Object v = v();
        if (!(v instanceof v16)) {
            if (v instanceof ru2) {
                ru2Var = (ru2) v;
            } else {
                ru2Var = null;
            }
            if (ru2Var == null) {
                return null;
            }
            return ru2Var.a;
        }
        w5c.h("This job has not completed yet");
        return null;
    }

    @Override
    public final j23 getKey() {
        return nu7.b;
    }

    public final Object h(x13 x13Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof v16)) {
                if (!(v instanceof ru2)) {
                    return e3e.a(v);
                }
                throw ((ru2) v).a;
            }
        } while (K(v) < 0);
        m86 m86Var = new m86(jef.a(x13Var), this);
        m86Var.s();
        m86Var.v(new ud1(qff.c(this, true, new aw9(m86Var)), (byte) 2));
        return m86Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v86.i(java.lang.Object):boolean");
    }

    @Override
    public final aw3 invokeOnCompletion(boolean z, boolean z2, c15 c15Var) {
        l86 n66Var;
        if (z) {
            n66Var = new m66(c15Var);
        } else {
            n66Var = new n66(c15Var);
        }
        return z(z2, n66Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof v16) && ((v16) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof ru2)) {
            if (!(v instanceof o86) || !((o86) v).d()) {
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
    public final Object join(x13 x13Var) {
        Object v;
        nuc nucVar;
        do {
            v = v();
            boolean z = v instanceof v16;
            nucVar = nuc.a;
            if (!z) {
                qff.a(x13Var.getContext());
                return nucVar;
            }
        } while (K(v) < 0);
        zd1 zd1Var = new zd1(1, jef.a(x13Var));
        zd1Var.s();
        zd1Var.v(new ud1(qff.c(this, true, new bw9(zd1Var)), (byte) 2));
        Object q = zd1Var.q();
        t23 t23Var = t23.a;
        if (q != t23Var) {
            q = nucVar;
        }
        if (q == t23Var) {
            return q;
        }
        return nucVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            nl2 nl2Var = (nl2) ez.a.getObjectVolatile(this, a);
            if (nl2Var != null && nl2Var != p28.a) {
                if (!nl2Var.a(th) && !z) {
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
    public final k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    public final void n(v16 v16Var, Object obj) {
        ru2 ru2Var;
        Throwable th;
        Unsafe unsafe = ez.a;
        long j = a;
        nl2 nl2Var = (nl2) unsafe.getObjectVolatile((Object) this, j);
        if (nl2Var != null) {
            nl2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, p28.a);
        }
        ?? r1 = 0;
        if (obj instanceof ru2) {
            ru2Var = (ru2) obj;
        } else {
            ru2Var = null;
        }
        if (ru2Var != null) {
            th = ru2Var.a;
        } else {
            th = null;
        }
        if (v16Var instanceof l86) {
            try {
                ((l86) v16Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + v16Var + " for " + ((Object) this), th2));
                return;
            }
        }
        o28 b2 = v16Var.b();
        if (b2 != null) {
            b2.c(new mk6(1), 1);
            Object f = b2.f();
            f.getClass();
            fr6 fr6Var = (fr6) f;
            while (!fr6Var.equals(b2)) {
                if (fr6Var instanceof l86) {
                    try {
                        ((l86) fr6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            i9f.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + fr6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                fr6Var = fr6Var.g();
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
        v86 v86Var = (v86) obj;
        Object v = v86Var.v();
        CancellationException cancellationException = null;
        if (v instanceof o86) {
            th = ((o86) v).c();
        } else if (v instanceof ru2) {
            th = ((ru2) v).a;
        } else if (!(v instanceof v16)) {
            th = null;
        } else {
            ff5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new i86("Parent job is ".concat(L(v)), th, v86Var);
        }
        return cancellationException;
    }

    public final Object p(o86 o86Var, Object obj) {
        ru2 ru2Var;
        o86 o86Var2;
        Throwable th;
        Throwable r;
        w16 w16Var;
        v86 v86Var;
        o86 o86Var3;
        Throwable th2 = null;
        if (obj instanceof ru2) {
            ru2Var = (ru2) obj;
        } else {
            ru2Var = null;
        }
        if (ru2Var != null) {
            th2 = ru2Var.a;
        }
        synchronized (o86Var) {
            try {
                o86Var.d();
                ArrayList f = o86Var.f(th2);
                r = r(o86Var, f);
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
                                    i9f.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        o86Var2 = o86Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                o86Var2 = o86Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new ru2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            ez.a.compareAndSwapInt((ru2) obj, ru2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof v16) {
            w16Var = new w16((v16) obj);
        } else {
            w16Var = obj;
        }
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            v86Var = this;
            o86Var3 = o86Var;
            if (unsafe.compareAndSwapObject(v86Var, j, o86Var3, w16Var) || unsafe.getObjectVolatile(v86Var, j) != o86Var3) {
                break;
            }
            this = v86Var;
            o86Var = o86Var3;
        }
        v86Var.n(o86Var3, obj);
        return obj;
    }

    @Override
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof v16)) {
            if (!(v instanceof ru2)) {
                return e3e.a(v);
            }
            throw ((ru2) v).a;
        }
        w5c.h("This job has not completed yet");
        return null;
    }

    public final Throwable r(o86 o86Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!o86Var.d()) {
                return null;
            }
            return new i86(l(), null, this);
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
        if (th2 instanceof mdc) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof mdc)) {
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
        return this instanceof ou2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + qe3.a(this);
    }

    public final o28 u(v16 v16Var) {
        o28 b2 = v16Var.b();
        if (b2 == null) {
            if (v16Var instanceof r94) {
                return new fr6();
            }
            if (v16Var instanceof l86) {
                J((l86) v16Var);
                return null;
            }
            ff5.j(v16Var, "State should have list: ");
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

    public final void y(h86 h86Var) {
        long j = a;
        p28 p28Var = p28.a;
        if (h86Var == null) {
            ez.a.putObjectVolatile(this, j, p28Var);
            return;
        }
        h86Var.start();
        nl2 attachChild = h86Var.attachChild(this);
        Unsafe unsafe = ez.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof v16)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, p28Var);
        }
    }

    public final defpackage.aw3 z(boolean r7, defpackage.l86 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v86.z(boolean, l86):aw3");
    }

    @Override
    public final aw3 invokeOnCompletion(c15 c15Var) {
        return z(true, new n66(c15Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(su2 su2Var) {
        throw su2Var;
    }
}
