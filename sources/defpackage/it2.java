package defpackage;

import sun.misc.Unsafe;
public abstract class it2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = qx.a;
        a = unsafe.objectFieldOffset(it2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(it2.class.getDeclaredField("_prev$volatile"));
    }

    public it2(r4a r4aVar) {
        this._prev$volatile = r4aVar;
    }

    public final void b() {
        qx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final it2 c() {
        Object objectVolatile = qx.a.getObjectVolatile(this, a);
        if (objectVolatile == tf3.a) {
            return null;
        }
        return (it2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        it2 it2Var;
        it2 it2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = qx.a;
            long j = b;
            it2 it2Var3 = (it2) unsafe2.getObjectVolatile(this, j);
            while (it2Var3 != null && it2Var3.d()) {
                it2Var3 = (it2) qx.a.getObjectVolatile(it2Var3, j);
            }
            it2 c2 = c();
            c2.getClass();
            do {
                it2Var = c2;
                if (!it2Var.d()) {
                    break;
                }
                c2 = it2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = qx.a.getObjectVolatile(it2Var, j);
                if (((it2) objectVolatile) == null) {
                    it2Var2 = null;
                } else {
                    it2Var2 = it2Var3;
                }
                do {
                    unsafe = qx.a;
                    if (unsafe.compareAndSwapObject(it2Var, b, objectVolatile, it2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(it2Var, j) == objectVolatile);
            }
            if (it2Var3 != null) {
                unsafe.putObjectVolatile(it2Var3, a, it2Var);
            }
            if (!it2Var.d() || it2Var.c() == null) {
                if (it2Var3 == null || !it2Var3.d()) {
                    return;
                }
            }
        }
    }
}
