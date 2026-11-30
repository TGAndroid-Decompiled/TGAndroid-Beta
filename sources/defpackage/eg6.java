package defpackage;

import sun.misc.Unsafe;
public abstract class eg6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ex.a;
        a = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(eg6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(eg6 eg6Var, int i) {
        eg6 eg6Var2;
        eg6 eg6Var3;
        while (true) {
            eg6 h = this.h();
            if (h instanceof m96) {
                if ((((m96) h).d & i) == 0 && h.c(eg6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ex.a;
            unsafe.putObjectVolatile(eg6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(eg6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ex.a;
                eg6Var2 = this;
                eg6Var3 = eg6Var;
                if (unsafe2.compareAndSwapObject(h, a, eg6Var2, eg6Var3)) {
                    eg6Var3.e(eg6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != eg6Var2) {
                    break;
                } else {
                    this = eg6Var2;
                    eg6Var = eg6Var3;
                }
            }
            this = eg6Var2;
            eg6Var = eg6Var3;
        }
    }

    public final defpackage.eg6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg6.d():eg6");
    }

    public final void e(eg6 eg6Var) {
        eg6 eg6Var2;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = b;
            eg6 eg6Var3 = (eg6) unsafe.getObjectVolatile(eg6Var, j);
            if (this.f() != eg6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ex.a;
                eg6Var2 = this;
                eg6 eg6Var4 = eg6Var;
                if (unsafe2.compareAndSwapObject(eg6Var4, b, eg6Var3, eg6Var2)) {
                    if (eg6Var2.i()) {
                        eg6Var4.d();
                        return;
                    }
                    return;
                }
                eg6Var = eg6Var4;
                if (unsafe2.getObjectVolatile(eg6Var4, j) != eg6Var3) {
                    break;
                }
                this = eg6Var2;
            }
            this = eg6Var2;
        }
    }

    public final Object f() {
        return ex.a.getObjectVolatile(this, a);
    }

    public final eg6 g() {
        ud9 ud9Var;
        Object f = f();
        if (f instanceof ud9) {
            ud9Var = (ud9) f;
        } else {
            ud9Var = null;
        }
        if (ud9Var != null) {
            return ud9Var.a;
        }
        f.getClass();
        return (eg6) f;
    }

    public final eg6 h() {
        eg6 d = d();
        if (d == null) {
            Unsafe unsafe = ex.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                eg6 eg6Var = (eg6) objectVolatile;
                if (!eg6Var.i()) {
                    return eg6Var;
                }
                objectVolatile = ex.a.getObjectVolatile(eg6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ud9;
    }

    public String toString() {
        return new xz8(this, x93.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + x93.a(this);
    }
}
