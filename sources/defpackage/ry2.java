package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ry2 extends o8 {
    public final uy2 p;

    public ry2(uy2 uy2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = uy2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yy2 yy2Var = this.p.a;
        yy2Var.k = null;
        yy2Var.K = false;
        if (yy2Var.R) {
            yy2Var.b();
        }
        View view = yy2Var.h;
        if (view != null) {
            if (view instanceof ibb) {
                ((ibb) view).setScaled(false);
            } else if (view instanceof fbb) {
                ((fbb) view).setScaled(false);
            } else if (view instanceof cz2) {
                ((cz2) view).setScaled(false);
            }
            yy2Var.h = null;
        }
    }
}
