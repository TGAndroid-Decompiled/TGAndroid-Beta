package defpackage;

import java.lang.ref.WeakReference;
public final class fm0 extends o70 {
    public final WeakReference a;

    public fm0(hm0 hm0Var) {
        this.a = new WeakReference(hm0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((hm0) weakReference.get()).m && ((hm0) weakReference.get()).l) {
            hm0 hm0Var = (hm0) weakReference.get();
            ll0 ll0Var = new ll0(i, charSequence);
            px7 px7Var = hm0Var.q;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.q = px7Var;
            }
            hm0.f(px7Var, ll0Var);
        }
    }

    @Override
    public final void b(bm0 bm0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((hm0) weakReference.get()).l) {
            int i = -1;
            if (bm0Var.b == -1) {
                cm0 cm0Var = bm0Var.a;
                int c = ((hm0) weakReference.get()).c();
                if ((c & 32767) != 0 && !sge.b(c)) {
                    i = 2;
                }
                bm0Var = new bm0(cm0Var, i);
            }
            hm0 hm0Var = (hm0) weakReference.get();
            px7 px7Var = hm0Var.p;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.p = px7Var;
            }
            hm0.f(px7Var, bm0Var);
        }
    }
}
