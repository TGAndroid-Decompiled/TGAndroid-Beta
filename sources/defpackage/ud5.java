package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ud5 extends View {
    public final sf5 a;

    public ud5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = sf5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
