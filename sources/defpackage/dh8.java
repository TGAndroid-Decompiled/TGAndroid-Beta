package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class dh8 extends TwoStepVerificationActivity {
    public final ba4 g0;

    public dh8(ba4 ba4Var) {
        this.g0 = ba4Var;
    }

    @Override
    public final void onFragmentDestroy() {
        ba4 ba4Var = this.g0;
        if ((((w85) ba4Var.d) != null || ((xd5) ba4Var.e) != null) && !ba4Var.c) {
            ba4Var.f();
        }
        super.onFragmentDestroy();
    }
}
