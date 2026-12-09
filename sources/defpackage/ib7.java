package defpackage;

import android.view.View;
public final class ib7 implements ve9 {
    public final lb7 a;

    public ib7(lb7 lb7Var) {
        this.a = lb7Var;
    }

    @Override
    public final void d(int i, View view) {
        lb7 lb7Var = this.a;
        if (lb7Var.a == 1 && lb7Var.r.f.size() > 1) {
            int f1 = ((pa7) lb7Var.r.f.get(i)).f1();
            boolean z = lb7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (lb7Var.r.g.size() != 1 || !z) {
                ra7 ra7Var = lb7Var.r;
                if (z) {
                    ra7Var.g.delete(f1);
                } else {
                    ra7Var.g.put(f1, z2);
                }
                if (view instanceof vd2) {
                    ((vd2) view).l3(z2, z2, true);
                }
                lb7Var.l(true);
            }
        }
    }
}
