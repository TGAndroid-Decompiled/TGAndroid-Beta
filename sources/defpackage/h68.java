package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class h68 extends TwoStepVerificationActivity {
    public final g54 e0;

    public h68(g54 g54Var) {
        this.e0 = g54Var;
    }

    @Override
    public final void onFragmentDestroy() {
        g54 g54Var = this.e0;
        if ((((vl4) g54Var.c) != null || ((r55) g54Var.d) != null) && !g54Var.b) {
            g54Var.f();
        }
        super.onFragmentDestroy();
    }
}
