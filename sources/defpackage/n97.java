package defpackage;

import android.view.View;
public final class n97 implements ac9 {
    public final q97 a;

    public n97(q97 q97Var) {
        this.a = q97Var;
    }

    @Override
    public final void c(int i, View view) {
        q97 q97Var = this.a;
        if (q97Var.a == 1 && q97Var.r.f.size() > 1) {
            int f1 = ((u87) q97Var.r.f.get(i)).f1();
            boolean z = q97Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (q97Var.r.g.size() != 1 || !z) {
                w87 w87Var = q97Var.r;
                if (z) {
                    w87Var.g.delete(f1);
                } else {
                    w87Var.g.put(f1, z2);
                }
                if (view instanceof md2) {
                    ((md2) view).o3(z2, z2, true);
                }
                q97Var.l(true);
            }
        }
    }
}
