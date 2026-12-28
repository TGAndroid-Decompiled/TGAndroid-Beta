package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class gy2 extends m8 {
    public final jy2 p;

    public gy2(jy2 jy2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = jy2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        my2 my2Var = this.p.a;
        my2Var.k = null;
        my2Var.K = false;
        if (my2Var.R) {
            my2Var.b();
        }
        View view = my2Var.h;
        if (view != null) {
            if (view instanceof xab) {
                ((xab) view).setScaled(false);
            } else if (view instanceof uab) {
                ((uab) view).setScaled(false);
            } else if (view instanceof qy2) {
                ((qy2) view).setScaled(false);
            }
            my2Var.h = null;
        }
    }
}
