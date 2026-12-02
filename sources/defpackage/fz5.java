package defpackage;

import sun.misc.Unsafe;
public abstract class fz5 extends wh6 implements fr3, bt5 {
    public pz5 d;

    @Override
    public final lr7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        fz5 fz5Var;
        Unsafe unsafe;
        long j;
        pz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof fz5) {
                if (v == this) {
                    do {
                        unsafe = qx.a;
                        j = pz5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, wld.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof bt5) || ((bt5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof pf9)) {
                        if (f == this) {
                            wh6 wh6Var = (wh6) f;
                            return;
                        }
                        f.getClass();
                        wh6 wh6Var2 = (wh6) f;
                        Unsafe unsafe2 = qx.a;
                        long j3 = wh6.c;
                        pf9 pf9Var = (pf9) unsafe2.getObjectVolatile(wh6Var2, j3);
                        if (pf9Var == null) {
                            pf9Var = new pf9(wh6Var2);
                            unsafe2.putObjectVolatile(wh6Var2, j3, pf9Var);
                        }
                        pf9 pf9Var2 = pf9Var;
                        while (true) {
                            Unsafe unsafe3 = qx.a;
                            long j4 = wh6.a;
                            fz5Var = this;
                            if (unsafe3.compareAndSwapObject(fz5Var, j4, f, pf9Var2)) {
                                wh6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(fz5Var, j4) != f) {
                                break;
                            } else {
                                this = fz5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = fz5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final pz5 j() {
        pz5 pz5Var = this.d;
        if (pz5Var != null) {
            return pz5Var;
        }
        pv5.e("job");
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
