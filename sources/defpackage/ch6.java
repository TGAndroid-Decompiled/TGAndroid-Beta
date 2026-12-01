package defpackage;

import sun.misc.Unsafe;
public abstract class ch6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ch6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ch6 ch6Var, int i) {
        ch6 ch6Var2;
        ch6 ch6Var3;
        while (true) {
            ch6 h = this.h();
            if (h instanceof ka6) {
                if ((((ka6) h).d & i) == 0 && h.c(ch6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = dx.a;
            unsafe.putObjectVolatile(ch6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ch6Var, j, this);
            while (true) {
                Unsafe unsafe2 = dx.a;
                ch6Var2 = this;
                ch6Var3 = ch6Var;
                if (unsafe2.compareAndSwapObject(h, a, ch6Var2, ch6Var3)) {
                    ch6Var3.e(ch6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != ch6Var2) {
                    break;
                } else {
                    this = ch6Var2;
                    ch6Var = ch6Var3;
                }
            }
            this = ch6Var2;
            ch6Var = ch6Var3;
        }
    }

    public final defpackage.ch6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch6.d():ch6");
    }

    public final void e(ch6 ch6Var) {
        ch6 ch6Var2;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = b;
            ch6 ch6Var3 = (ch6) unsafe.getObjectVolatile(ch6Var, j);
            if (this.f() != ch6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                ch6Var2 = this;
                ch6 ch6Var4 = ch6Var;
                if (unsafe2.compareAndSwapObject(ch6Var4, b, ch6Var3, ch6Var2)) {
                    if (ch6Var2.i()) {
                        ch6Var4.d();
                        return;
                    }
                    return;
                }
                ch6Var = ch6Var4;
                if (unsafe2.getObjectVolatile(ch6Var4, j) != ch6Var3) {
                    break;
                }
                this = ch6Var2;
            }
            this = ch6Var2;
        }
    }

    public final Object f() {
        return dx.a.getObjectVolatile(this, a);
    }

    public final ch6 g() {
        ye9 ye9Var;
        Object f = f();
        if (f instanceof ye9) {
            ye9Var = (ye9) f;
        } else {
            ye9Var = null;
        }
        if (ye9Var != null) {
            return ye9Var.a;
        }
        f.getClass();
        return (ch6) f;
    }

    public final ch6 h() {
        ch6 d = d();
        if (d == null) {
            Unsafe unsafe = dx.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                ch6 ch6Var = (ch6) objectVolatile;
                if (!ch6Var.i()) {
                    return ch6Var;
                }
                objectVolatile = dx.a.getObjectVolatile(ch6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ye9;
    }

    public String toString() {
        return new a19(this, ra3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + ra3.a(this);
    }
}
