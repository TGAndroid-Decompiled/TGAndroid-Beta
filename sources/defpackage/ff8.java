package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class ff8 extends a {
    public final lf8 I1;

    public ff8(lf8 lf8Var, Activity activity) {
        super(activity, null);
        this.I1 = lf8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
