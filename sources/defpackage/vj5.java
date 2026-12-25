package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class vj5 extends View {
    public final ul5 a;

    public vj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = ul5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
