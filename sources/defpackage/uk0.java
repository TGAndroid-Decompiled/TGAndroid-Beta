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
            dq7 dq7Var = wk0Var.q;
            if (dq7Var == null) {
                dq7Var = new dq7();
                wk0Var.q = dq7Var;
            }
            wk0.f(dq7Var, ak0Var);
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
                if ((c & 32767) != 0 && !n3e.b(c)) {
                    i = 2;
                }
                qk0Var = new qk0(rk0Var, i);
            }
            wk0 wk0Var = (wk0) weakReference.get();
            dq7 dq7Var = wk0Var.p;
            if (dq7Var == null) {
                dq7Var = new dq7();
                wk0Var.p = dq7Var;
            }
            wk0.f(dq7Var, qk0Var);
        }
    }
}
