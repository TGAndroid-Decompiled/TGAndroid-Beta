package defpackage;

import sun.misc.Unsafe;
public abstract class qt2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(qt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qt2.class.getDeclaredField("_prev$volatile"));
    }

    public qt2(k9a k9aVar) {
        this._prev$volatile = k9aVar;
    }

    public final void b() {
        ny.a.putObjectVolatile(this, b, (Object) null);
    }

    public final qt2 c() {
        Object objectVolatile = ny.a.getObjectVolatile(this, a);
        if (objectVolatile == fu3.c) {
            return null;
        }
        return (qt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        qt2 qt2Var;
        qt2 qt2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j = b;
            qt2 qt2Var3 = (qt2) unsafe2.getObjectVolatile(this, j);
            while (qt2Var3 != null && qt2Var3.d()) {
                qt2Var3 = (qt2) ny.a.getObjectVolatile(qt2Var3, j);
            }
            qt2 c2 = c();
            c2.getClass();
            do {
                qt2Var = c2;
                if (!qt2Var.d()) {
                    break;
                }
                c2 = qt2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ny.a.getObjectVolatile(qt2Var, j);
                if (((qt2) objectVolatile) == null) {
                    qt2Var2 = null;
                } else {
                    qt2Var2 = qt2Var3;
                }
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(qt2Var, b, objectVolatile, qt2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(qt2Var, j) == objectVolatile);
            }
            if (qt2Var3 != null) {
                unsafe.putObjectVolatile(qt2Var3, a, qt2Var);
            }
            if (!qt2Var.d() || qt2Var.c() == null) {
                if (qt2Var3 == null || !qt2Var3.d()) {
                    return;
                }
            }
        }
    }
}
