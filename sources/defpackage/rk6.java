package defpackage;

import sun.misc.Unsafe;
public abstract class rk6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(rk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(rk6 rk6Var, int i) {
        rk6 rk6Var2;
        rk6 rk6Var3;
        while (true) {
            rk6 h = this.h();
            if (h instanceof zd6) {
                if ((((zd6) h).d & i) == 0 && h.c(rk6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(rk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(rk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                rk6Var2 = this;
                rk6Var3 = rk6Var;
                if (unsafe2.compareAndSwapObject(h, a, rk6Var2, rk6Var3)) {
                    rk6Var3.e(rk6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != rk6Var2) {
                    break;
                } else {
                    this = rk6Var2;
                    rk6Var = rk6Var3;
                }
            }
            this = rk6Var2;
            rk6Var = rk6Var3;
        }
    }

    public final defpackage.rk6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk6.d():rk6");
    }

    public final void e(rk6 rk6Var) {
        rk6 rk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            rk6 rk6Var3 = (rk6) unsafe.getObjectVolatile(rk6Var, j);
            if (this.f() != rk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                rk6Var2 = this;
                rk6 rk6Var4 = rk6Var;
                if (unsafe2.compareAndSwapObject(rk6Var4, b, rk6Var3, rk6Var2)) {
                    if (rk6Var2.i()) {
                        rk6Var4.d();
                        return;
                    }
                    return;
                }
                rk6Var = rk6Var4;
                if (unsafe2.getObjectVolatile(rk6Var4, j) != rk6Var3) {
                    break;
                }
                this = rk6Var2;
            }
            this = rk6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final rk6 g() {
        hj9 hj9Var;
        Object f = f();
        if (f instanceof hj9) {
            hj9Var = (hj9) f;
        } else {
            hj9Var = null;
        }
        if (hj9Var != null) {
            return hj9Var.a;
        }
        f.getClass();
        return (rk6) f;
    }

    public final rk6 h() {
        rk6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                rk6 rk6Var = (rk6) objectVolatile;
                if (!rk6Var.i()) {
                    return rk6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(rk6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof hj9;
    }

    public String toString() {
        return new q59(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
