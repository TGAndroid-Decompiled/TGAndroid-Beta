package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class eb5 extends View {
    public final dd5 a;

    public eb5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = dd5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
