package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class di8 extends TwoStepVerificationActivity {
    public final da4 g0;

    public di8(da4 da4Var) {
        this.g0 = da4Var;
    }

    @Override
    public final void onFragmentDestroy() {
        da4 da4Var = this.g0;
        if ((((rb5) da4Var.d) != null || ((be5) da4Var.e) != null) && !da4Var.c) {
            da4Var.f();
        }
        super.onFragmentDestroy();
    }
}
