package defpackage;

import java.lang.ref.WeakReference;
public final class uk0 extends d60 {
    public final WeakReference a;

    public uk0(wk0 wk0Var) {
        this.a = new WeakReference(wk0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((wk0) weakReference.get()).m && ((wk0) weakReference.get()).l) {
            wk0 wk0Var = (wk0) weakReference.get();
            ak0 ak0Var = new ak0(i, charSequence);
            fq7 fq7Var = wk0Var.q;
            if (fq7Var == null) {
                fq7Var = new fq7();
                wk0Var.q = fq7Var;
            }
            wk0.f(fq7Var, ak0Var);
        }
    }

    @Override
    public final void b(qk0 qk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((wk0) weakReference.get()).l) {
            int i = -1;
            if (qk0Var.b == -1) {
                rk0 rk0Var = qk0Var.a;
                int c = ((wk0) weakReference.get()).c();
                if ((c & 32767) != 0 && !p3e.b(c)) {
                    i = 2;
                }
                qk0Var = new qk0(rk0Var, i);
            }
            wk0 wk0Var = (wk0) weakReference.get();
            fq7 fq7Var = wk0Var.p;
            if (fq7Var == null) {
                fq7Var = new fq7();
                wk0Var.p = fq7Var;
            }
            wk0.f(fq7Var, qk0Var);
        }
    }
}
