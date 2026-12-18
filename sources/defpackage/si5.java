package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class si5 extends View {
    public final rk5 a;

    public si5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = rk5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
