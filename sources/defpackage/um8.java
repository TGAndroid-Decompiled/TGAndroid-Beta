package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class um8 extends a {
    public final an8 L1;

    public um8(an8 an8Var, Activity activity) {
        super(activity, null);
        this.L1 = an8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
