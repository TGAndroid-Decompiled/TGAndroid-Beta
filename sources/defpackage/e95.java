package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class e95 extends View {
    public final db5 a;

    public e95(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = db5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
