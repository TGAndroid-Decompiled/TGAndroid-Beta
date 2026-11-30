package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class j98 extends a {
    public final p98 H1;

    public j98(p98 p98Var, Activity activity) {
        super(activity, null);
        this.H1 = p98Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
