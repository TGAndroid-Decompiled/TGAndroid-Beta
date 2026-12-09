package defpackage;

import sun.misc.Unsafe;
public abstract class st2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(st2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(st2.class.getDeclaredField("_prev$volatile"));
    }

    public st2(e7a e7aVar) {
        this._prev$volatile = e7aVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final st2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == dg3.a) {
            return null;
        }
        return (st2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        st2 st2Var;
        st2 st2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            st2 st2Var3 = (st2) unsafe2.getObjectVolatile(this, j);
            while (st2Var3 != null && st2Var3.d()) {
                st2Var3 = (st2) cy.a.getObjectVolatile(st2Var3, j);
            }
            st2 c2 = c();
            c2.getClass();
            do {
                st2Var = c2;
                if (!st2Var.d()) {
                    break;
                }
                c2 = st2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(st2Var, j);
                if (((st2) objectVolatile) == null) {
                    st2Var2 = null;
                } else {
                    st2Var2 = st2Var3;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(st2Var, b, objectVolatile, st2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(st2Var, j) == objectVolatile);
            }
            if (st2Var3 != null) {
                unsafe.putObjectVolatile(st2Var3, a, st2Var);
            }
            if (!st2Var.d() || st2Var.c() == null) {
                if (st2Var3 == null || !st2Var3.d()) {
                    return;
                }
            }
        }
    }
}
