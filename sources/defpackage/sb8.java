package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class sb8 extends TwoStepVerificationActivity {
    public final i64 g0;

    public sb8(i64 i64Var) {
        this.g0 = i64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        i64 i64Var = this.g0;
        if ((((s45) i64Var.d) != null || ((r95) i64Var.e) != null) && !i64Var.c) {
            i64Var.f();
        }
        super.onFragmentDestroy();
    }
}
