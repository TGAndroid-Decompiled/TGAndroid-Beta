package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class bg8 extends a {
    public final hg8 I1;

    public bg8(hg8 hg8Var, Activity activity) {
        super(activity, null);
        this.I1 = hg8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
