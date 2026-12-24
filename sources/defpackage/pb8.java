package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class pb8 extends TwoStepVerificationActivity {
    public final b64 d0;

    public pb8(b64 b64Var) {
        this.d0 = b64Var;
    }

    @Override
    public final void onFragmentDestroy() {
        b64 b64Var = this.d0;
        if ((((mn4) b64Var.c) != null || ((m85) b64Var.d) != null) && !b64Var.b) {
            b64Var.f();
        }
        super.onFragmentDestroy();
    }
}
