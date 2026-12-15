package defpackage;

import sun.misc.Unsafe;
public abstract class v16 extends ok6 implements ds3, qv5 {
    public f26 d;

    @Override
    public final xu7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        v16 v16Var;
        Unsafe unsafe;
        long j;
        f26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof v16) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = f26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, eqd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof qv5) || ((qv5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ej9)) {
                        if (f == this) {
                            ok6 ok6Var = (ok6) f;
                            return;
                        }
                        f.getClass();
                        ok6 ok6Var2 = (ok6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = ok6.c;
                        ej9 ej9Var = (ej9) unsafe2.getObjectVolatile(ok6Var2, j3);
                        if (ej9Var == null) {
                            ej9Var = new ej9(ok6Var2);
                            unsafe2.putObjectVolatile(ok6Var2, j3, ej9Var);
                        }
                        ej9 ej9Var2 = ej9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = ok6.a;
                            v16Var = this;
                            if (unsafe3.compareAndSwapObject(v16Var, j4, f, ej9Var2)) {
                                ok6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(v16Var, j4) != f) {
                                break;
                            } else {
                                this = v16Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = v16Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final f26 j() {
        f26 f26Var = this.d;
        if (f26Var != null) {
            return f26Var;
        }
        dy5.e("job");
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
        return getClass().getSimpleName() + '@' + gc3.a(this) + "[job@" + gc3.a(j()) + ']';
    }
}
