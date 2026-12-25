package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class gn8 extends a {
    public final mn8 L1;

    public gn8(mn8 mn8Var, Activity activity) {
        super(activity, null);
        this.L1 = mn8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
