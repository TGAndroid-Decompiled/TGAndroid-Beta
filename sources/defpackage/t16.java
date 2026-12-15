package defpackage;

import sun.misc.Unsafe;
public abstract class t16 extends mk6 implements bs3, ov5 {
    public d26 d;

    @Override
    public final uu7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        t16 t16Var;
        Unsafe unsafe;
        long j;
        d26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof t16) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = d26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, upd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof ov5) || ((ov5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof bj9)) {
                        if (f == this) {
                            mk6 mk6Var = (mk6) f;
                            return;
                        }
                        f.getClass();
                        mk6 mk6Var2 = (mk6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = mk6.c;
                        bj9 bj9Var = (bj9) unsafe2.getObjectVolatile(mk6Var2, j3);
                        if (bj9Var == null) {
                            bj9Var = new bj9(mk6Var2);
                            unsafe2.putObjectVolatile(mk6Var2, j3, bj9Var);
                        }
                        bj9 bj9Var2 = bj9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = mk6.a;
                            t16Var = this;
                            if (unsafe3.compareAndSwapObject(t16Var, j4, f, bj9Var2)) {
                                mk6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(t16Var, j4) != f) {
                                break;
                            } else {
                                this = t16Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = t16Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final d26 j() {
        d26 d26Var = this.d;
        if (d26Var != null) {
            return d26Var;
        }
        by5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override
    public final String toString() {
        return getClass().getSimpleName() + '@' + gc3.a(this) + "[job@" + gc3.a(j()) + ']';
    }
}
