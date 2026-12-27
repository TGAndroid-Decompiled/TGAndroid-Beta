package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class qj5 extends View {
    public final pl5 a;

    public qj5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = pl5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
