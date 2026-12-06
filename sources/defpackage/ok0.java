package defpackage;

import java.lang.ref.WeakReference;
public final class ok0 extends x50 {
    public final WeakReference a;

    public ok0(qk0 qk0Var) {
        this.a = new WeakReference(qk0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((qk0) weakReference.get()).m && ((qk0) weakReference.get()).l) {
            qk0 qk0Var = (qk0) weakReference.get();
            uj0 uj0Var = new uj0(i, charSequence);
            jo7 jo7Var = qk0Var.q;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.q = jo7Var;
            }
            qk0.f(jo7Var, uj0Var);
        }
    }

    @Override
    public final void b(kk0 kk0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((qk0) weakReference.get()).l) {
            int i = -1;
            if (kk0Var.b == -1) {
                lk0 lk0Var = kk0Var.a;
                int c = ((qk0) weakReference.get()).c();
                if ((c & 32767) != 0 && !x0e.b(c)) {
                    i = 2;
                }
                kk0Var = new kk0(lk0Var, i);
            }
            qk0 qk0Var = (qk0) weakReference.get();
            jo7 jo7Var = qk0Var.p;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.p = jo7Var;
            }
            qk0.f(jo7Var, kk0Var);
        }
    }
}
