package defpackage;

import android.view.View;
public final class ob7 implements ye9 {
    public final qb7 a;

    public ob7(qb7 qb7Var) {
        this.a = qb7Var;
    }

    @Override
    public final void f(int i, View view) {
        qb7 qb7Var = this.a;
        if (qb7Var.a == 1 && qb7Var.r.f.size() > 1) {
            int j1 = ((xa7) qb7Var.r.f.get(i)).j1();
            boolean z = qb7Var.r.g.get(j1, false);
            boolean z2 = !z;
            if (qb7Var.r.g.size() != 1 || !z) {
                za7 za7Var = qb7Var.r;
                if (z) {
                    za7Var.g.delete(j1);
                } else {
                    za7Var.g.put(j1, z2);
                }
                if (view instanceof od2) {
                    ((od2) view).B3(z2, z2, true);
                }
                qb7Var.l(true);
            }
        }
    }
}
