package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class j85 extends View {
    public final ha5 a;

    public j85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ha5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
