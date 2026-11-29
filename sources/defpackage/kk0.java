package defpackage;

import java.lang.ref.WeakReference;
public final class kk0 extends u50 {
    public final WeakReference a;

    public kk0(mk0 mk0Var) {
        this.a = new WeakReference(mk0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((mk0) weakReference.get()).m && ((mk0) weakReference.get()).l) {
            mk0 mk0Var = (mk0) weakReference.get();
            qj0 qj0Var = new qj0(i, charSequence);
            vl7 vl7Var = mk0Var.q;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var.q = vl7Var;
            }
            mk0.f(vl7Var, qj0Var);
        }
    }

    @Override
    public final void b(gk0 gk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((mk0) weakReference.get()).l) {
            int i = -1;
            if (gk0Var.b == -1) {
                hk0 hk0Var = gk0Var.a;
                int c = ((mk0) weakReference.get()).c();
                if ((c & 32767) != 0 && !xud.b(c)) {
                    i = 2;
                }
                gk0Var = new gk0(hk0Var, i);
            }
            mk0 mk0Var = (mk0) weakReference.get();
            vl7 vl7Var = mk0Var.p;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var.p = vl7Var;
            }
            mk0.f(vl7Var, gk0Var);
        }
    }
}
