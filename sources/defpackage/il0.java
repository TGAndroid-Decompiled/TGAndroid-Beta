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
            hq7 hq7Var = kl0Var.q;
            if (hq7Var == null) {
                hq7Var = new hq7();
                kl0Var.q = hq7Var;
            }
            kl0.f(hq7Var, ok0Var);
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
                if ((c & 32767) != 0 && !rqg.b(c)) {
                    i = 2;
                }
                el0Var = new el0(fl0Var, i);
            }
            kl0 kl0Var = (kl0) weakReference.get();
            hq7 hq7Var = kl0Var.p;
            if (hq7Var == null) {
                hq7Var = new hq7();
                kl0Var.p = hq7Var;
            }
            kl0.f(hq7Var, el0Var);
        }
    }
}
