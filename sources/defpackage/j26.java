package defpackage;

import sun.misc.Unsafe;
public abstract class j26 extends dl6 implements hs3, dw5 {
    public t26 d;

    @Override
    public final dw7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        j26 j26Var;
        Unsafe unsafe;
        long j;
        t26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof j26) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = t26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, ltd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof dw5) || ((dw5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof cl9)) {
                        if (f == this) {
                            dl6 dl6Var = (dl6) f;
                            return;
                        }
                        f.getClass();
                        dl6 dl6Var2 = (dl6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = dl6.c;
                        cl9 cl9Var = (cl9) unsafe2.getObjectVolatile(dl6Var2, j3);
                        if (cl9Var == null) {
                            cl9Var = new cl9(dl6Var2);
                            unsafe2.putObjectVolatile(dl6Var2, j3, cl9Var);
                        }
                        cl9 cl9Var2 = cl9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = dl6.a;
                            j26Var = this;
                            if (unsafe3.compareAndSwapObject(j26Var, j4, f, cl9Var2)) {
                                dl6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(j26Var, j4) != f) {
                                break;
                            } else {
                                this = j26Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = j26Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final t26 j() {
        t26 t26Var = this.d;
        if (t26Var != null) {
            return t26Var;
        }
        ry5.e("job");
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
        return getClass().getSimpleName() + '@' + bc3.a(this) + "[job@" + bc3.a(j()) + ']';
    }
}
