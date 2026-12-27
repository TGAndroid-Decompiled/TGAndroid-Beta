package defpackage;

import android.view.View;
public final class m64 implements View.OnFocusChangeListener {
    public final j94 a;

    public m64(j94 j94Var) {
        this.a = j94Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = an.H0();
            j94 j94Var = this.a;
            j94Var.a1 = H0;
            q57.e0(j94Var.g1).P(j94Var.a1, false);
        }
    }
}
