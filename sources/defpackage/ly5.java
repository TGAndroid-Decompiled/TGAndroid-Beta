package defpackage;

import sun.misc.Unsafe;
public abstract class ly5 extends ch6 implements lq3, hs5 {
    public vy5 d;

    @Override
    public final uq7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        ly5 ly5Var;
        Unsafe unsafe;
        long j;
        vy5 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof ly5) {
                if (v == this) {
                    do {
                        unsafe = dx.a;
                        j = vy5.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, vkd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof hs5) || ((hs5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ye9)) {
                        if (f == this) {
                            ch6 ch6Var = (ch6) f;
                            return;
                        }
                        f.getClass();
                        ch6 ch6Var2 = (ch6) f;
                        Unsafe unsafe2 = dx.a;
                        long j3 = ch6.c;
                        ye9 ye9Var = (ye9) unsafe2.getObjectVolatile(ch6Var2, j3);
                        if (ye9Var == null) {
                            ye9Var = new ye9(ch6Var2);
                            unsafe2.putObjectVolatile(ch6Var2, j3, ye9Var);
                        }
                        ye9 ye9Var2 = ye9Var;
                        while (true) {
                            Unsafe unsafe3 = dx.a;
                            long j4 = ch6.a;
                            ly5Var = this;
                            if (unsafe3.compareAndSwapObject(ly5Var, j4, f, ye9Var2)) {
                                ch6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(ly5Var, j4) != f) {
                                break;
                            } else {
                                this = ly5Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = ly5Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final vy5 j() {
        vy5 vy5Var = this.d;
        if (vy5Var != null) {
            return vy5Var;
        }
        vu5.e("job");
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
        return getClass().getSimpleName() + '@' + ra3.a(this) + "[job@" + ra3.a(j()) + ']';
    }
}
