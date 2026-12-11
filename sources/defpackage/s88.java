package defpackage;

import org.telegram.ui.TwoStepVerificationActivity;
public final class s88 extends TwoStepVerificationActivity {
    public final m54 d0;

    public s88(m54 m54Var) {
        this.d0 = m54Var;
    }

    @Override
    public final void onFragmentDestroy() {
        m54 m54Var = this.d0;
        if ((((wk4) m54Var.c) != null || ((j75) m54Var.d) != null) && !m54Var.b) {
            m54Var.f();
        }
        super.onFragmentDestroy();
    }
}
