package defpackage;

import sun.misc.Unsafe;
public abstract class l26 extends rk6 implements ts3, xv5 {
    public v26 d;

    @Override
    public final ev7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        l26 l26Var;
        Unsafe unsafe;
        long j;
        v26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof l26) {
                if (v == this) {
                    do {
                        unsafe = ny.a;
                        j = v26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, ycg.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof xv5) || ((xv5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ki9)) {
                        if (f == this) {
                            rk6 rk6Var = (rk6) f;
                            return;
                        }
                        f.getClass();
                        rk6 rk6Var2 = (rk6) f;
                        Unsafe unsafe2 = ny.a;
                        long j3 = rk6.c;
                        ki9 ki9Var = (ki9) unsafe2.getObjectVolatile(rk6Var2, j3);
                        if (ki9Var == null) {
                            ki9Var = new ki9(rk6Var2);
                            unsafe2.putObjectVolatile(rk6Var2, j3, ki9Var);
                        }
                        ki9 ki9Var2 = ki9Var;
                        while (true) {
                            Unsafe unsafe3 = ny.a;
                            long j4 = rk6.a;
                            l26Var = this;
                            if (unsafe3.compareAndSwapObject(l26Var, j4, f, ki9Var2)) {
                                rk6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(l26Var, j4) != f) {
                                break;
                            } else {
                                this = l26Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = l26Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final v26 j() {
        v26 v26Var = this.d;
        if (v26Var != null) {
            return v26Var;
        }
        uy5.f("job");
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
        return getClass().getSimpleName() + '@' + lb3.a(this) + "[job@" + lb3.a(j()) + ']';
    }
}
