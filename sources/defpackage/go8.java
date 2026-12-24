package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class go8 extends a {
    public final mo8 L1;

    public go8(mo8 mo8Var, Activity activity) {
        super(activity, null);
        this.L1 = mo8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.L1.b.invalidate();
    }
}
