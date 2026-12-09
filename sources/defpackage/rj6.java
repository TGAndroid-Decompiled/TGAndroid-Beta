package defpackage;

import sun.misc.Unsafe;
public abstract class rj6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(rj6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(rj6 rj6Var, int i) {
        rj6 rj6Var2;
        rj6 rj6Var3;
        while (true) {
            rj6 h = this.h();
            if (h instanceof zc6) {
                if ((((zc6) h).d & i) == 0 && h.c(rj6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(rj6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(rj6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                rj6Var2 = this;
                rj6Var3 = rj6Var;
                if (unsafe2.compareAndSwapObject(h, a, rj6Var2, rj6Var3)) {
                    rj6Var3.e(rj6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != rj6Var2) {
                    break;
                } else {
                    this = rj6Var2;
                    rj6Var = rj6Var3;
                }
            }
            this = rj6Var2;
            rj6Var = rj6Var3;
        }
    }

    public final defpackage.rj6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj6.d():rj6");
    }

    public final void e(rj6 rj6Var) {
        rj6 rj6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            rj6 rj6Var3 = (rj6) unsafe.getObjectVolatile(rj6Var, j);
            if (this.f() != rj6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                rj6Var2 = this;
                rj6 rj6Var4 = rj6Var;
                if (unsafe2.compareAndSwapObject(rj6Var4, b, rj6Var3, rj6Var2)) {
                    if (rj6Var2.i()) {
                        rj6Var4.d();
                        return;
                    }
                    return;
                }
                rj6Var = rj6Var4;
                if (unsafe2.getObjectVolatile(rj6Var4, j) != rj6Var3) {
                    break;
                }
                this = rj6Var2;
            }
            this = rj6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final rj6 g() {
        ii9 ii9Var;
        Object f = f();
        if (f instanceof ii9) {
            ii9Var = (ii9) f;
        } else {
            ii9Var = null;
        }
        if (ii9Var != null) {
            return ii9Var.a;
        }
        f.getClass();
        return (rj6) f;
    }

    public final rj6 h() {
        rj6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                rj6 rj6Var = (rj6) objectVolatile;
                if (!rj6Var.i()) {
                    return rj6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(rj6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ii9;
    }

    public String toString() {
        return new t49(this, ub3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ub3.a(this);
    }
}
