package defpackage;

import sun.misc.Unsafe;
public abstract class ml6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(ml6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(ml6 ml6Var, int i) {
        ml6 ml6Var2;
        ml6 ml6Var3;
        while (true) {
            ml6 h = this.h();
            if (h instanceof fe6) {
                if ((((fe6) h).d & i) == 0 && h.c(ml6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ny.a;
            unsafe.putObjectVolatile(ml6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(ml6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ny.a;
                ml6Var2 = this;
                ml6Var3 = ml6Var;
                if (unsafe2.compareAndSwapObject(h, a, ml6Var2, ml6Var3)) {
                    ml6Var3.e(ml6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != ml6Var2) {
                    break;
                } else {
                    this = ml6Var2;
                    ml6Var = ml6Var3;
                }
            }
            this = ml6Var2;
            ml6Var = ml6Var3;
        }
    }

    public final defpackage.ml6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml6.d():ml6");
    }

    public final void e(ml6 ml6Var) {
        ml6 ml6Var2;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = b;
            ml6 ml6Var3 = (ml6) unsafe.getObjectVolatile(ml6Var, j);
            if (this.f() != ml6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                ml6Var2 = this;
                ml6 ml6Var4 = ml6Var;
                if (unsafe2.compareAndSwapObject(ml6Var4, b, ml6Var3, ml6Var2)) {
                    if (ml6Var2.i()) {
                        ml6Var4.d();
                        return;
                    }
                    return;
                }
                ml6Var = ml6Var4;
                if (unsafe2.getObjectVolatile(ml6Var4, j) != ml6Var3) {
                    break;
                }
                this = ml6Var2;
            }
            this = ml6Var2;
        }
    }

    public final Object f() {
        return ny.a.getObjectVolatile(this, a);
    }

    public final ml6 g() {
        ck9 ck9Var;
        Object f = f();
        if (f instanceof ck9) {
            ck9Var = (ck9) f;
        } else {
            ck9Var = null;
        }
        if (ck9Var != null) {
            return ck9Var.a;
        }
        f.getClass();
        return (ml6) f;
    }

    public final ml6 h() {
        ml6 d = d();
        if (d == null) {
            Unsafe unsafe = ny.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                ml6 ml6Var = (ml6) objectVolatile;
                if (!ml6Var.i()) {
                    return ml6Var;
                }
                objectVolatile = ny.a.getObjectVolatile(ml6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof ck9;
    }

    public String toString() {
        return new r69(this, mb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + mb3.a(this);
    }
}
