package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class bv1 extends xpa {
    public boolean N0;
    public final cv1 O0;

    public bv1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.O0 = cv1Var;
        this.N0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = hl.M(4.0f) + getTextWidth();
            cv1 cv1Var = this.O0;
            cv1Var.V2 = M;
            NumberTextView numberTextView = cv1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
