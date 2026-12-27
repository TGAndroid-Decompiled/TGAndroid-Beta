package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class a13 extends o8 {
    public final d13 p;

    public a13(d13 d13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = d13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        h13 h13Var = this.p.a;
        h13Var.k = null;
        h13Var.K = false;
        if (h13Var.R) {
            h13Var.b();
        }
        View view = h13Var.h;
        if (view != null) {
            if (view instanceof fmb) {
                ((fmb) view).setScaled(false);
            } else if (view instanceof cmb) {
                ((cmb) view).setScaled(false);
            } else if (view instanceof l13) {
                ((l13) view).setScaled(false);
            }
            h13Var.h = null;
        }
    }
}
