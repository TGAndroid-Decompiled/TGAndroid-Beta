package defpackage;

import sun.misc.Unsafe;
public abstract class d76 extends wp6 implements tu3, o06 {
    public n76 d;

    @Override
    public final a18 b() {
        return null;
    }

    @Override
    public final void dispose() {
        d76 d76Var;
        Unsafe unsafe;
        long j;
        n76 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof d76) {
                if (v == this) {
                    do {
                        unsafe = ey.a;
                        j = n76.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, q0e.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof o06) || ((o06) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof dq9)) {
                        if (f == this) {
                            wp6 wp6Var = (wp6) f;
                            return;
                        }
                        f.getClass();
                        wp6 wp6Var2 = (wp6) f;
                        Unsafe unsafe2 = ey.a;
                        long j3 = wp6.c;
                        dq9 dq9Var = (dq9) unsafe2.getObjectVolatile(wp6Var2, j3);
                        if (dq9Var == null) {
                            dq9Var = new dq9(wp6Var2);
                            unsafe2.putObjectVolatile(wp6Var2, j3, dq9Var);
                        }
                        dq9 dq9Var2 = dq9Var;
                        while (true) {
                            Unsafe unsafe3 = ey.a;
                            long j4 = wp6.a;
                            d76Var = this;
                            if (unsafe3.compareAndSwapObject(d76Var, j4, f, dq9Var2)) {
                                wp6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(d76Var, j4) != f) {
                                break;
                            } else {
                                this = d76Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = d76Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final n76 j() {
        n76 n76Var = this.d;
        if (n76Var != null) {
            return n76Var;
        }
        j36.e("job");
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
        return getClass().getSimpleName() + '@' + md3.a(this) + "[job@" + md3.a(j()) + ']';
    }
}
