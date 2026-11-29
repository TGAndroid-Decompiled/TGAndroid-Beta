package defpackage;

import android.view.View;
public final class k77 implements i99 {
    public final n77 a;

    public k77(n77 n77Var) {
        this.a = n77Var;
    }

    @Override
    public final void d(int i, View view) {
        n77 n77Var = this.a;
        if (n77Var.a == 1 && n77Var.r.f.size() > 1) {
            int e1 = ((s67) n77Var.r.f.get(i)).e1();
            boolean z = n77Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (n77Var.r.g.size() != 1 || !z) {
                u67 u67Var = n77Var.r;
                if (z) {
                    u67Var.g.delete(e1);
                } else {
                    u67Var.g.put(e1, z2);
                }
                if (view instanceof bd2) {
                    ((bd2) view).o3(z2, z2, true);
                }
                n77Var.l(true);
            }
        }
    }
}
