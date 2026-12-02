package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class lc8 extends a {
    public final rc8 I1;

    public lc8(rc8 rc8Var, Activity activity) {
        super(activity, null);
        this.I1 = rc8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
