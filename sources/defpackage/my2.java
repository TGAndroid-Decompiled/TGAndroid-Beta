package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class my2 extends o8 {
    public final py2 p;

    public my2(py2 py2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = py2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ty2 ty2Var = this.p.a;
        ty2Var.k = null;
        ty2Var.K = false;
        if (ty2Var.R) {
            ty2Var.b();
        }
        View view = ty2Var.h;
        if (view != null) {
            if (view instanceof nab) {
                ((nab) view).setScaled(false);
            } else if (view instanceof kab) {
                ((kab) view).setScaled(false);
            } else if (view instanceof xy2) {
                ((xy2) view).setScaled(false);
            }
            ty2Var.h = null;
        }
    }
}
