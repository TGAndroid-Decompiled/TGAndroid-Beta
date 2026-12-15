package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class u98 extends TwoStepVerificationActivity {
    public final a64 d0;

    public u98(a64 a64Var) {
        this.d0 = a64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        a64 a64Var = this.d0;
        if ((((il4) a64Var.c) != null || ((z75) a64Var.d) != null) && !a64Var.b) {
            a64Var.f();
        }
        super.onFragmentDestroy();
    }
}
