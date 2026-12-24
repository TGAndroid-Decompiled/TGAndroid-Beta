package defpackage;

import sun.misc.Unsafe;
public abstract class dl6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(dl6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(dl6 dl6Var, int i) {
        dl6 dl6Var2;
        dl6 dl6Var3;
        while (true) {
            dl6 h = this.h();
            if (h instanceof le6) {
                if ((((le6) h).d & i) == 0 && h.c(dl6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = cy.a;
            unsafe.putObjectVolatile(dl6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(dl6Var, j, this);
            while (true) {
                Unsafe unsafe2 = cy.a;
                dl6Var2 = this;
                dl6Var3 = dl6Var;
                if (unsafe2.compareAndSwapObject(h, a, dl6Var2, dl6Var3)) {
                    dl6Var3.e(dl6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != dl6Var2) {
                    break;
                } else {
                    this = dl6Var2;
                    dl6Var = dl6Var3;
                }
            }
            this = dl6Var2;
            dl6Var = dl6Var3;
        }
    }

    public final defpackage.dl6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl6.d():dl6");
    }

    public final void e(dl6 dl6Var) {
        dl6 dl6Var2;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = b;
            dl6 dl6Var3 = (dl6) unsafe.getObjectVolatile(dl6Var, j);
            if (this.f() != dl6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                dl6Var2 = this;
                dl6 dl6Var4 = dl6Var;
                if (unsafe2.compareAndSwapObject(dl6Var4, b, dl6Var3, dl6Var2)) {
                    if (dl6Var2.i()) {
                        dl6Var4.d();
                        return;
                    }
                    return;
                }
                dl6Var = dl6Var4;
                if (unsafe2.getObjectVolatile(dl6Var4, j) != dl6Var3) {
                    break;
                }
                this = dl6Var2;
            }
            this = dl6Var2;
        }
    }

    public final Object f() {
        return cy.a.getObjectVolatile(this, a);
    }

    public final dl6 g() {
        cl9 cl9Var;
        Object f = f();
        if (f instanceof cl9) {
            cl9Var = (cl9) f;
        } else {
            cl9Var = null;
        }
        if (cl9Var != null) {
            return cl9Var.a;
        }
        f.getClass();
        return (dl6) f;
    }

    public final dl6 h() {
        dl6 d = d();
        if (d == null) {
            Unsafe unsafe = cy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                dl6 dl6Var = (dl6) objectVolatile;
                if (!dl6Var.i()) {
                    return dl6Var;
                }
                objectVolatile = cy.a.getObjectVolatile(dl6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof cl9;
    }

    public String toString() {
        return new k79(this, bc3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + bc3.a(this);
    }
}
