package defpackage;

import android.view.View;
public final class oi7 implements co9 {
    public final ri7 a;

    public oi7(ri7 ri7Var) {
        this.a = ri7Var;
    }

    @Override
    public final void e(int i, View view) {
        ri7 ri7Var = this.a;
        if (ri7Var.a == 1 && ri7Var.r.f.size() > 1) {
            int i1 = ((vh7) ri7Var.r.f.get(i)).i1();
            boolean z = ri7Var.r.g.get(i1, false);
            boolean z2 = !z;
            if (ri7Var.r.g.size() != 1 || !z) {
                xh7 xh7Var = ri7Var.r;
                if (z) {
                    xh7Var.g.delete(i1);
                } else {
                    xh7Var.g.put(i1, z2);
                }
                if (view instanceof wf2) {
                    ((wf2) view).B3(z2, z2, true);
                }
                ri7Var.l(true);
            }
        }
    }
}
