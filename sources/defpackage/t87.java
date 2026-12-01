package defpackage;

import android.view.View;
public final class t87 implements hb9 {
    public final w87 a;

    public t87(w87 w87Var) {
        this.a = w87Var;
    }

    @Override
    public final void c(int i, View view) {
        w87 w87Var = this.a;
        if (w87Var.a == 1 && w87Var.r.f.size() > 1) {
            int e1 = ((a87) w87Var.r.f.get(i)).e1();
            boolean z = w87Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (w87Var.r.g.size() != 1 || !z) {
                c87 c87Var = w87Var.r;
                if (z) {
                    c87Var.g.delete(e1);
                } else {
                    c87Var.g.put(e1, z2);
                }
                if (view instanceof yc2) {
                    ((yc2) view).o3(z2, z2, true);
                }
                w87Var.l(true);
            }
        }
    }
}
