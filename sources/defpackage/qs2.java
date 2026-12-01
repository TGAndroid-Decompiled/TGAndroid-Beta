package defpackage;

import sun.misc.Unsafe;
public abstract class qs2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = dx.a;
        a = unsafe.objectFieldOffset(qs2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(qs2.class.getDeclaredField("_prev$volatile"));
    }

    public qs2(b4a b4aVar) {
        this._prev$volatile = b4aVar;
    }

    public final void b() {
        dx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final qs2 c() {
        Object objectVolatile = dx.a.getObjectVolatile(this, a);
        if (objectVolatile == af3.a) {
            return null;
        }
        return (qs2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        qs2 qs2Var;
        qs2 qs2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j = b;
            qs2 qs2Var3 = (qs2) unsafe2.getObjectVolatile(this, j);
            while (qs2Var3 != null && qs2Var3.d()) {
                qs2Var3 = (qs2) dx.a.getObjectVolatile(qs2Var3, j);
            }
            qs2 c2 = c();
            c2.getClass();
            do {
                qs2Var = c2;
                if (!qs2Var.d()) {
                    break;
                }
                c2 = qs2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = dx.a.getObjectVolatile(qs2Var, j);
                if (((qs2) objectVolatile) == null) {
                    qs2Var2 = null;
                } else {
                    qs2Var2 = qs2Var3;
                }
                do {
                    unsafe = dx.a;
                    if (unsafe.compareAndSwapObject(qs2Var, b, objectVolatile, qs2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(qs2Var, j) == objectVolatile);
            }
            if (qs2Var3 != null) {
                unsafe.putObjectVolatile(qs2Var3, a, qs2Var);
            }
            if (!qs2Var.d() || qs2Var.c() == null) {
                if (qs2Var3 == null || !qs2Var3.d()) {
                    return;
                }
            }
        }
    }
}
