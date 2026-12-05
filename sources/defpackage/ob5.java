package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class ob5 extends View {
    public final nd5 a;

    public ob5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = nd5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
