package defpackage;

import sun.misc.Unsafe;
public abstract class pk6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(pk6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(pk6 pk6Var, int i) {
        pk6 pk6Var2;
        pk6 pk6Var3;
        while (true) {
            pk6 h = this.h();
            if (h instanceof xd6) {
                if ((((xd6) h).d & i) == 0 && h.c(pk6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(pk6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(pk6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                pk6Var2 = this;
                pk6Var3 = pk6Var;
                if (unsafe2.compareAndSwapObject(h, a, pk6Var2, pk6Var3)) {
                    pk6Var3.e(pk6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != pk6Var2) {
                    break;
                } else {
                    this = pk6Var2;
                    pk6Var = pk6Var3;
                }
            }
            this = pk6Var2;
            pk6Var = pk6Var3;
        }
    }

    public final defpackage.pk6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk6.d():pk6");
    }

    public final void e(pk6 pk6Var) {
        pk6 pk6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            pk6 pk6Var3 = (pk6) unsafe.getObjectVolatile(pk6Var, j);
            if (this.f() != pk6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                pk6Var2 = this;
                pk6 pk6Var4 = pk6Var;
                if (unsafe2.compareAndSwapObject(pk6Var4, b, pk6Var3, pk6Var2)) {
                    if (pk6Var2.i()) {
                        pk6Var4.d();
                        return;
                    }
                    return;
                }
                pk6Var = pk6Var4;
                if (unsafe2.getObjectVolatile(pk6Var4, j) != pk6Var3) {
                    break;
                }
                this = pk6Var2;
            }
            this = pk6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final pk6 g() {
        fj9 fj9Var;
        Object f = f();
        if (f instanceof fj9) {
            fj9Var = (fj9) f;
        } else {
            fj9Var = null;
        }
        if (fj9Var != null) {
            return fj9Var.a;
        }
        f.getClass();
        return (pk6) f;
    }

    public final pk6 h() {
        pk6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                pk6 pk6Var = (pk6) objectVolatile;
                if (!pk6Var.i()) {
                    return pk6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(pk6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof fj9;
    }

    public String toString() {
        return new o59(this, gc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + gc3.a(this);
    }
}
