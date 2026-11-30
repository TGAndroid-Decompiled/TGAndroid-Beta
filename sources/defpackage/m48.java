package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class m48 extends TwoStepVerificationActivity {
    public final o34 e0;

    public m48(o34 o34Var) {
        this.e0 = o34Var;
    }

    @Override
    public final void onFragmentDestroy() {
        o34 o34Var = this.e0;
        if ((((qm4) o34Var.c) != null || ((y35) o34Var.d) != null) && !o34Var.b) {
            o34Var.f();
        }
        super.onFragmentDestroy();
    }
}
