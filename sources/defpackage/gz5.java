package defpackage;

import sun.misc.Unsafe;
public abstract class gz5 extends xh6 implements gr3, ct5 {
    public qz5 d;

    @Override
    public final lr7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        gz5 gz5Var;
        Unsafe unsafe;
        long j;
        qz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof gz5) {
                if (v == this) {
                    do {
                        unsafe = rx.a;
                        j = qz5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, vld.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof ct5) || ((ct5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof pf9)) {
                        if (f == this) {
                            xh6 xh6Var = (xh6) f;
                            return;
                        }
                        f.getClass();
                        xh6 xh6Var2 = (xh6) f;
                        Unsafe unsafe2 = rx.a;
                        long j3 = xh6.c;
                        pf9 pf9Var = (pf9) unsafe2.getObjectVolatile(xh6Var2, j3);
                        if (pf9Var == null) {
                            pf9Var = new pf9(xh6Var2);
                            unsafe2.putObjectVolatile(xh6Var2, j3, pf9Var);
                        }
                        pf9 pf9Var2 = pf9Var;
                        while (true) {
                            Unsafe unsafe3 = rx.a;
                            long j4 = xh6.a;
                            gz5Var = this;
                            if (unsafe3.compareAndSwapObject(gz5Var, j4, f, pf9Var2)) {
                                xh6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(gz5Var, j4) != f) {
                                break;
                            } else {
                                this = gz5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = gz5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final qz5 j() {
        qz5 qz5Var = this.d;
        if (qz5Var != null) {
            return qz5Var;
        }
        qv5.e("job");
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
