package defpackage;

import android.view.View;
public final class q67 implements z89 {
    public final t67 a;

    public q67(t67 t67Var) {
        this.a = t67Var;
    }

    @Override
    public final void e(int i, View view) {
        t67 t67Var = this.a;
        if (t67Var.a == 1 && t67Var.r.f.size() > 1) {
            int e1 = ((y57) t67Var.r.f.get(i)).e1();
            boolean z = t67Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (t67Var.r.g.size() != 1 || !z) {
                a67 a67Var = t67Var.r;
                if (z) {
                    a67Var.g.delete(e1);
                } else {
                    a67Var.g.put(e1, z2);
                }
                if (view instanceof ec2) {
                    ((ec2) view).o3(z2, z2, true);
                }
                t67Var.l(true);
            }
        }
    }
}
