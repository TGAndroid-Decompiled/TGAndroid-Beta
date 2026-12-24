package defpackage;

import sun.misc.Unsafe;
public abstract class fr6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(fr6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(fr6 fr6Var, int i) {
        fr6 fr6Var2;
        fr6 fr6Var3;
        while (true) {
            fr6 h = this.h();
            if (h instanceof mk6) {
                if ((((mk6) h).d & i) == 0 && h.c(fr6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ez.a;
            unsafe.putObjectVolatile(fr6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(fr6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ez.a;
                fr6Var2 = this;
                fr6Var3 = fr6Var;
                if (unsafe2.compareAndSwapObject(h, a, fr6Var2, fr6Var3)) {
                    fr6Var3.e(fr6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != fr6Var2) {
                    break;
                } else {
                    this = fr6Var2;
                    fr6Var = fr6Var3;
                }
            }
            this = fr6Var2;
            fr6Var = fr6Var3;
        }
    }

    public final defpackage.fr6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr6.d():fr6");
    }

    public final void e(fr6 fr6Var) {
        fr6 fr6Var2;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = b;
            fr6 fr6Var3 = (fr6) unsafe.getObjectVolatile(fr6Var, j);
            if (this.f() != fr6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ez.a;
                fr6Var2 = this;
                fr6 fr6Var4 = fr6Var;
                if (unsafe2.compareAndSwapObject(fr6Var4, b, fr6Var3, fr6Var2)) {
                    if (fr6Var2.i()) {
                        fr6Var4.d();
                        return;
                    }
                    return;
                }
                fr6Var = fr6Var4;
                if (unsafe2.getObjectVolatile(fr6Var4, j) != fr6Var3) {
                    break;
                }
                this = fr6Var2;
            }
            this = fr6Var2;
        }
    }

    public final Object f() {
        return ez.a.getObjectVolatile(this, a);
    }

    public final fr6 g() {
        vr9 vr9Var;
        Object f = f();
        if (f instanceof vr9) {
            vr9Var = (vr9) f;
        } else {
            vr9Var = null;
        }
        if (vr9Var != null) {
            return vr9Var.a;
        }
        f.getClass();
        return (fr6) f;
    }

    public final fr6 h() {
        fr6 d = d();
        if (d == null) {
            Unsafe unsafe = ez.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                fr6 fr6Var = (fr6) objectVolatile;
                if (!fr6Var.i()) {
                    return fr6Var;
                }
                objectVolatile = ez.a.getObjectVolatile(fr6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof vr9;
    }

    public String toString() {
        return new ae9(this, qe3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + qe3.a(this);
    }
}
