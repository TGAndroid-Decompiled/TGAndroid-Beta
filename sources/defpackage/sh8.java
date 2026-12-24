package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class sh8 extends a {
    public final zh8 I1;

    public sh8(zh8 zh8Var, Activity activity) {
        super(activity, null);
        this.I1 = zh8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
