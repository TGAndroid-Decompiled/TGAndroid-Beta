package defpackage;

import sun.misc.Unsafe;
public abstract class cr6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(cr6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(cr6 cr6Var, int i) {
        cr6 cr6Var2;
        cr6 cr6Var3;
        while (true) {
            cr6 h = this.h();
            if (h instanceof kk6) {
                if ((((kk6) h).d & i) == 0 && h.c(cr6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ez.a;
            unsafe.putObjectVolatile(cr6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(cr6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ez.a;
                cr6Var2 = this;
                cr6Var3 = cr6Var;
                if (unsafe2.compareAndSwapObject(h, a, cr6Var2, cr6Var3)) {
                    cr6Var3.e(cr6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != cr6Var2) {
                    break;
                } else {
                    this = cr6Var2;
                    cr6Var = cr6Var3;
                }
            }
            this = cr6Var2;
            cr6Var = cr6Var3;
        }
    }

    public final defpackage.cr6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr6.d():cr6");
    }

    public final void e(cr6 cr6Var) {
        cr6 cr6Var2;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            cr6 cr6Var3 = (cr6) unsafe.getObjectVolatile(cr6Var, j);
            if (this.f() != cr6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                cr6Var2 = this;
                cr6 cr6Var4 = cr6Var;
                if (unsafe2.compareAndSwapObject(cr6Var4, b, cr6Var3, cr6Var2)) {
                    if (cr6Var2.i()) {
                        cr6Var4.d();
                        return;
                    }
                    return;
                }
                cr6Var = cr6Var4;
                if (unsafe2.getObjectVolatile(cr6Var4, j) != cr6Var3) {
                    break;
                }
                this = cr6Var2;
            }
            this = cr6Var2;
        }
    }

    public final Object f() {
        return ez.a.getObjectVolatile(this, a);
    }

    public final cr6 g() {
        vq9 vq9Var;
        Object f = f();
        if (f instanceof vq9) {
            vq9Var = (vq9) f;
        } else {
            vq9Var = null;
        }
        if (vq9Var != null) {
            return vq9Var.a;
        }
        f.getClass();
        return (cr6) f;
    }

    public final cr6 h() {
        cr6 d = d();
        if (d == null) {
            Unsafe unsafe = ez.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                cr6 cr6Var = (cr6) objectVolatile;
                if (!cr6Var.i()) {
                    return cr6Var;
                }
                objectVolatile = ez.a.getObjectVolatile(cr6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof vq9;
    }

    public String toString() {
        return new ad9(this, oe3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + oe3.a(this);
    }
}
