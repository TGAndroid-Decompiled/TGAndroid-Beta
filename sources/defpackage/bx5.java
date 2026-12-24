package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class bx5 extends ActionBarLayout {
    public final wg0 C1;

    public bx5(Activity activity, wg0 wg0Var) {
        super(activity, false);
        this.C1 = wg0Var;
    }

    @Override
    public final i01 getBottomSheet() {
        return ((i01[]) this.C1.b)[0];
    }
}
