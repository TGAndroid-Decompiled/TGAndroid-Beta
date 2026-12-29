package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class fr5 extends ActionBarLayout {
    public final ag0 C1;

    public fr5(Activity activity, ag0 ag0Var) {
        super(activity, false);
        this.C1 = ag0Var;
    }

    @Override
    public final dz0 getBottomSheet() {
        return ((dz0[]) this.C1.b)[0];
    }
}
