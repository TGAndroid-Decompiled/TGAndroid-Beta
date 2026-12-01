package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class la5 extends View {
    public final jc5 a;

    public la5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = jc5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
