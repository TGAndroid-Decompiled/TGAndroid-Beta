package defpackage;

import sun.misc.Unsafe;
public abstract class mx5 extends eg6 implements rp3, kr5 {
    public wx5 d;

    @Override
    public final sp7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        mx5 mx5Var;
        Unsafe unsafe;
        long j;
        wx5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof mx5) {
                if (v == this) {
                    do {
                        unsafe = ex.a;
                        j = wx5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, sjd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof kr5) || ((kr5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ud9)) {
                        if (f == this) {
                            eg6 eg6Var = (eg6) f;
                            return;
                        }
                        f.getClass();
                        eg6 eg6Var2 = (eg6) f;
                        Unsafe unsafe2 = ex.a;
                        long j3 = eg6.c;
                        ud9 ud9Var = (ud9) unsafe2.getObjectVolatile(eg6Var2, j3);
                        if (ud9Var == null) {
                            ud9Var = new ud9(eg6Var2);
                            unsafe2.putObjectVolatile(eg6Var2, j3, ud9Var);
                        }
                        ud9 ud9Var2 = ud9Var;
                        while (true) {
                            Unsafe unsafe3 = ex.a;
                            long j4 = eg6.a;
                            mx5Var = this;
                            if (unsafe3.compareAndSwapObject(mx5Var, j4, f, ud9Var2)) {
                                eg6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(mx5Var, j4) != f) {
                                break;
                            } else {
                                this = mx5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = mx5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final wx5 j() {
        wx5 wx5Var = this.d;
        if (wx5Var != null) {
            return wx5Var;
        }
        xt5.e("job");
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
        return getClass().getSimpleName() + '@' + x93.a(this) + "[job@" + x93.a(j()) + ']';
    }
}
