package defpackage;

import sun.misc.Unsafe;
public abstract class kw2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(kw2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(kw2.class.getDeclaredField("_prev$volatile"));
    }

    public kw2(rga rgaVar) {
        this._prev$volatile = rgaVar;
    }

    public final void b() {
        ez.a.putObjectVolatile(this, b, (Object) null);
    }

    public final kw2 c() {
        Object objectVolatile = ez.a.getObjectVolatile(this, a);
        if (objectVolatile == gk3.a) {
            return null;
        }
        return (kw2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        kw2 kw2Var;
        kw2 kw2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j = b;
            kw2 kw2Var3 = (kw2) unsafe2.getObjectVolatile(this, j);
            while (kw2Var3 != null && kw2Var3.d()) {
                kw2Var3 = (kw2) ez.a.getObjectVolatile(kw2Var3, j);
            }
            kw2 c2 = c();
            c2.getClass();
            do {
                kw2Var = c2;
                if (!kw2Var.d()) {
                    break;
                }
                c2 = kw2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ez.a.getObjectVolatile(kw2Var, j);
                if (((kw2) objectVolatile) == null) {
                    kw2Var2 = null;
                } else {
                    kw2Var2 = kw2Var3;
                }
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(kw2Var, b, objectVolatile, kw2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(kw2Var, j) == objectVolatile);
            }
            if (kw2Var3 != null) {
                unsafe.putObjectVolatile(kw2Var3, a, kw2Var);
            }
            if (!kw2Var.d() || kw2Var.c() == null) {
                if (kw2Var3 == null || !kw2Var3.d()) {
                    return;
                }
            }
        }
    }
}
