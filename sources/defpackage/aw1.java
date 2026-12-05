package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class aw1 extends gta {
    public boolean O0;
    public final bw1 P0;

    public aw1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.P0 = bw1Var;
        this.O0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = pl.M(4.0f) + getTextWidth();
            bw1 bw1Var = this.P0;
            bw1Var.V2 = M;
            NumberTextView numberTextView = bw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
