package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class td8 extends a {
    public final zd8 I1;

    public td8(zd8 zd8Var, Activity activity) {
        super(activity, null);
        this.I1 = zd8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
