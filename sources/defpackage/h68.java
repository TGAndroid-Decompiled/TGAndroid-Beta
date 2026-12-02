package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class h68 extends TwoStepVerificationActivity {
    public final f54 e0;

    public h68(f54 f54Var) {
        this.e0 = f54Var;
    }

    @Override
    public final void onFragmentDestroy() {
        f54 f54Var = this.e0;
        if ((((vl4) f54Var.c) != null || ((q55) f54Var.d) != null) && !f54Var.b) {
            f54Var.f();
        }
        super.onFragmentDestroy();
    }
}
