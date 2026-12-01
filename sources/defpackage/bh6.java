package defpackage;

import sun.misc.Unsafe;
public abstract class bh6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(bh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(bh6 bh6Var, int i) {
        bh6 bh6Var2;
        bh6 bh6Var3;
        while (true) {
            bh6 h = this.h();
            if (h instanceof ka6) {
                if ((((ka6) h).d & i) == 0 && h.c(bh6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = dx.a;
            unsafe.putObjectVolatile(bh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(bh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = dx.a;
                bh6Var2 = this;
                bh6Var3 = bh6Var;
                if (unsafe2.compareAndSwapObject(h, a, bh6Var2, bh6Var3)) {
                    bh6Var3.e(bh6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != bh6Var2) {
                    break;
                } else {
                    this = bh6Var2;
                    bh6Var = bh6Var3;
                }
            }
            this = bh6Var2;
            bh6Var = bh6Var3;
        }
    }

    public final defpackage.bh6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh6.d():bh6");
    }

    public final void e(bh6 bh6Var) {
        bh6 bh6Var2;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            bh6 bh6Var3 = (bh6) unsafe.getObjectVolatile(bh6Var, j);
            if (this.f() != bh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                bh6Var2 = this;
                bh6 bh6Var4 = bh6Var;
                if (unsafe2.compareAndSwapObject(bh6Var4, b, bh6Var3, bh6Var2)) {
                    if (bh6Var2.i()) {
                        bh6Var4.d();
                        return;
                    }
                    return;
                }
                bh6Var = bh6Var4;
                if (unsafe2.getObjectVolatile(bh6Var4, j) != bh6Var3) {
                    break;
                }
                this = bh6Var2;
            }
            this = bh6Var2;
        }
    }

    public final Object f() {
        return dx.a.getObjectVolatile(this, a);
    }

    public final bh6 g() {
        ve9 ve9Var;
        Object f = f();
        if (f instanceof ve9) {
            ve9Var = (ve9) f;
        } else {
            ve9Var = null;
        }
        if (ve9Var != null) {
            return ve9Var.a;
        }
        f.getClass();
        return (bh6) f;
    }

    public final bh6 h() {
        bh6 d = d();
        if (d == null) {
            Unsafe unsafe = dx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                bh6 bh6Var = (bh6) objectVolatile;
                if (!bh6Var.i()) {
                    return bh6Var;
                }
                objectVolatile = dx.a.getObjectVolatile(bh6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ve9;
    }

    public String toString() {
        return new x09(this, ra3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ra3.a(this);
    }
}
