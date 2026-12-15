package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class cg8 extends a {
    public final ig8 I1;

    public cg8(ig8 ig8Var, Activity activity) {
        super(activity, null);
        this.I1 = ig8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
