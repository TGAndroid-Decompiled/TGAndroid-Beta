package defpackage;

import sun.misc.Unsafe;
public abstract class qz5 extends hi6 implements gr3, jt5 {
    public a06 d;

    @Override
    public final ys7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        qz5 qz5Var;
        Unsafe unsafe;
        long j;
        a06 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof qz5) {
                if (v == this) {
                    do {
                        unsafe = rx.a;
                        j = a06.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, lnd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof jt5) || ((jt5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ug9)) {
                        if (f == this) {
                            hi6 hi6Var = (hi6) f;
                            return;
                        }
                        f.getClass();
                        hi6 hi6Var2 = (hi6) f;
                        Unsafe unsafe2 = rx.a;
                        long j3 = hi6.c;
                        ug9 ug9Var = (ug9) unsafe2.getObjectVolatile(hi6Var2, j3);
                        if (ug9Var == null) {
                            ug9Var = new ug9(hi6Var2);
                            unsafe2.putObjectVolatile(hi6Var2, j3, ug9Var);
                        }
                        ug9 ug9Var2 = ug9Var;
                        while (true) {
                            Unsafe unsafe3 = rx.a;
                            long j4 = hi6.a;
                            qz5Var = this;
                            if (unsafe3.compareAndSwapObject(qz5Var, j4, f, ug9Var2)) {
                                hi6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(qz5Var, j4) != f) {
                                break;
                            } else {
                                this = qz5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = qz5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final a06 j() {
        a06 a06Var = this.d;
        if (a06Var != null) {
            return a06Var;
        }
        yv5.e("job");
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
        return getClass().getSimpleName() + '@' + kb3.a(this) + "[job@" + kb3.a(j()) + ']';
    }
}
