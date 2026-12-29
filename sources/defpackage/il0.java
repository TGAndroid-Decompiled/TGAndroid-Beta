package defpackage;

import java.lang.ref.WeakReference;
public final class il0 extends w60 {
    public final WeakReference a;

    public il0(kl0 kl0Var) {
        this.a = new WeakReference(kl0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((kl0) weakReference.get()).m && ((kl0) weakReference.get()).l) {
            kl0 kl0Var = (kl0) weakReference.get();
            ok0 ok0Var = new ok0(i, charSequence);
            mr7 mr7Var = kl0Var.q;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.q = mr7Var;
            }
            kl0.f(mr7Var, ok0Var);
        }
    }

    @Override
    public final void b(el0 el0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((kl0) weakReference.get()).l) {
            int i = -1;
            if (el0Var.b == -1) {
                fl0 fl0Var = el0Var.a;
                int c = ((kl0) weakReference.get()).c();
                if ((c & 32767) != 0 && !lug.b(c)) {
                    i = 2;
                }
                el0Var = new el0(fl0Var, i);
            }
            kl0 kl0Var = (kl0) weakReference.get();
            mr7 mr7Var = kl0Var.p;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.p = mr7Var;
            }
            kl0.f(mr7Var, el0Var);
        }
    }
}
