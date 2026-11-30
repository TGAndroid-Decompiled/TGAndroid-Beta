package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class qa8 extends a {
    public final wa8 H1;

    public qa8(wa8 wa8Var, Activity activity) {
        super(activity, null);
        this.H1 = wa8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
