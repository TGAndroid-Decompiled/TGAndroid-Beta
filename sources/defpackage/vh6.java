package defpackage;

import sun.misc.Unsafe;
public abstract class vh6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(vh6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(vh6 vh6Var, int i) {
        vh6 vh6Var2;
        vh6 vh6Var3;
        while (true) {
            vh6 h = this.h();
            if (h instanceof db6) {
                if ((((db6) h).d & i) == 0 && h.c(vh6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = qx.a;
            unsafe.putObjectVolatile(vh6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(vh6Var, j, this);
            while (true) {
                Unsafe unsafe2 = qx.a;
                vh6Var2 = this;
                vh6Var3 = vh6Var;
                if (unsafe2.compareAndSwapObject(h, a, vh6Var2, vh6Var3)) {
                    vh6Var3.e(vh6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != vh6Var2) {
                    break;
                } else {
                    this = vh6Var2;
                    vh6Var = vh6Var3;
                }
            }
            this = vh6Var2;
            vh6Var = vh6Var3;
        }
    }

    public final defpackage.vh6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh6.d():vh6");
    }

    public final void e(vh6 vh6Var) {
        vh6 vh6Var2;
        while (true) {
            Unsafe unsafe = qx.a;
            long j = b;
            vh6 vh6Var3 = (vh6) unsafe.getObjectVolatile(vh6Var, j);
            if (this.f() != vh6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = qx.a;
                vh6Var2 = this;
                vh6 vh6Var4 = vh6Var;
                if (unsafe2.compareAndSwapObject(vh6Var4, b, vh6Var3, vh6Var2)) {
                    if (vh6Var2.i()) {
                        vh6Var4.d();
                        return;
                    }
                    return;
                }
                vh6Var = vh6Var4;
                if (unsafe2.getObjectVolatile(vh6Var4, j) != vh6Var3) {
                    break;
                }
                this = vh6Var2;
            }
            this = vh6Var2;
        }
    }

    public final Object f() {
        return qx.a.getObjectVolatile(this, a);
    }

    public final vh6 g() {
        of9 of9Var;
        Object f = f();
        if (f instanceof of9) {
            of9Var = (of9) f;
        } else {
            of9Var = null;
        }
        if (of9Var != null) {
            return of9Var.a;
        }
        f.getClass();
        return (vh6) f;
    }

    public final vh6 h() {
        vh6 d = d();
        if (d == null) {
            Unsafe unsafe = qx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                vh6 vh6Var = (vh6) objectVolatile;
                if (!vh6Var.i()) {
                    return vh6Var;
                }
                objectVolatile = qx.a.getObjectVolatile(vh6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof of9;
    }

    public String toString() {
        return new r19(this, kb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + kb3.a(this);
    }
}
