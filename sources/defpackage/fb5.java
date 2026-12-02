package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class fb5 extends View {
    public final ed5 a;

    public fb5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ed5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
