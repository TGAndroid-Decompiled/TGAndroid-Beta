package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class ae8 extends a {
    public final ge8 I1;

    public ae8(ge8 ge8Var, Activity activity) {
        super(activity, null);
        this.I1 = ge8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
