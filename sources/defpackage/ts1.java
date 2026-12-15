package defpackage;

import android.content.Context;
public final class ts1 extends ag2 {
    public final gw1 f;

    public ts1(gw1 gw1Var, Context context) {
        super(context);
        this.f = gw1Var;
    }

    @Override
    public final void a(boolean z) {
        gw1 gw1Var = this.f;
        gw1Var.E5();
        gw1Var.C5();
        gw1Var.F5();
        gw1Var.G5();
        nt1 nt1Var = gw1Var.Yb;
        if (nt1Var != null) {
            nt1Var.setTranslationY(gw1Var.V9 + getCurrentHeight());
        }
        if (z) {
            gw1Var.fa = true;
            gw1Var.Qc();
            return;
        }
        gw1Var.K7();
    }
}
