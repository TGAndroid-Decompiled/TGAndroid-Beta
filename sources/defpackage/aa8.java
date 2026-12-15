package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class aa8 extends TwoStepVerificationActivity {
    public final d64 d0;

    public aa8(d64 d64Var) {
        this.d0 = d64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        d64 d64Var = this.d0;
        if ((((ll4) d64Var.c) != null || ((e85) d64Var.d) != null) && !d64Var.b) {
            d64Var.f();
        }
        super.onFragmentDestroy();
    }
}
