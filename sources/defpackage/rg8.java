package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class rg8 extends TwoStepVerificationActivity {
    public final w84 g0;

    public rg8(w84 w84Var) {
        this.g0 = w84Var;
    }

    @Override
    public final void onFragmentDestroy() {
        w84 w84Var = this.g0;
        if ((((cp4) w84Var.d) != null || ((sc5) w84Var.e) != null) && !w84Var.c) {
            w84Var.f();
        }
        super.onFragmentDestroy();
    }
}
