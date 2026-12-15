package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class fw1 extends vva {
    public boolean O0;
    public final gw1 P0;

    public fw1(gw1 gw1Var, Activity activity) {
        super(activity);
        this.P0 = gw1Var;
        this.O0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            gw1 gw1Var = this.P0;
            gw1Var.V2 = M;
            NumberTextView numberTextView = gw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
