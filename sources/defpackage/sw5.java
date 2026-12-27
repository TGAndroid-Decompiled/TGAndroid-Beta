package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class sw5 extends ActionBarLayout {
    public final tg0 C1;

    public sw5(Activity activity, tg0 tg0Var) {
        super(activity, false);
        this.C1 = tg0Var;
    }

    @Override
    public final d01 getBottomSheet() {
        return ((d01[]) this.C1.b)[0];
    }
}
