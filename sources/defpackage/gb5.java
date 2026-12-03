package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class gb5 extends View {
    public final fd5 a;

    public gb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = fd5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
