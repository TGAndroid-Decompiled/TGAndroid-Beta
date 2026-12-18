package defpackage;

import sun.misc.Unsafe;
public abstract class jv2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ey.a;
        a = unsafe.objectFieldOffset(jv2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(jv2.class.getDeclaredField("_prev$volatile"));
    }

    public jv2(bga bgaVar) {
        this._prev$volatile = bgaVar;
    }

    public final void b() {
        ey.a.putObjectVolatile(this, b, (Object) null);
    }

    public final jv2 c() {
        Object objectVolatile = ey.a.getObjectVolatile(this, a);
        if (objectVolatile == dj3.a) {
            return null;
        }
        return (jv2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        jv2 jv2Var;
        jv2 jv2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ey.a;
            long j = b;
            jv2 jv2Var3 = (jv2) unsafe2.getObjectVolatile(this, j);
            while (jv2Var3 != null && jv2Var3.d()) {
                jv2Var3 = (jv2) ey.a.getObjectVolatile(jv2Var3, j);
            }
            jv2 c2 = c();
            c2.getClass();
            do {
                jv2Var = c2;
                if (!jv2Var.d()) {
                    break;
                }
                c2 = jv2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ey.a.getObjectVolatile(jv2Var, j);
                if (((jv2) objectVolatile) == null) {
                    jv2Var2 = null;
                } else {
                    jv2Var2 = jv2Var3;
                }
                do {
                    unsafe = ey.a;
                    if (unsafe.compareAndSwapObject(jv2Var, b, objectVolatile, jv2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(jv2Var, j) == objectVolatile);
            }
            if (jv2Var3 != null) {
                unsafe.putObjectVolatile(jv2Var3, a, jv2Var);
            }
            if (!jv2Var.d() || jv2Var.c() == null) {
                if (jv2Var3 == null || !jv2Var3.d()) {
                    return;
                }
            }
        }
    }
}
