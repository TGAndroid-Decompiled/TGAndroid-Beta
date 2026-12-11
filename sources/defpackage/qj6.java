package defpackage;

import sun.misc.Unsafe;
public abstract class qj6 {
    public static final long a;
    public static final long b;
    public static final long c;
    private volatile Object _next$volatile = this;
    private volatile Object _prev$volatile = this;
    private volatile Object _removedRef$volatile;

    static {
        Unsafe unsafe = ay.a;
        a = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_prev$volatile"));
        c = unsafe.objectFieldOffset(qj6.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean c(qj6 qj6Var, int i) {
        qj6 qj6Var2;
        qj6 qj6Var3;
        while (true) {
            qj6 h = this.h();
            if (h instanceof yc6) {
                if ((((yc6) h).d & i) == 0 && h.c(qj6Var, i)) {
                    return true;
                }
                return false;
            }
            Unsafe unsafe = ay.a;
            unsafe.putObjectVolatile(qj6Var, b, h);
            long j = a;
            unsafe.putObjectVolatile(qj6Var, j, this);
            while (true) {
                Unsafe unsafe2 = ay.a;
                qj6Var2 = this;
                qj6Var3 = qj6Var;
                if (unsafe2.compareAndSwapObject(h, a, qj6Var2, qj6Var3)) {
                    qj6Var3.e(qj6Var2);
                    return true;
                } else if (unsafe2.getObjectVolatile(h, j) != qj6Var2) {
                    break;
                } else {
                    this = qj6Var2;
                    qj6Var = qj6Var3;
                }
            }
            this = qj6Var2;
            qj6Var = qj6Var3;
        }
    }

    public final defpackage.qj6 d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj6.d():qj6");
    }

    public final void e(qj6 qj6Var) {
        qj6 qj6Var2;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = b;
            qj6 qj6Var3 = (qj6) unsafe.getObjectVolatile(qj6Var, j);
            if (this.f() != qj6Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ay.a;
                qj6Var2 = this;
                qj6 qj6Var4 = qj6Var;
                if (unsafe2.compareAndSwapObject(qj6Var4, b, qj6Var3, qj6Var2)) {
                    if (qj6Var2.i()) {
                        qj6Var4.d();
                        return;
                    }
                    return;
                }
                qj6Var = qj6Var4;
                if (unsafe2.getObjectVolatile(qj6Var4, j) != qj6Var3) {
                    break;
                }
                this = qj6Var2;
            }
            this = qj6Var2;
        }
    }

    public final Object f() {
        return ay.a.getObjectVolatile(this, a);
    }

    public final qj6 g() {
        zh9 zh9Var;
        Object f = f();
        if (f instanceof zh9) {
            zh9Var = (zh9) f;
        } else {
            zh9Var = null;
        }
        if (zh9Var != null) {
            return zh9Var.a;
        }
        f.getClass();
        return (qj6) f;
    }

    public final qj6 h() {
        qj6 d = d();
        if (d == null) {
            Unsafe unsafe = ay.a;
            long j = b;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            while (true) {
                qj6 qj6Var = (qj6) objectVolatile;
                if (!qj6Var.i()) {
                    return qj6Var;
                }
                objectVolatile = ay.a.getObjectVolatile(qj6Var, j);
            }
        } else {
            return d;
        }
    }

    public boolean i() {
        return f() instanceof zh9;
    }

    public String toString() {
        return new i49(this, sb3.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + sb3.a(this);
    }
}
