package defpackage;

import android.view.View;
public final class s87 implements ib9 {
    public final v87 a;

    public s87(v87 v87Var) {
        this.a = v87Var;
    }

    @Override
    public final void c(int i, View view) {
        v87 v87Var = this.a;
        if (v87Var.a == 1 && v87Var.r.f.size() > 1) {
            int e1 = ((z77) v87Var.r.f.get(i)).e1();
            boolean z = v87Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (v87Var.r.g.size() != 1 || !z) {
                b87 b87Var = v87Var.r;
                if (z) {
                    b87Var.g.delete(e1);
                } else {
                    b87Var.g.put(e1, z2);
                }
                if (view instanceof yc2) {
                    ((yc2) view).o3(z2, z2, true);
                }
                v87Var.l(true);
            }
        }
    }
}
