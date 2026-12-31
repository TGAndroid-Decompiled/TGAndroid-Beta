package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class d78 extends TwoStepVerificationActivity {
    public final k44 g0;

    public d78(k44 k44Var) {
        this.g0 = k44Var;
    }

    @Override
    public final void onFragmentDestroy() {
        k44 k44Var = this.g0;
        if ((((u65) k44Var.d) != null || ((x65) k44Var.e) != null) && !k44Var.c) {
            k44Var.f();
        }
        super.onFragmentDestroy();
    }
}
