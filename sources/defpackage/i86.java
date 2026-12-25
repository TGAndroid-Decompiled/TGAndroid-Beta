package defpackage;

import sun.misc.Unsafe;
public abstract class i86 extends cr6 implements yv3, r16 {
    public s86 d;

    @Override
    public final b28 b() {
        return null;
    }

    @Override
    public final void dispose() {
        i86 i86Var;
        Unsafe unsafe;
        long j;
        s86 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof i86) {
                if (v == this) {
                    do {
                        unsafe = ez.a;
                        j = s86.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, w1e.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof r16) || ((r16) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof vq9)) {
                        if (f == this) {
                            cr6 cr6Var = (cr6) f;
                            return;
                        }
                        f.getClass();
                        cr6 cr6Var2 = (cr6) f;
                        Unsafe unsafe2 = ez.a;
                        long j3 = cr6.c;
                        vq9 vq9Var = (vq9) unsafe2.getObjectVolatile(cr6Var2, j3);
                        if (vq9Var == null) {
                            vq9Var = new vq9(cr6Var2);
                            unsafe2.putObjectVolatile(cr6Var2, j3, vq9Var);
                        }
                        vq9 vq9Var2 = vq9Var;
                        while (true) {
                            Unsafe unsafe3 = ez.a;
                            long j4 = cr6.a;
                            i86Var = this;
                            if (unsafe3.compareAndSwapObject(i86Var, j4, f, vq9Var2)) {
                                cr6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(i86Var, j4) != f) {
                                break;
                            } else {
                                this = i86Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = i86Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final s86 j() {
        s86 s86Var = this.d;
        if (s86Var != null) {
            return s86Var;
        }
        n46.e("job");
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
        return getClass().getSimpleName() + '@' + oe3.a(this) + "[job@" + oe3.a(j()) + ']';
    }
}
