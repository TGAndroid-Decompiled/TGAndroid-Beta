package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class ub8 extends a {
    public final ac8 I1;

    public ub8(ac8 ac8Var, Activity activity) {
        super(activity, null);
        this.I1 = ac8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
