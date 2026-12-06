package defpackage;

import sun.misc.Unsafe;
public abstract class mi6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = wx.a;
        a = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(mi6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(mi6 mi6Var, int i) {
        mi6 mi6Var2;
        mi6 mi6Var3;
        while (true) {
            mi6 h = this.h();
            if (h instanceof ub6) {
                if ((((ub6) h).d & i) == 0 && h.c(mi6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = wx.a;
            unsafe.putObjectVolatile(mi6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(mi6Var, j, this);
            while (true) {
                Unsafe unsafe2 = wx.a;
                mi6Var2 = this;
                mi6Var3 = mi6Var;
                if (unsafe2.compareAndSwapObject(h, a, mi6Var2, mi6Var3)) {
                    mi6Var3.e(mi6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != mi6Var2) {
                    break;
                } else {
                    this = mi6Var2;
                    mi6Var = mi6Var3;
                }
            }
            this = mi6Var2;
            mi6Var = mi6Var3;
        }
    }

    public final defpackage.mi6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi6.d():mi6");
    }

    public final void e(mi6 mi6Var) {
        mi6 mi6Var2;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = b;
            mi6 mi6Var3 = (mi6) unsafe.getObjectVolatile(mi6Var, j);
            if (this.f() != mi6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                mi6Var2 = this;
                mi6 mi6Var4 = mi6Var;
                if (unsafe2.compareAndSwapObject(mi6Var4, b, mi6Var3, mi6Var2)) {
                    if (mi6Var2.i()) {
                        mi6Var4.d();
                        return;
                    }
                    return;
                }
                mi6Var = mi6Var4;
                if (unsafe2.getObjectVolatile(mi6Var4, j) != mi6Var3) {
                    break;
                }
                this = mi6Var2;
            }
            this = mi6Var2;
        }
    }

    public final Object f() {
        return wx.a.getObjectVolatile(this, a);
    }

    public final mi6 g() {
        fh9 fh9Var;
        Object f = f();
        if (f instanceof fh9) {
            fh9Var = (fh9) f;
        } else {
            fh9Var = null;
        }
        if (fh9Var != null) {
            return fh9Var.a;
        }
        f.getClass();
        return (mi6) f;
    }

    public final mi6 h() {
        mi6 d = d();
        if (d == null) {
            Unsafe unsafe = wx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                mi6 mi6Var = (mi6) objectVolatile;
                if (!mi6Var.i()) {
                    return mi6Var;
                }
                objectVolatile = wx.a.getObjectVolatile(mi6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof fh9;
    }

    public String toString() {
        return new i39(this, pb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + pb3.a(this);
    }
}
