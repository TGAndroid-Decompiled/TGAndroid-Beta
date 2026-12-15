package defpackage;

import sun.misc.Unsafe;
public abstract class du2 {
    public static final long a;
    public static final long b;
    public static final int c = 0;
    private volatile Object _next$volatile;
    private volatile Object _prev$volatile;

    static {
        Unsafe unsafe = cy.a;
        a = unsafe.objectFieldOffset(du2.class.getDeclaredField("_next$volatile"));
        b = unsafe.objectFieldOffset(du2.class.getDeclaredField("_prev$volatile"));
    }

    public du2(i8a i8aVar) {
        this._prev$volatile = i8aVar;
    }

    public final void b() {
        cy.a.putObjectVolatile(this, b, (Object) null);
    }

    public final du2 c() {
        Object objectVolatile = cy.a.getObjectVolatile(this, a);
        if (objectVolatile == pg3.a) {
            return null;
        }
        return (du2) objectVolatile;
    }

    public abstract boolean d();

    public final void e() {
        du2 du2Var;
        du2 du2Var2;
        Unsafe unsafe;
        if (c() == null) {
            return;
        }
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = b;
            du2 du2Var3 = (du2) unsafe2.getObjectVolatile(this, j);
            while (du2Var3 != null && du2Var3.d()) {
                du2Var3 = (du2) cy.a.getObjectVolatile(du2Var3, j);
            }
            du2 c2 = c();
            c2.getClass();
            do {
                du2Var = c2;
                if (!du2Var.d()) {
                    break;
                }
                c2 = du2Var.c();
            } while (c2 != null);
            while (true) {
                Object objectVolatile = cy.a.getObjectVolatile(du2Var, j);
                if (((du2) objectVolatile) == null) {
                    du2Var2 = null;
                } else {
                    du2Var2 = du2Var3;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(du2Var, b, objectVolatile, du2Var2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(du2Var, j) == objectVolatile);
            }
            if (du2Var3 != null) {
                unsafe.putObjectVolatile(du2Var3, a, du2Var);
            }
            if (!du2Var.d() || du2Var.c() == null) {
                if (du2Var3 == null || !du2Var3.d()) {
                    return;
                }
            }
        }
    }
}
