package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class vu1 extends kpa {
    public boolean R0;
    public final wu1 S0;

    public vu1(wu1 wu1Var, Activity activity) {
        super(activity);
        this.S0 = wu1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = pm.M(4.0f) + getTextWidth();
            wu1 wu1Var = this.S0;
            wu1Var.Z2 = M;
            NumberTextView numberTextView = wu1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
