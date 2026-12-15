package defpackage;

import android.view.View;
public final class pb7 implements of9 {
    public final sb7 a;

    public pb7(sb7 sb7Var) {
        this.a = sb7Var;
    }

    @Override
    public final void c(int i, View view) {
        sb7 sb7Var = this.a;
        if (sb7Var.a == 1 && sb7Var.r.f.size() > 1) {
            int f1 = ((xa7) sb7Var.r.f.get(i)).f1();
            boolean z = sb7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (sb7Var.r.g.size() != 1 || !z) {
                za7 za7Var = sb7Var.r;
                if (z) {
                    za7Var.g.delete(f1);
                } else {
                    za7Var.g.put(f1, z2);
                }
                if (view instanceof yd2) {
                    ((yd2) view).p3(z2, z2, true);
                }
                sb7Var.l(true);
            }
        }
    }
}
