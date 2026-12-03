package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class bw1 extends ura {
    public boolean N0;
    public final cw1 O0;

    public bw1(cw1 cw1Var, Activity activity) {
        super(activity);
        this.O0 = cw1Var;
        this.N0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = pl.M(4.0f) + getTextWidth();
            cw1 cw1Var = this.O0;
            cw1Var.V2 = M;
            NumberTextView numberTextView = cw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
