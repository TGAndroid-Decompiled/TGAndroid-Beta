package defpackage;

import sun.misc.Unsafe;
public abstract class ok6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ok6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ok6 ok6Var, int i) {
        ok6 ok6Var2;
        ok6 ok6Var3;
        while (true) {
            ok6 h = this.h();
            if (h instanceof wd6) {
                if ((((wd6) h).d & i) == 0 && h.c(ok6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(ok6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ok6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                ok6Var2 = this;
                ok6Var3 = ok6Var;
                if (unsafe2.compareAndSwapObject(h, a, ok6Var2, ok6Var3)) {
                    ok6Var3.e(ok6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != ok6Var2) {
                    break;
                } else {
                    this = ok6Var2;
                    ok6Var = ok6Var3;
                }
            }
            this = ok6Var2;
            ok6Var = ok6Var3;
        }
    }

    public final defpackage.ok6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok6.d():ok6");
    }

    public final void e(ok6 ok6Var) {
        ok6 ok6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            ok6 ok6Var3 = (ok6) unsafe.getObjectVolatile(ok6Var, j);
            if (this.f() != ok6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                ok6Var2 = this;
                ok6 ok6Var4 = ok6Var;
                if (unsafe2.compareAndSwapObject(ok6Var4, b, ok6Var3, ok6Var2)) {
                    if (ok6Var2.i()) {
                        ok6Var4.d();
                        return;
                    }
                    return;
                }
                ok6Var = ok6Var4;
                if (unsafe2.getObjectVolatile(ok6Var4, j) != ok6Var3) {
                    break;
                }
                this = ok6Var2;
            }
            this = ok6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final ok6 g() {
        ej9 ej9Var;
        Object f = f();
        if (f instanceof ej9) {
            ej9Var = (ej9) f;
        } else {
            ej9Var = null;
        }
        if (ej9Var != null) {
            return ej9Var.a;
        }
        f.getClass();
        return (ok6) f;
    }

    public final ok6 h() {
        ok6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                ok6 ok6Var = (ok6) objectVolatile;
                if (!ok6Var.i()) {
                    return ok6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(ok6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ej9;
    }

    public String toString() {
        return new n59(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
