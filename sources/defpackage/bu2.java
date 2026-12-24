package defpackage;

import sun.misc.Unsafe;
public abstract class bu2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(bu2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(bu2.class.getDeclaredField("_prev$volatile"));
    }

    public bu2(daa daaVar) {
        this._prev$volatile = daaVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final bu2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == mg3.a) {
            return null;
        }
        return (bu2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        bu2 bu2Var;
        bu2 bu2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            bu2 bu2Var3 = (bu2) unsafe2.getObjectVolatile(this, j);
            while (bu2Var3 != null && bu2Var3.d()) {
                bu2Var3 = (bu2) cy.a.getObjectVolatile(bu2Var3, j);
            }
            bu2 c2 = c();
            c2.getClass();
            do {
                bu2Var = c2;
                if (!bu2Var.d()) {
                    break;
                }
                c2 = bu2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(bu2Var, j);
                if (((bu2) objectVolatile) == null) {
                    bu2Var2 = null;
                } else {
                    bu2Var2 = bu2Var3;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(bu2Var, b, objectVolatile, bu2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(bu2Var, j) == objectVolatile);
            }
            if (bu2Var3 != null) {
                unsafe.putObjectVolatile(bu2Var3, a, bu2Var);
            }
            if (!bu2Var.d() || bu2Var.c() == null) {
                if (bu2Var3 == null || !bu2Var3.d()) {
                    return;
                }
            }
        }
    }
}
