package defpackage;

import sun.misc.Unsafe;
public abstract class ex5 extends uf6 implements lq3, cr5 {
    public ox5 d;

    @Override
    public final vo7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        ex5 ex5Var;
        Unsafe unsafe;
        long j;
        ox5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof ex5) {
                if (v == this) {
                    do {
                        unsafe = fy.a;
                        j = ox5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, mid.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof cr5) || ((cr5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof xc9)) {
                        if (f == this) {
                            uf6 uf6Var = (uf6) f;
                            return;
                        }
                        f.getClass();
                        uf6 uf6Var2 = (uf6) f;
                        Unsafe unsafe2 = fy.a;
                        long j3 = uf6.c;
                        xc9 xc9Var = (xc9) unsafe2.getObjectVolatile(uf6Var2, j3);
                        if (xc9Var == null) {
                            xc9Var = new xc9(uf6Var2);
                            unsafe2.putObjectVolatile(uf6Var2, j3, xc9Var);
                        }
                        xc9 xc9Var2 = xc9Var;
                        while (true) {
                            Unsafe unsafe3 = fy.a;
                            long j4 = uf6.a;
                            ex5Var = this;
                            if (unsafe3.compareAndSwapObject(ex5Var, j4, f, xc9Var2)) {
                                uf6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(ex5Var, j4) != f) {
                                break;
                            } else {
                                this = ex5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = ex5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final ox5 j() {
        ox5 ox5Var = this.d;
        if (ox5Var != null) {
            return ox5Var;
        }
        pt5.e("job");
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
        return getClass().getSimpleName() + '@' + ta3.a(this) + "[job@" + ta3.a(j()) + ']';
    }
}
