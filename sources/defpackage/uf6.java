package defpackage;

import sun.misc.Unsafe;
public abstract class uf6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = fy.a;
        a = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(uf6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(uf6 uf6Var, int i) {
        uf6 uf6Var2;
        uf6 uf6Var3;
        while (true) {
            uf6 h = this.h();
            if (h instanceof e96) {
                if ((((e96) h).d & i) == 0 && h.c(uf6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = fy.a;
            unsafe.putObjectVolatile(uf6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(uf6Var, j, this);
            while (true) {
                Unsafe unsafe2 = fy.a;
                uf6Var2 = this;
                uf6Var3 = uf6Var;
                if (unsafe2.compareAndSwapObject(h, a, uf6Var2, uf6Var3)) {
                    uf6Var3.e(uf6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != uf6Var2) {
                    break;
                } else {
                    this = uf6Var2;
                    uf6Var = uf6Var3;
                }
            }
            this = uf6Var2;
            uf6Var = uf6Var3;
        }
    }

    public final defpackage.uf6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf6.d():uf6");
    }

    public final void e(uf6 uf6Var) {
        uf6 uf6Var2;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = b;
            uf6 uf6Var3 = (uf6) unsafe.getObjectVolatile(uf6Var, j);
            if (this.f() != uf6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = fy.a;
                uf6Var2 = this;
                uf6 uf6Var4 = uf6Var;
                if (unsafe2.compareAndSwapObject(uf6Var4, b, uf6Var3, uf6Var2)) {
                    if (uf6Var2.i()) {
                        uf6Var4.d();
                        return;
                    }
                    return;
                }
                uf6Var = uf6Var4;
                if (unsafe2.getObjectVolatile(uf6Var4, j) != uf6Var3) {
                    break;
                }
                this = uf6Var2;
            }
            this = uf6Var2;
        }
    }

    public final Object f() {
        return fy.a.getObjectVolatile(this, a);
    }

    public final uf6 g() {
        xc9 xc9Var;
        Object f = f();
        if (f instanceof xc9) {
            xc9Var = (xc9) f;
        } else {
            xc9Var = null;
        }
        if (xc9Var != null) {
            return xc9Var.a;
        }
        f.getClass();
        return (uf6) f;
    }

    public final uf6 h() {
        uf6 d = d();
        if (d == null) {
            Unsafe unsafe = fy.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                uf6 uf6Var = (uf6) objectVolatile;
                if (!uf6Var.i()) {
                    return uf6Var;
                }
                objectVolatile = fy.a.getObjectVolatile(uf6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof xc9;
    }

    public String toString() {
        return new xy8(this, ta3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ta3.a(this);
    }
}
