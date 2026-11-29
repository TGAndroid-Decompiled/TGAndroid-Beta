package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class km5 extends ActionBarLayout {
    public final zg0 z1;

    public km5(Activity activity, zg0 zg0Var) {
        super(activity, false);
        this.z1 = zg0Var;
    }

    @Override
    public final my0 getBottomSheet() {
        return ((my0[]) this.z1.b)[0];
    }
}
