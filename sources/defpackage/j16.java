package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public abstract class j16 implements v06, yi2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _parentHandle$volatile;
    private volatile Object _state$volatile;

    static {
        Unsafe unsafe = cy.a;
        b = unsafe.objectFieldOffset(j16.class.getDeclaredField("_state$volatile"));
        a = unsafe.objectFieldOffset(j16.class.getDeclaredField("_parentHandle$volatile"));
    }

    public j16(boolean z) {
        c54 c54Var;
        if (z) {
            c54Var = jod.g;
        } else {
            c54Var = jod.f;
        }
        this._state$volatile = c54Var;
    }

    public static wi2 E(rj6 rj6Var) {
        while (rj6Var.i()) {
            rj6Var = rj6Var.h();
        }
        while (true) {
            rj6Var = rj6Var.g();
            if (!rj6Var.i()) {
                if (rj6Var instanceof wi2) {
                    return (wi2) rj6Var;
                }
                if (rj6Var instanceof ku7) {
                    return null;
                }
            }
        }
    }

    public static String L(Object obj) {
        if (obj instanceof c16) {
            c16 c16Var = (c16) obj;
            if (c16Var.d()) {
                return "Cancelling";
            }
            if (c16Var.e()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof uu5) {
            if (((uu5) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof yr2) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException M(j16 j16Var, Throwable th) {
        CancellationException cancellationException;
        j16Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new w06(j16Var.l(), th, j16Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return this instanceof yl0;
    }

    public final boolean B(Object obj) {
        Object N;
        do {
            N = N(v(), obj);
            if (N == jod.a) {
                return false;
            }
            if (N == jod.b) {
                return true;
            }
        } while (N == jod.c);
        f(N);
        return true;
    }

    public final Object C(Object obj) {
        Object N;
        yr2 yr2Var;
        do {
            N = N(v(), obj);
            if (N == jod.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof yr2) {
                    yr2Var = (yr2) obj;
                } else {
                    yr2Var = null;
                }
                if (yr2Var != null) {
                    th = yr2Var.a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (N == jod.c);
        return N;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    public final void F(ku7 ku7Var, Throwable th) {
        ku7Var.c(new zc6(4), 4);
        Object f = ku7Var.f();
        f.getClass();
        rj6 rj6Var = (rj6) f;
        ?? r1 = 0;
        while (!rj6Var.equals(ku7Var)) {
            if ((rj6Var instanceof z06) && ((z06) rj6Var).k()) {
                try {
                    ((z06) rj6Var).l(th);
                } catch (Throwable th2) {
                    if (r1 != 0) {
                        ute.a(r1, th2);
                    } else {
                        r1 = new RuntimeException("Exception in completion handler " + rj6Var + " for " + ((Object) this), th2);
                    }
                }
            }
            rj6Var = rj6Var.g();
            r1 = r1;
        }
        if (r1 != 0) {
            x(r1);
        }
        k(th);
    }

    public final void I(c54 c54Var) {
        tu5 tu5Var;
        ?? rj6Var = new rj6();
        if (c54Var.a) {
            tu5Var = rj6Var;
        } else {
            tu5Var = new tu5(rj6Var);
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            j16 j16Var = this;
            c54 c54Var2 = c54Var;
            if (unsafe.compareAndSwapObject(j16Var, j, c54Var2, tu5Var) || unsafe.getObjectVolatile(j16Var, j) != c54Var2) {
                return;
            }
            this = j16Var;
            c54Var = c54Var2;
        }
    }

    public final void J(z06 z06Var) {
        z06 z06Var2;
        j16 j16Var;
        rj6 rj6Var = new rj6();
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(rj6Var, rj6.b, z06Var);
        long j = rj6.a;
        unsafe.putObjectVolatile(rj6Var, j, z06Var);
        loop0: while (true) {
            if (z06Var.f() != z06Var) {
                z06Var2 = z06Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                z06Var2 = z06Var;
                if (unsafe2.compareAndSwapObject(z06Var2, rj6.a, z06Var, rj6Var)) {
                    rj6Var.e(z06Var2);
                    break loop0;
                }
                j16Var = this;
                z06Var = z06Var2;
                if (unsafe2.getObjectVolatile(z06Var2, j) != z06Var2) {
                    break;
                }
                this = j16Var;
            }
            this = j16Var;
        }
        rj6 g = z06Var2.g();
        while (true) {
            Unsafe unsafe3 = cy.a;
            long j2 = b;
            j16 j16Var2 = this;
            if (unsafe3.compareAndSwapObject(j16Var2, j2, z06Var2, g) || unsafe3.getObjectVolatile(j16Var2, j2) != z06Var2) {
                return;
            }
            this = j16Var2;
        }
    }

    public final int K(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof c54;
        long j = b;
        if (z) {
            if (((c54) obj).a) {
                return 0;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                j16 j16Var = this;
                Object obj2 = obj;
                if (unsafe2.compareAndSwapObject(j16Var, b, obj2, jod.g)) {
                    return 1;
                }
                if (unsafe2.getObjectVolatile(j16Var, j) == obj2) {
                    this = j16Var;
                    obj = obj2;
                } else {
                    return -1;
                }
            }
        } else {
            j16 j16Var2 = this;
            Object obj3 = obj;
            if (obj3 instanceof tu5) {
                ku7 ku7Var = ((tu5) obj3).a;
                do {
                    j16 j16Var3 = j16Var2;
                    unsafe = cy.a;
                    Object obj4 = obj3;
                    boolean compareAndSwapObject = unsafe.compareAndSwapObject(j16Var3, b, obj4, ku7Var);
                    j16Var2 = j16Var3;
                    obj3 = obj4;
                    if (compareAndSwapObject) {
                        return 1;
                    }
                } while (unsafe.getObjectVolatile(j16Var2, j) == obj3);
                return -1;
            }
            return 0;
        }
    }

    public final Object N(Object obj, Object obj2) {
        vu5 vu5Var;
        c16 c16Var;
        yr2 yr2Var;
        Unsafe unsafe;
        long j;
        if (!(obj instanceof uu5)) {
            return jod.a;
        }
        if (((obj instanceof c54) || (obj instanceof z06)) && !(obj instanceof wi2) && !(obj2 instanceof yr2)) {
            uu5 uu5Var = (uu5) obj;
            if (obj2 instanceof uu5) {
                vu5Var = new vu5((uu5) obj2);
            } else {
                vu5Var = obj2;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                long j2 = b;
                j16 j16Var = this;
                if (unsafe2.compareAndSwapObject(j16Var, j2, uu5Var, vu5Var)) {
                    j16Var.G(obj2);
                    j16Var.n(uu5Var, obj2);
                    return obj2;
                } else if (unsafe2.getObjectVolatile(j16Var, j2) != uu5Var) {
                    return jod.c;
                } else {
                    this = j16Var;
                }
            }
        } else {
            j16 j16Var2 = this;
            uu5 uu5Var2 = (uu5) obj;
            ku7 u = j16Var2.u(uu5Var2);
            if (u == null) {
                return jod.c;
            }
            Throwable th = null;
            if (uu5Var2 instanceof c16) {
                c16Var = (c16) uu5Var2;
            } else {
                c16Var = null;
            }
            if (c16Var == null) {
                c16Var = new c16(u, null);
            }
            c16 c16Var2 = c16Var;
            synchronized (c16Var2) {
                if (c16Var2.e()) {
                    return jod.a;
                }
                cy.a.putIntVolatile(c16Var2, c16.c, 1);
                if (c16Var2 != uu5Var2) {
                    do {
                        unsafe = cy.a;
                        j = b;
                        j16 j16Var3 = j16Var2;
                        j16Var2 = j16Var3;
                        if (!unsafe.compareAndSwapObject(j16Var3, j, uu5Var2, c16Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(j16Var2, j) == uu5Var2);
                    return jod.c;
                }
                boolean d = c16Var2.d();
                if (obj2 instanceof yr2) {
                    yr2Var = (yr2) obj2;
                } else {
                    yr2Var = null;
                }
                if (yr2Var != null) {
                    c16Var2.a(yr2Var.a);
                }
                Throwable c2 = c16Var2.c();
                if (!d) {
                    th = c2;
                }
                if (th != null) {
                    j16Var2.F(u, th);
                }
                wi2 E = E(u);
                if (E != null && j16Var2.O(c16Var2, E, obj2)) {
                    return jod.b;
                }
                u.c(new zc6(2), 2);
                wi2 E2 = E(u);
                if (E2 != null && j16Var2.O(c16Var2, E2, obj2)) {
                    return jod.b;
                }
                return j16Var2.p(c16Var2, obj2);
            }
        }
    }

    public final boolean O(c16 c16Var, wi2 wi2Var, Object obj) {
        while (wze.c(wi2Var.e, false, new b16(this, c16Var, wi2Var, obj)) == lu7.a) {
            wi2Var = E(wi2Var);
            if (wi2Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final vi2 attachChild(yi2 yi2Var) {
        j16 j16Var;
        yr2 yr2Var;
        yr2 yr2Var2;
        wi2 wi2Var = new wi2(yi2Var);
        wi2Var.d = this;
        loop0: while (true) {
            Object v = this.v();
            if (v instanceof c54) {
                c54 c54Var = (c54) v;
                if (c54Var.a) {
                    while (true) {
                        Unsafe unsafe = cy.a;
                        long j = b;
                        j16Var = this;
                        if (unsafe.compareAndSwapObject(j16Var, j, v, wi2Var)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(j16Var, j) == v) {
                            this = j16Var;
                        }
                    }
                } else {
                    j16Var = this;
                    j16Var.I(c54Var);
                }
                this = j16Var;
            } else {
                j16Var = this;
                boolean z = v instanceof uu5;
                lu7 lu7Var = lu7.a;
                Throwable th = null;
                if (z) {
                    ku7 b2 = ((uu5) v).b();
                    if (b2 == null) {
                        j16Var.J((z06) v);
                        this = j16Var;
                    } else if (!b2.c(wi2Var, 7)) {
                        boolean c2 = b2.c(wi2Var, 3);
                        Object v2 = j16Var.v();
                        if (v2 instanceof c16) {
                            th = ((c16) v2).c();
                        } else {
                            if (v2 instanceof yr2) {
                                yr2Var2 = (yr2) v2;
                            } else {
                                yr2Var2 = null;
                            }
                            if (yr2Var2 != null) {
                                th = yr2Var2.a;
                            }
                        }
                        wi2Var.l(th);
                        if (c2) {
                            break loop0;
                        }
                        return lu7Var;
                    }
                } else {
                    Object v3 = j16Var.v();
                    if (v3 instanceof yr2) {
                        yr2Var = (yr2) v3;
                    } else {
                        yr2Var = null;
                    }
                    if (yr2Var != null) {
                        th = yr2Var.a;
                    }
                    wi2Var.l(th);
                    return lu7Var;
                }
            }
        }
        return wi2Var;
    }

    public final Object await(gz2 gz2Var) {
        return h(gz2Var);
    }

    @Override
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new w06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    public void g(Object obj) {
        f(obj);
    }

    @Override
    public final rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override
    public final CancellationException getCancellationException() {
        Object v = v();
        CancellationException cancellationException = null;
        if (v instanceof c16) {
            Throwable c2 = ((c16) v).c();
            if (c2 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c2 instanceof CancellationException) {
                    cancellationException = (CancellationException) c2;
                }
                if (cancellationException == null) {
                    return new w06(concat, c2, this);
                }
                return cancellationException;
            }
            pb5.j(this, "Job is still new or active: ");
            return null;
        } else if (!(v instanceof uu5)) {
            if (v instanceof yr2) {
                return M(this, ((yr2) v).a);
            }
            return new w06(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            pb5.j(this, "Job is still new or active: ");
            return null;
        }
    }

    @Override
    public final fga getChildren() {
        return new lga(new f16(null, this), (byte) 0);
    }

    public final Object getCompleted() {
        return q();
    }

    public final Throwable getCompletionExceptionOrNull() {
        yr2 yr2Var;
        Object v = v();
        if (!(v instanceof uu5)) {
            if (v instanceof yr2) {
                yr2Var = (yr2) v;
            } else {
                yr2Var = null;
            }
            if (yr2Var == null) {
                return null;
            }
            return yr2Var.a;
        }
        bqb.d("This job has not completed yet");
        return null;
    }

    @Override
    public final sz2 getKey() {
        return dl5.c;
    }

    public final Object h(gz2 gz2Var) {
        Object v;
        do {
            v = v();
            if (!(v instanceof uu5)) {
                if (!(v instanceof yr2)) {
                    return jod.a(v);
                }
                throw ((yr2) v).a;
            }
        } while (K(v) < 0);
        a16 a16Var = new a16(ize.a(gz2Var), this);
        a16Var.s();
        a16Var.v(new bc1(wze.c(this, true, new jm9(a16Var)), (byte) 2));
        return a16Var.q();
    }

    public final boolean i(java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j16.i(java.lang.Object):boolean");
    }

    @Override
    public final or3 invokeOnCompletion(boolean z, boolean z2, fv4 fv4Var) {
        z06 dz5Var;
        if (z) {
            dz5Var = new cz5(fv4Var);
        } else {
            dz5Var = new dz5(fv4Var);
        }
        return z(z2, dz5Var);
    }

    @Override
    public final boolean isActive() {
        Object v = v();
        if ((v instanceof uu5) && ((uu5) v).isActive()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isCancelled() {
        Object v = v();
        if (!(v instanceof yr2)) {
            if (!(v instanceof c16) || !((c16) v).d()) {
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
    public final Object join(gz2 gz2Var) {
        Object v;
        whc whcVar;
        do {
            v = v();
            boolean z = v instanceof uu5;
            whcVar = whc.a;
            if (!z) {
                wze.a(gz2Var.getContext());
                return whcVar;
            }
        } while (K(v) < 0);
        gc1 gc1Var = new gc1(1, ize.a(gz2Var));
        gc1Var.s();
        gc1Var.v(new bc1(wze.c(this, true, new km9(gc1Var)), (byte) 2));
        Object q = gc1Var.q();
        c03 c03Var = c03.a;
        if (q != c03Var) {
            q = whcVar;
        }
        if (q == c03Var) {
            return q;
        }
        return whcVar;
    }

    public final boolean k(Throwable th) {
        if (!A()) {
            boolean z = th instanceof CancellationException;
            vi2 vi2Var = (vi2) cy.a.getObjectVolatile(this, a);
            if (vi2Var != null && vi2Var != lu7.a) {
                if (!vi2Var.a(th) && !z) {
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
    public final tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    public final void n(uu5 uu5Var, Object obj) {
        yr2 yr2Var;
        Throwable th;
        Unsafe unsafe = cy.a;
        long j = a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile((Object) this, j);
        if (vi2Var != null) {
            vi2Var.dispose();
            unsafe.putObjectVolatile((Object) this, j, lu7.a);
        }
        ?? r1 = 0;
        if (obj instanceof yr2) {
            yr2Var = (yr2) obj;
        } else {
            yr2Var = null;
        }
        if (yr2Var != null) {
            th = yr2Var.a;
        } else {
            th = null;
        }
        if (uu5Var instanceof z06) {
            try {
                ((z06) uu5Var).l(th);
                return;
            } catch (Throwable th2) {
                x(new RuntimeException("Exception in completion handler " + uu5Var + " for " + ((Object) this), th2));
                return;
            }
        }
        ku7 b2 = uu5Var.b();
        if (b2 != null) {
            b2.c(new zc6(1), 1);
            Object f = b2.f();
            f.getClass();
            rj6 rj6Var = (rj6) f;
            while (!rj6Var.equals(b2)) {
                if (rj6Var instanceof z06) {
                    try {
                        ((z06) rj6Var).l(th);
                    } catch (Throwable th3) {
                        if (r1 != 0) {
                            ute.a(r1, th3);
                        } else {
                            r1 = new RuntimeException("Exception in completion handler " + rj6Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                rj6Var = rj6Var.g();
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
        j16 j16Var = (j16) obj;
        Object v = j16Var.v();
        CancellationException cancellationException = null;
        if (v instanceof c16) {
            th = ((c16) v).c();
        } else if (v instanceof yr2) {
            th = ((yr2) v).a;
        } else if (!(v instanceof uu5)) {
            th = null;
        } else {
            pb5.j(v, "Cannot be cancelling child in this state: ");
            return null;
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            return new w06("Parent job is ".concat(L(v)), th, j16Var);
        }
        return cancellationException;
    }

    public final Object p(c16 c16Var, Object obj) {
        yr2 yr2Var;
        c16 c16Var2;
        Throwable th;
        Throwable r;
        vu5 vu5Var;
        j16 j16Var;
        c16 c16Var3;
        Throwable th2 = null;
        if (obj instanceof yr2) {
            yr2Var = (yr2) obj;
        } else {
            yr2Var = null;
        }
        if (yr2Var != null) {
            th2 = yr2Var.a;
        }
        synchronized (c16Var) {
            try {
                c16Var.d();
                ArrayList f = c16Var.f(th2);
                r = r(c16Var, f);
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
                                    ute.a(r, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        c16Var2 = c16Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                c16Var2 = c16Var;
                th = th5;
            }
        }
        if (r != null && r != th2) {
            obj = new yr2(r, false);
        }
        if (r != null && (k(r) || w(r))) {
            obj.getClass();
            cy.a.compareAndSwapInt((yr2) obj, yr2.b, 0, 1);
        }
        G(obj);
        if (obj instanceof uu5) {
            vu5Var = new vu5((uu5) obj);
        } else {
            vu5Var = obj;
        }
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            j16Var = this;
            c16Var3 = c16Var;
            if (unsafe.compareAndSwapObject(j16Var, j, c16Var3, vu5Var) || unsafe.getObjectVolatile(j16Var, j) != c16Var3) {
                break;
            }
            this = j16Var;
            c16Var = c16Var3;
        }
        j16Var.n(c16Var3, obj);
        return obj;
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }

    public final Object q() {
        Object v = v();
        if (!(v instanceof uu5)) {
            if (!(v instanceof yr2)) {
                return jod.a(v);
            }
            throw ((yr2) v).a;
        }
        bqb.d("This job has not completed yet");
        return null;
    }

    public final Throwable r(c16 c16Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!c16Var.d()) {
                return null;
            }
            return new w06(l(), null, this);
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
        if (th2 instanceof a1c) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof a1c)) {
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
        return this instanceof vr2;
    }

    public final String toString() {
        return (D() + '{' + L(v()) + '}') + '@' + ub3.a(this);
    }

    public final ku7 u(uu5 uu5Var) {
        ku7 b2 = uu5Var.b();
        if (b2 == null) {
            if (uu5Var instanceof c54) {
                return new rj6();
            }
            if (uu5Var instanceof z06) {
                J((z06) uu5Var);
                return null;
            }
            pb5.j(uu5Var, "State should have list: ");
            return null;
        }
        return b2;
    }

    public final Object v() {
        return cy.a.getObjectVolatile(this, b);
    }

    public boolean w(Throwable th) {
        return false;
    }

    public final void y(v06 v06Var) {
        long j = a;
        lu7 lu7Var = lu7.a;
        if (v06Var == null) {
            cy.a.putObjectVolatile(this, j, lu7Var);
            return;
        }
        v06Var.start();
        vi2 attachChild = v06Var.attachChild(this);
        Unsafe unsafe = cy.a;
        unsafe.putObjectVolatile(this, j, attachChild);
        if (!(v() instanceof uu5)) {
            attachChild.dispose();
            unsafe.putObjectVolatile(this, j, lu7Var);
        }
    }

    public final defpackage.or3 z(boolean r7, defpackage.z06 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j16.z(boolean, z06):or3");
    }

    @Override
    public final or3 invokeOnCompletion(fv4 fv4Var) {
        return z(true, new dz5(fv4Var));
    }

    public final void H() {
    }

    public void G(Object obj) {
    }

    public void f(Object obj) {
    }

    public void x(zr2 zr2Var) {
        throw zr2Var;
    }
}
