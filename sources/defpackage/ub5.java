package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ub5 extends View {
    public final td5 a;

    public ub5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = td5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
