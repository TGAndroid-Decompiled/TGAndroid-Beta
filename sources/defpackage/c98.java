package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class c98 extends TwoStepVerificationActivity {
    public final o54 e0;

    public c98(o54 o54Var) {
        this.e0 = o54Var;
    }

    @Override
    public final void onFragmentDestroy() {
        o54 o54Var = this.e0;
        if ((((ok4) o54Var.c) != null || ((j75) o54Var.d) != null) && !o54Var.b) {
            o54Var.f();
        }
        super.onFragmentDestroy();
    }
}
