package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class n95 extends View {
    public final lb5 a;

    public n95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = lb5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
