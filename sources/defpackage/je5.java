package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class je5 extends View {
    public final jg5 a;

    public je5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = jg5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
