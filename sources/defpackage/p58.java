package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class p58 extends TwoStepVerificationActivity {
    public final l44 e0;

    public p58(l44 l44Var) {
        this.e0 = l44Var;
    }

    @Override
    public final void onFragmentDestroy() {
        l44 l44Var = this.e0;
        if ((((ql4) l44Var.c) != null || ((w45) l44Var.d) != null) && !l44Var.b) {
            l44Var.f();
        }
        super.onFragmentDestroy();
    }
}
