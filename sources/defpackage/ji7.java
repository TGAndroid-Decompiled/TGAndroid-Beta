package defpackage;

import android.view.View;
public final class ji7 implements in9 {
    public final mi7 a;

    public ji7(mi7 mi7Var) {
        this.a = mi7Var;
    }

    @Override
    public final void d(int i, View view) {
        mi7 mi7Var = this.a;
        if (mi7Var.a == 1 && mi7Var.r.f.size() > 1) {
            int i1 = ((qh7) mi7Var.r.f.get(i)).i1();
            boolean z = mi7Var.r.g.get(i1, false);
            boolean z2 = !z;
            if (mi7Var.r.g.size() != 1 || !z) {
                sh7 sh7Var = mi7Var.r;
                if (z) {
                    sh7Var.g.delete(i1);
                } else {
                    sh7Var.g.put(i1, z2);
                }
                if (view instanceof dg2) {
                    ((dg2) view).A3(z2, z2, true);
                }
                mi7Var.l(true);
            }
        }
    }
}
