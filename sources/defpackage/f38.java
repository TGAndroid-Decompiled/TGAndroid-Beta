package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class f38 extends TwoStepVerificationActivity {
    public final l34 e0;

    public f38(l34 l34Var) {
        this.e0 = l34Var;
    }

    @Override
    public final void onFragmentDestroy() {
        l34 l34Var = this.e0;
        if ((((lm4) l34Var.c) != null || ((d35) l34Var.d) != null) && !l34Var.b) {
            l34Var.f();
        }
        super.onFragmentDestroy();
    }
}
