package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class rb8 extends a {
    public final xb8 I1;

    public rb8(xb8 xb8Var, Activity activity) {
        super(activity, null);
        this.I1 = xb8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
