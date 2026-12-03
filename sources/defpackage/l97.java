package defpackage;

import android.view.View;
public final class l97 implements zb9 {
    public final o97 a;

    public l97(o97 o97Var) {
        this.a = o97Var;
    }

    @Override
    public final void c(int i, View view) {
        o97 o97Var = this.a;
        if (o97Var.a == 1 && o97Var.r.f.size() > 1) {
            int e1 = ((s87) o97Var.r.f.get(i)).e1();
            boolean z = o97Var.r.g.get(e1, false);
            boolean z2 = !z;
            if (o97Var.r.g.size() != 1 || !z) {
                u87 u87Var = o97Var.r;
                if (z) {
                    u87Var.g.delete(e1);
                } else {
                    u87Var.g.put(e1, z2);
                }
                if (view instanceof ld2) {
                    ((ld2) view).o3(z2, z2, true);
                }
                o97Var.l(true);
            }
        }
    }
}
