package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class nv1 extends era {
    public boolean N0;
    public final ov1 O0;

    public nv1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.O0 = ov1Var;
        this.N0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = gl.M(4.0f) + getTextWidth();
            ov1 ov1Var = this.O0;
            ov1Var.V2 = M;
            NumberTextView numberTextView = ov1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
