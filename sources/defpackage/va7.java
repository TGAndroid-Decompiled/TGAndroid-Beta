package defpackage;

import android.view.View;
public final class va7 implements me9 {
    public final ya7 a;

    public va7(ya7 ya7Var) {
        this.a = ya7Var;
    }

    @Override
    public final void d(int i, View view) {
        ya7 ya7Var = this.a;
        if (ya7Var.a == 1 && ya7Var.r.f.size() > 1) {
            int f1 = ((ca7) ya7Var.r.f.get(i)).f1();
            boolean z = ya7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (ya7Var.r.g.size() != 1 || !z) {
                ea7 ea7Var = ya7Var.r;
                if (z) {
                    ea7Var.g.delete(f1);
                } else {
                    ea7Var.g.put(f1, z2);
                }
                if (view instanceof td2) {
                    ((td2) view).p3(z2, z2, true);
                }
                ya7Var.l(true);
            }
        }
    }
}
