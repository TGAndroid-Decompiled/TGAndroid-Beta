package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class gw1 extends kua {
    public boolean O0;
    public final hw1 P0;

    public gw1(hw1 hw1Var, Activity activity) {
        super(activity);
        this.P0 = hw1Var;
        this.O0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = am.M(4.0f) + getTextWidth();
            hw1 hw1Var = this.P0;
            hw1Var.V2 = M;
            NumberTextView numberTextView = hw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
