package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class uv5 extends ActionBarLayout {
    public final l0 C1;

    public uv5(Activity activity, l0 l0Var) {
        super(activity, false);
        this.C1 = l0Var;
    }

    @Override
    public final jz0 getBottomSheet() {
        return ((jz0[]) this.C1.b)[0];
    }
}
