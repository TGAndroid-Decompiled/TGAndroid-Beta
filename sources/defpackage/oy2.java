package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class oy2 extends o8 {
    public final ry2 p;

    public oy2(ry2 ry2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ry2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vy2 vy2Var = this.p.a;
        vy2Var.k = null;
        vy2Var.K = false;
        if (vy2Var.R) {
            vy2Var.b();
        }
        View view = vy2Var.h;
        if (view != null) {
            if (view instanceof ebb) {
                ((ebb) view).setScaled(false);
            } else if (view instanceof bbb) {
                ((bbb) view).setScaled(false);
            } else if (view instanceof zy2) {
                ((zy2) view).setScaled(false);
            }
            vy2Var.h = null;
        }
    }
}
