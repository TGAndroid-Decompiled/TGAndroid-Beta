package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class co8 extends a {
    public final io8 L1;

    public co8(io8 io8Var, Activity activity) {
        super(activity, null);
        this.L1 = io8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
