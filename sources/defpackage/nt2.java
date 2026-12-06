package defpackage;

import sun.misc.Unsafe;
public abstract class nt2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = wx.a;
        a = unsafe.objectFieldOffset(nt2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(nt2.class.getDeclaredField("_prev$volatile"));
    }

    public nt2(k6a k6aVar) {
        this._prev$volatile = k6aVar;
    }

    public final void b() {
        wx.a.putObjectVolatile(this, b, (Object) null);
    }

    public final nt2 c() {
        Object objectVolatile = wx.a.getObjectVolatile(this, a);
        if (objectVolatile == zf3.a) {
            return null;
        }
        return (nt2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        nt2 nt2Var;
        nt2 nt2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = wx.a;
            long j = b;
            nt2 nt2Var3 = (nt2) unsafe2.getObjectVolatile(this, j);
            while (nt2Var3 != null && nt2Var3.d()) {
                nt2Var3 = (nt2) wx.a.getObjectVolatile(nt2Var3, j);
            }
            nt2 c2 = c();
            c2.getClass();
            do {
                nt2Var = c2;
                if (!nt2Var.d()) {
                    break;
                }
                c2 = nt2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = wx.a.getObjectVolatile(nt2Var, j);
                if (((nt2) objectVolatile) == null) {
                    nt2Var2 = null;
                } else {
                    nt2Var2 = nt2Var3;
                }
                do {
                    unsafe = wx.a;
                    if (unsafe.compareAndSwapObject(nt2Var, b, objectVolatile, nt2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(nt2Var, j) == objectVolatile);
            }
            if (nt2Var3 != null) {
                unsafe.putObjectVolatile(nt2Var3, a, nt2Var);
            }
            if (!nt2Var.d() || nt2Var.c() == null) {
                if (nt2Var3 == null || !nt2Var3.d()) {
                    return;
                }
            }
        }
    }
}
