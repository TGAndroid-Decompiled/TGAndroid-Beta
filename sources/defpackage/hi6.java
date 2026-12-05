package defpackage;

import sun.misc.Unsafe;
public abstract class hi6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = rx.a;
        a = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(hi6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(hi6 hi6Var, int i) {
        hi6 hi6Var2;
        hi6 hi6Var3;
        while (true) {
            hi6 h = this.h();
            if (h instanceof pb6) {
                if ((((pb6) h).d & i) == 0 && h.c(hi6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = rx.a;
            unsafe.putObjectVolatile(hi6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(hi6Var, j, this);
            while (true) {
                Unsafe unsafe2 = rx.a;
                hi6Var2 = this;
                hi6Var3 = hi6Var;
                if (unsafe2.compareAndSwapObject(h, a, hi6Var2, hi6Var3)) {
                    hi6Var3.e(hi6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != hi6Var2) {
                    break;
                } else {
                    this = hi6Var2;
                    hi6Var = hi6Var3;
                }
            }
            this = hi6Var2;
            hi6Var = hi6Var3;
        }
    }

    public final defpackage.hi6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi6.d():hi6");
    }

    public final void e(hi6 hi6Var) {
        hi6 hi6Var2;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = b;
            hi6 hi6Var3 = (hi6) unsafe.getObjectVolatile(hi6Var, j);
            if (this.f() != hi6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = rx.a;
                hi6Var2 = this;
                hi6 hi6Var4 = hi6Var;
                if (unsafe2.compareAndSwapObject(hi6Var4, b, hi6Var3, hi6Var2)) {
                    if (hi6Var2.i()) {
                        hi6Var4.d();
                        return;
                    }
                    return;
                }
                hi6Var = hi6Var4;
                if (unsafe2.getObjectVolatile(hi6Var4, j) != hi6Var3) {
                    break;
                }
                this = hi6Var2;
            }
            this = hi6Var2;
        }
    }

    public final Object f() {
        return rx.a.getObjectVolatile(this, a);
    }

    public final hi6 g() {
        ug9 ug9Var;
        Object f = f();
        if (f instanceof ug9) {
            ug9Var = (ug9) f;
        } else {
            ug9Var = null;
        }
        if (ug9Var != null) {
            return ug9Var.a;
        }
        f.getClass();
        return (hi6) f;
    }

    public final hi6 h() {
        hi6 d = d();
        if (d == null) {
            Unsafe unsafe = rx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                hi6 hi6Var = (hi6) objectVolatile;
                if (!hi6Var.i()) {
                    return hi6Var;
                }
                objectVolatile = rx.a.getObjectVolatile(hi6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ug9;
    }

    public String toString() {
        return new z29(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
