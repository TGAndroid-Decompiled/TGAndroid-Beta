package defpackage;

import sun.misc.Unsafe;
public abstract class as2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = jy.a;
        a = unsafe.objectFieldOffset(as2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(as2.class.getDeclaredField("_prev$volatile"));
    }

    public as2(j3a j3aVar) {
        this._prev$volatile = j3aVar;
    }

    public final void b() {
        jy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final as2 c() {
        Object objectVolatile = jy.a.getObjectVolatile(this, a);
        if (objectVolatile == ps3.c) {
            return null;
        }
        return (as2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        as2 as2Var;
        as2 as2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = jy.a;
            long j = b;
            as2 as2Var3 = (as2) unsafe2.getObjectVolatile(this, j);
            while (as2Var3 != null && as2Var3.d()) {
                as2Var3 = (as2) jy.a.getObjectVolatile(as2Var3, j);
            }
            as2 c2 = c();
            c2.getClass();
            do {
                as2Var = c2;
                if (!as2Var.d()) {
                    break;
                }
                c2 = as2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = jy.a.getObjectVolatile(as2Var, j);
                if (((as2) objectVolatile) == null) {
                    as2Var2 = null;
                } else {
                    as2Var2 = as2Var3;
                }
                do {
                    unsafe = jy.a;
                    if (unsafe.compareAndSwapObject(as2Var, b, objectVolatile, as2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(as2Var, j) == objectVolatile);
            }
            if (as2Var3 != null) {
                unsafe.putObjectVolatile(as2Var3, a, as2Var);
            }
            if (!as2Var.d() || as2Var.c() == null) {
                if (as2Var3 == null || !as2Var3.d()) {
                    return;
                }
            }
        }
    }
}
