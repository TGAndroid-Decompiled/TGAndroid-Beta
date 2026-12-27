package defpackage;

import sun.misc.Unsafe;
public abstract class ew2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = cz.a;
        a = unsafe.objectFieldOffset(ew2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(ew2.class.getDeclaredField("_prev$volatile"));
    }

    public ew2(jha jhaVar) {
        this._prev$volatile = jhaVar;
    }

    public final void b() {
        cz.a.putObjectVolatile(this, b, (Object) null);
    }

    public final ew2 c() {
        Object objectVolatile = cz.a.getObjectVolatile(this, a);
        if (objectVolatile == gx3.c) {
            return null;
        }
        return (ew2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        ew2 ew2Var;
        ew2 ew2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j = b;
            ew2 ew2Var3 = (ew2) unsafe2.getObjectVolatile(this, j);
            while (ew2Var3 != null && ew2Var3.d()) {
                ew2Var3 = (ew2) cz.a.getObjectVolatile(ew2Var3, j);
            }
            ew2 c2 = c();
            c2.getClass();
            do {
                ew2Var = c2;
                if (!ew2Var.d()) {
                    break;
                }
                c2 = ew2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cz.a.getObjectVolatile(ew2Var, j);
                if (((ew2) objectVolatile) == null) {
                    ew2Var2 = null;
                } else {
                    ew2Var2 = ew2Var3;
                }
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(ew2Var, b, objectVolatile, ew2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(ew2Var, j) == objectVolatile);
            }
            if (ew2Var3 != null) {
                unsafe.putObjectVolatile(ew2Var3, a, ew2Var);
            }
            if (!ew2Var.d() || ew2Var.c() == null) {
                if (ew2Var3 == null || !ew2Var3.d()) {
                    return;
                }
            }
        }
    }
}
