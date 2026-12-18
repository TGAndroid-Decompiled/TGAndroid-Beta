package defpackage;

import java.lang.ref.WeakReference;
public final class fl0 extends o60 {
    public final WeakReference a;

    public fl0(hl0 hl0Var) {
        this.a = new WeakReference(hl0Var);
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && !((hl0) weakReference.get()).m && ((hl0) weakReference.get()).l) {
            hl0 hl0Var = (hl0) weakReference.get();
            lk0 lk0Var = new lk0(i, charSequence);
            ew7 ew7Var = hl0Var.q;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.q = ew7Var;
            }
            hl0.f(ew7Var, lk0Var);
        }
    }

    @Override
    public final void b(bl0 bl0Var) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null && ((hl0) weakReference.get()).l) {
            int i = -1;
            if (bl0Var.b == -1) {
                cl0 cl0Var = bl0Var.a;
                int c = ((hl0) weakReference.get()).c();
                if ((c & 32767) != 0 && !bee.b(c)) {
                    i = 2;
                }
                bl0Var = new bl0(cl0Var, i);
            }
            hl0 hl0Var = (hl0) weakReference.get();
            ew7 ew7Var = hl0Var.p;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.p = ew7Var;
            }
            hl0.f(ew7Var, bl0Var);
        }
    }
}
