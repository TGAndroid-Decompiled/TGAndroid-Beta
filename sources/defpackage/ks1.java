package defpackage;

import android.content.Context;
public final class ks1 extends jf2 {
    public final bw1 f;

    public ks1(bw1 bw1Var, Context context) {
        super(context);
        this.f = bw1Var;
    }

    @Override
    public final void a(boolean z) {
        bw1 bw1Var = this.f;
        bw1Var.F5();
        bw1Var.D5();
        bw1Var.G5();
        bw1Var.H5();
        ht1 ht1Var = bw1Var.Qb;
        if (ht1Var != null) {
            ht1Var.setTranslationY(bw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            bw1Var.ca = true;
            bw1Var.Rc();
            return;
        }
        bw1Var.N7();
    }
}
