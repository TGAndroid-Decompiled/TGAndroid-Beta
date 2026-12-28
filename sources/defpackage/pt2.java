package defpackage;

import sun.misc.Unsafe;
public abstract class pt2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ny.a;
        a = unsafe.objectFieldOffset(pt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(pt2.class.getDeclaredField("_prev$volatile"));
    }

    public pt2(p7a p7aVar) {
        this._prev$volatile = p7aVar;
    }

    public final void b() {
        ny.a.putObjectVolatile(this, b, (Object) null);
    }

    public final pt2 c() {
        Object objectVolatile = ny.a.getObjectVolatile(this, a);
        if (objectVolatile == eu3.c) {
            return null;
        }
        return (pt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        pt2 pt2Var;
        pt2 pt2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j = b;
            pt2 pt2Var3 = (pt2) unsafe2.getObjectVolatile(this, j);
            while (pt2Var3 != null && pt2Var3.d()) {
                pt2Var3 = (pt2) ny.a.getObjectVolatile(pt2Var3, j);
            }
            pt2 c2 = c();
            c2.getClass();
            do {
                pt2Var = c2;
                if (!pt2Var.d()) {
                    break;
                }
                c2 = pt2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ny.a.getObjectVolatile(pt2Var, j);
                if (((pt2) objectVolatile) == null) {
                    pt2Var2 = null;
                } else {
                    pt2Var2 = pt2Var3;
                }
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(pt2Var, b, objectVolatile, pt2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(pt2Var, j) == objectVolatile);
            }
            if (pt2Var3 != null) {
                unsafe.putObjectVolatile(pt2Var3, a, pt2Var);
            }
            if (!pt2Var.d() || pt2Var.c() == null) {
                if (pt2Var3 == null || !pt2Var3.d()) {
                    return;
                }
            }
        }
    }
}
