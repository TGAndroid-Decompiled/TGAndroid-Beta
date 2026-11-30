package defpackage;

import android.view.View;
public final class s77 implements fa9 {
    public final v77 a;

    public s77(v77 v77Var) {
        this.a = v77Var;
    }

    @Override
    public final void d(int i, View view) {
        v77 v77Var = this.a;
        if (v77Var.a == 1 && v77Var.r.f.size() > 1) {
            int e1 = ((a77) v77Var.r.f.get(i)).e1();
            boolean z = v77Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (v77Var.r.g.size() != 1 || !z) {
                c77 c77Var = v77Var.r;
                if (z) {
                    c77Var.g.delete(e1);
                } else {
                    c77Var.g.put(e1, z2);
                }
                if (view instanceof fc2) {
                    ((fc2) view).o3(z2, z2, true);
                }
                v77Var.l(true);
            }
        }
    }
}
