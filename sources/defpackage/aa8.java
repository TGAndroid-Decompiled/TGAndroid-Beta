package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class aa8 extends TwoStepVerificationActivity {
    public final h64 g0;

    public aa8(h64 h64Var) {
        this.g0 = h64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        h64 h64Var = this.g0;
        if ((((r45) h64Var.d) != null || ((q95) h64Var.e) != null) && !h64Var.c) {
            h64Var.f();
        }
        super.onFragmentDestroy();
    }
}
