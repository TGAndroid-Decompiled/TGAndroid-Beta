package defpackage;

import sun.misc.Unsafe;
public abstract class jw5 extends ze6 implements op3, gq5 {
    public tw5 d;

    @Override
    public final lo7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        jw5 jw5Var;
        Unsafe unsafe;
        long j;
        tw5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof jw5) {
                if (v == this) {
                    do {
                        unsafe = ex.a;
                        j = tw5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, vhd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof gq5) || ((gq5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof nc9)) {
                        if (f == this) {
                            ze6 ze6Var = (ze6) f;
                            return;
                        }
                        f.getClass();
                        ze6 ze6Var2 = (ze6) f;
                        Unsafe unsafe2 = ex.a;
                        long j3 = ze6.c;
                        nc9 nc9Var = (nc9) unsafe2.getObjectVolatile(ze6Var2, j3);
                        if (nc9Var == null) {
                            nc9Var = new nc9(ze6Var2);
                            unsafe2.putObjectVolatile(ze6Var2, j3, nc9Var);
                        }
                        nc9 nc9Var2 = nc9Var;
                        while (true) {
                            Unsafe unsafe3 = ex.a;
                            long j4 = ze6.a;
                            jw5Var = this;
                            if (unsafe3.compareAndSwapObject(jw5Var, j4, f, nc9Var2)) {
                                ze6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(jw5Var, j4) != f) {
                                break;
                            } else {
                                this = jw5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = jw5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final tw5 j() {
        tw5 tw5Var = this.d;
        if (tw5Var != null) {
            return tw5Var;
        }
        us5.e("job");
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
        return getClass().getSimpleName() + '@' + u93.a(this) + "[job@" + u93.a(j()) + ']';
    }
}
