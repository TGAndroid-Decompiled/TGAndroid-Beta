package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class u98 extends a {
    public final aa8 H1;

    public u98(aa8 aa8Var, Activity activity) {
        super(activity, null);
        this.H1 = aa8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.H1.b.invalidate();
    }
}
