package defpackage;

import sun.misc.Unsafe;
public abstract class ez5 extends vh6 implements fr3, at5 {
    public oz5 d;

    @Override
    public final kr7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        ez5 ez5Var;
        Unsafe unsafe;
        long j;
        oz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof ez5) {
                if (v == this) {
                    do {
                        unsafe = qx.a;
                        j = oz5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, vld.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof at5) || ((at5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof of9)) {
                        if (f == this) {
                            vh6 vh6Var = (vh6) f;
                            return;
                        }
                        f.getClass();
                        vh6 vh6Var2 = (vh6) f;
                        Unsafe unsafe2 = qx.a;
                        long j3 = vh6.c;
                        of9 of9Var = (of9) unsafe2.getObjectVolatile(vh6Var2, j3);
                        if (of9Var == null) {
                            of9Var = new of9(vh6Var2);
                            unsafe2.putObjectVolatile(vh6Var2, j3, of9Var);
                        }
                        of9 of9Var2 = of9Var;
                        while (true) {
                            Unsafe unsafe3 = qx.a;
                            long j4 = vh6.a;
                            ez5Var = this;
                            if (unsafe3.compareAndSwapObject(ez5Var, j4, f, of9Var2)) {
                                vh6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(ez5Var, j4) != f) {
                                break;
                            } else {
                                this = ez5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = ez5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final oz5 j() {
        oz5 oz5Var = this.d;
        if (oz5Var != null) {
            return oz5Var;
        }
        ov5.e("job");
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
