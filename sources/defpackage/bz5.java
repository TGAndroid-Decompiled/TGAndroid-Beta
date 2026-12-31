package defpackage;

import sun.misc.Unsafe;
public abstract class bz5 extends vh6 implements er3, ps5 {
    public lz5 d;

    @Override
    public final cs7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        bz5 bz5Var;
        Unsafe unsafe;
        long j;
        lz5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof bz5) {
                if (v == this) {
                    do {
                        unsafe = jy.a;
                        j = lz5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, hog.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof ps5) || ((ps5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof se9)) {
                        if (f == this) {
                            vh6 vh6Var = (vh6) f;
                            return;
                        }
                        f.getClass();
                        vh6 vh6Var2 = (vh6) f;
                        Unsafe unsafe2 = jy.a;
                        long j3 = vh6.c;
                        se9 se9Var = (se9) unsafe2.getObjectVolatile(vh6Var2, j3);
                        if (se9Var == null) {
                            se9Var = new se9(vh6Var2);
                            unsafe2.putObjectVolatile(vh6Var2, j3, se9Var);
                        }
                        se9 se9Var2 = se9Var;
                        while (true) {
                            Unsafe unsafe3 = jy.a;
                            long j4 = vh6.a;
                            bz5Var = this;
                            if (unsafe3.compareAndSwapObject(bz5Var, j4, f, se9Var2)) {
                                vh6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(bz5Var, j4) != f) {
                                break;
                            } else {
                                this = bz5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = bz5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final lz5 j() {
        lz5 lz5Var = this.d;
        if (lz5Var != null) {
            return lz5Var;
        }
        lv5.f("job");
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
