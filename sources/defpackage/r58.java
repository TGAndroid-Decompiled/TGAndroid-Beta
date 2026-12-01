package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class r58 extends TwoStepVerificationActivity {
    public final k44 e0;

    public r58(k44 k44Var) {
        this.e0 = k44Var;
    }

    @Override
    public final void onFragmentDestroy() {
        k44 k44Var = this.e0;
        if ((((lj4) k44Var.c) != null || ((v45) k44Var.d) != null) && !k44Var.b) {
            k44Var.f();
        }
        super.onFragmentDestroy();
    }
}
