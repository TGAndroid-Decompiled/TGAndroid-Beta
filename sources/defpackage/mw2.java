package defpackage;

import sun.misc.Unsafe;
public abstract class mw2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = ez.a;
        a = unsafe.objectFieldOffset(mw2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(mw2.class.getDeclaredField("_prev$volatile"));
    }

    public mw2(rha rhaVar) {
        this._prev$volatile = rhaVar;
    }

    public final void b() {
        ez.a.putObjectVolatile(this, b, (Object) null);
    }

    public final mw2 c() {
        Object objectVolatile = ez.a.getObjectVolatile(this, a);
        if (objectVolatile == ik3.a) {
            return null;
        }
        return (mw2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        mw2 mw2Var;
        mw2 mw2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = ez.a;
            long j = b;
            mw2 mw2Var3 = (mw2) unsafe2.getObjectVolatile(this, j);
            while (mw2Var3 != null && mw2Var3.d()) {
                mw2Var3 = (mw2) ez.a.getObjectVolatile(mw2Var3, j);
            }
            mw2 c2 = c();
            c2.getClass();
            do {
                mw2Var = c2;
                if (!mw2Var.d()) {
                    break;
                }
                c2 = mw2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = ez.a.getObjectVolatile(mw2Var, j);
                if (((mw2) objectVolatile) == null) {
                    mw2Var2 = null;
                } else {
                    mw2Var2 = mw2Var3;
                }
                do {
                    unsafe = ez.a;
                    if (unsafe.compareAndSwapObject(mw2Var, b, objectVolatile, mw2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(mw2Var, j) == objectVolatile);
            }
            if (mw2Var3 != null) {
                unsafe.putObjectVolatile(mw2Var3, a, mw2Var);
            }
            if (!mw2Var.d() || mw2Var.c() == null) {
                if (mw2Var3 == null || !mw2Var3.d()) {
                    return;
                }
            }
        }
    }
}
