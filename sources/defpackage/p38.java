package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class p38 extends TwoStepVerificationActivity {
    public final h44 e0;

    public p38(h44 h44Var) {
        this.e0 = h44Var;
    }

    @Override
    public final void onFragmentDestroy() {
        h44 h44Var = this.e0;
        if ((((qi4) h44Var.c) != null || ((y35) h44Var.d) != null) && !h44Var.b) {
            h44Var.f();
        }
        super.onFragmentDestroy();
    }
}
