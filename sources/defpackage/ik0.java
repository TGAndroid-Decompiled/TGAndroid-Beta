package defpackage;

import java.lang.ref.WeakReference;
public final class ik0 extends r50 {
    public final WeakReference a;

    public ik0(kk0 kk0Var) {
        this.a = new WeakReference(kk0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((kk0) weakReference.get()).m && ((kk0) weakReference.get()).l) {
            kk0 kk0Var = (kk0) weakReference.get();
            oj0 oj0Var = new oj0(i, charSequence);
            sn7 sn7Var = kk0Var.q;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var.q = sn7Var;
            }
            kk0.f(sn7Var, oj0Var);
        }
    }

    @Override
    public final void b(ek0 ek0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((kk0) weakReference.get()).l) {
            int i = -1;
            if (ek0Var.b == -1) {
                fk0 fk0Var = ek0Var.a;
                int c = ((kk0) weakReference.get()).c();
                if ((c & 32767) != 0 && !ezd.b(c)) {
                    i = 2;
                }
                ek0Var = new ek0(fk0Var, i);
            }
            kk0 kk0Var = (kk0) weakReference.get();
            sn7 sn7Var = kk0Var.p;
            if (sn7Var == null) {
                sn7Var = new sn7();
                kk0Var.p = sn7Var;
            }
            kk0.f(sn7Var, ek0Var);
        }
    }
}
