package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class kc8 extends a {
    public final qc8 I1;

    public kc8(qc8 qc8Var, Activity activity) {
        super(activity, null);
        this.I1 = qc8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
