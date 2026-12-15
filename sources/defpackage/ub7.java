package defpackage;

import android.view.View;
public final class ub7 implements sf9 {
    public final xb7 a;

    public ub7(xb7 xb7Var) {
        this.a = xb7Var;
    }

    @Override
    public final void c(int i, View view) {
        xb7 xb7Var = this.a;
        if (xb7Var.a == 1 && xb7Var.r.f.size() > 1) {
            int f1 = ((bb7) xb7Var.r.f.get(i)).f1();
            boolean z = xb7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (xb7Var.r.g.size() != 1 || !z) {
                db7 db7Var = xb7Var.r;
                if (z) {
                    db7Var.g.delete(f1);
                } else {
                    db7Var.g.put(f1, z2);
                }
                if (view instanceof yd2) {
                    ((yd2) view).q3(z2, z2, true);
                }
                xb7Var.l(true);
            }
        }
    }
}
