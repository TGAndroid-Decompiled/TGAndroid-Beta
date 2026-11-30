package defpackage;

import java.lang.ref.WeakReference;
public final class kj0 extends u40 {
    public final WeakReference a;

    public kj0(mj0 mj0Var) {
        this.a = new WeakReference(mj0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((mj0) weakReference.get()).m && ((mj0) weakReference.get()).l) {
            mj0 mj0Var = (mj0) weakReference.get();
            qi0 qi0Var = new qi0(i, charSequence);
            cm7 cm7Var = mj0Var.q;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.q = cm7Var;
            }
            mj0.f(cm7Var, qi0Var);
        }
    }

    @Override
    public final void b(gj0 gj0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((mj0) weakReference.get()).l) {
            int i = -1;
            if (gj0Var.b == -1) {
                hj0 hj0Var = gj0Var.a;
                int c = ((mj0) weakReference.get()).c();
                if ((c & 32767) != 0 && !axd.b(c)) {
                    i = 2;
                }
                gj0Var = new gj0(hj0Var, i);
            }
            mj0 mj0Var = (mj0) weakReference.get();
            cm7 cm7Var = mj0Var.p;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.p = cm7Var;
            }
            mj0.f(cm7Var, gj0Var);
        }
    }
}
