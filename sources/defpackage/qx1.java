package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class qx1 extends i5b {
    public boolean R0;
    public final rx1 S0;

    public qx1(rx1 rx1Var, Activity activity) {
        super(activity);
        this.S0 = rx1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = an.M(4.0f) + getTextWidth();
            rx1 rx1Var = this.S0;
            rx1Var.Z2 = M;
            NumberTextView numberTextView = rx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
