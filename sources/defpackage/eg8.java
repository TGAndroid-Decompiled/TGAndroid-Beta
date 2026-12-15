package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class eg8 extends a {
    public final kg8 I1;

    public eg8(kg8 kg8Var, Activity activity) {
        super(activity, null);
        this.I1 = kg8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
