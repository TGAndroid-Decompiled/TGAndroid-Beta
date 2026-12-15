package defpackage;

import sun.misc.Unsafe;
public abstract class mk6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(mk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(mk6 mk6Var, int i) {
        mk6 mk6Var2;
        mk6 mk6Var3;
        while (true) {
            mk6 h = this.h();
            if (h instanceof ud6) {
                if ((((ud6) h).d & i) == 0 && h.c(mk6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(mk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(mk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                mk6Var2 = this;
                mk6Var3 = mk6Var;
                if (unsafe2.compareAndSwapObject(h, a, mk6Var2, mk6Var3)) {
                    mk6Var3.e(mk6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != mk6Var2) {
                    break;
                } else {
                    this = mk6Var2;
                    mk6Var = mk6Var3;
                }
            }
            this = mk6Var2;
            mk6Var = mk6Var3;
        }
    }

    public final defpackage.mk6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk6.d():mk6");
    }

    public final void e(mk6 mk6Var) {
        mk6 mk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            mk6 mk6Var3 = (mk6) unsafe.getObjectVolatile(mk6Var, j);
            if (this.f() != mk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                mk6Var2 = this;
                mk6 mk6Var4 = mk6Var;
                if (unsafe2.compareAndSwapObject(mk6Var4, b, mk6Var3, mk6Var2)) {
                    if (mk6Var2.i()) {
                        mk6Var4.d();
                        return;
                    }
                    return;
                }
                mk6Var = mk6Var4;
                if (unsafe2.getObjectVolatile(mk6Var4, j) != mk6Var3) {
                    break;
                }
                this = mk6Var2;
            }
            this = mk6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final mk6 g() {
        bj9 bj9Var;
        Object f = f();
        if (f instanceof bj9) {
            bj9Var = (bj9) f;
        } else {
            bj9Var = null;
        }
        if (bj9Var != null) {
            return bj9Var.a;
        }
        f.getClass();
        return (mk6) f;
    }

    public final mk6 h() {
        mk6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                mk6 mk6Var = (mk6) objectVolatile;
                if (!mk6Var.i()) {
                    return mk6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(mk6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof bj9;
    }

    public String toString() {
        return new k59(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
