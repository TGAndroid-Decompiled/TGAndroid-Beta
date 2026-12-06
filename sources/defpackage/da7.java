package defpackage;

import android.view.View;
public final class da7 implements qd9 {
    public final ga7 a;

    public da7(ga7 ga7Var) {
        this.a = ga7Var;
    }

    @Override
    public final void d(int i, View view) {
        ga7 ga7Var = this.a;
        if (ga7Var.a == 1 && ga7Var.r.f.size() > 1) {
            int f1 = ((k97) ga7Var.r.f.get(i)).f1();
            boolean z = ga7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (ga7Var.r.g.size() != 1 || !z) {
                m97 m97Var = ga7Var.r;
                if (z) {
                    m97Var.g.delete(f1);
                } else {
                    m97Var.g.put(f1, z2);
                }
                if (view instanceof qd2) {
                    ((qd2) view).l3(z2, z2, true);
                }
                ga7Var.l(true);
            }
        }
    }
}
