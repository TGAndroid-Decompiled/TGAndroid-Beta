package defpackage;

import android.view.View;
public final class tb7 implements rf9 {
    public final wb7 a;

    public tb7(wb7 wb7Var) {
        this.a = wb7Var;
    }

    @Override
    public final void c(int i, View view) {
        wb7 wb7Var = this.a;
        if (wb7Var.a == 1 && wb7Var.r.f.size() > 1) {
            int f1 = ((ab7) wb7Var.r.f.get(i)).f1();
            boolean z = wb7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (wb7Var.r.g.size() != 1 || !z) {
                cb7 cb7Var = wb7Var.r;
                if (z) {
                    cb7Var.g.delete(f1);
                } else {
                    cb7Var.g.put(f1, z2);
                }
                if (view instanceof yd2) {
                    ((yd2) view).q3(z2, z2, true);
                }
                wb7Var.l(true);
            }
        }
    }
}
