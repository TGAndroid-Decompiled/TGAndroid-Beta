package defpackage;

import java.lang.ref.WeakReference;
public final class vj0 extends e50 {
    public final WeakReference a;

    public vj0(xj0 xj0Var) {
        this.a = new WeakReference(xj0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((xj0) weakReference.get()).m && ((xj0) weakReference.get()).l) {
            xj0 xj0Var = (xj0) weakReference.get();
            bj0 bj0Var = new bj0(i, charSequence);
            cn7 cn7Var = xj0Var.q;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.q = cn7Var;
            }
            xj0.f(cn7Var, bj0Var);
        }
    }

    @Override
    public final void b(rj0 rj0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((xj0) weakReference.get()).l) {
            int i = -1;
            if (rj0Var.b == -1) {
                sj0 sj0Var = rj0Var.a;
                int c = ((xj0) weakReference.get()).c();
                if ((c & 32767) != 0 && !dyd.b(c)) {
                    i = 2;
                }
                rj0Var = new rj0(sj0Var, i);
            }
            xj0 xj0Var = (xj0) weakReference.get();
            cn7 cn7Var = xj0Var.p;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.p = cn7Var;
            }
            xj0.f(cn7Var, rj0Var);
        }
    }
}
