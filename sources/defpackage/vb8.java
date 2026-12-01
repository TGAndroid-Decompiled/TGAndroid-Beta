package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class vb8 extends a {
    public final bc8 I1;

    public vb8(bc8 bc8Var, Activity activity) {
        super(activity, null);
        this.I1 = bc8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
