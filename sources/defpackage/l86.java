package defpackage;

import sun.misc.Unsafe;
public abstract class l86 extends fr6 implements aw3, v16 {
    public v86 d;

    @Override
    public final o28 b() {
        return null;
    }

    @Override
    public final void dispose() {
        l86 l86Var;
        Unsafe unsafe;
        long j;
        v86 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof l86) {
                if (v == this) {
                    do {
                        unsafe = ez.a;
                        j = v86.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, e3e.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof v16) || ((v16) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof vr9)) {
                        if (f == this) {
                            fr6 fr6Var = (fr6) f;
                            return;
                        }
                        f.getClass();
                        fr6 fr6Var2 = (fr6) f;
                        Unsafe unsafe2 = ez.a;
                        long j3 = fr6.c;
                        vr9 vr9Var = (vr9) unsafe2.getObjectVolatile(fr6Var2, j3);
                        if (vr9Var == null) {
                            vr9Var = new vr9(fr6Var2);
                            unsafe2.putObjectVolatile(fr6Var2, j3, vr9Var);
                        }
                        vr9 vr9Var2 = vr9Var;
                        while (true) {
                            Unsafe unsafe3 = ez.a;
                            long j4 = fr6.a;
                            l86Var = this;
                            if (unsafe3.compareAndSwapObject(l86Var, j4, f, vr9Var2)) {
                                fr6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(l86Var, j4) != f) {
                                break;
                            } else {
                                this = l86Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = l86Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final v86 j() {
        v86 v86Var = this.d;
        if (v86Var != null) {
            return v86Var;
        }
        q46.e("job");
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
        return getClass().getSimpleName() + '@' + qe3.a(this) + "[job@" + qe3.a(j()) + ']';
    }
}
