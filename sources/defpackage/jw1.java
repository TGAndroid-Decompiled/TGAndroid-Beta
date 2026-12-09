package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class jw1 extends qua {
    public boolean O0;
    public final kw1 P0;

    public jw1(kw1 kw1Var, Activity activity) {
        super(activity);
        this.P0 = kw1Var;
        this.O0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            kw1 kw1Var = this.P0;
            kw1Var.V2 = M;
            NumberTextView numberTextView = kw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
