package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tw2 extends o8 {
    public final ww2 p;

    public tw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ww2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zw2 zw2Var = this.p.a;
        zw2Var.k = null;
        zw2Var.K = false;
        if (zw2Var.R) {
            zw2Var.b();
        }
        View view = zw2Var.h;
        if (view != null) {
            if (view instanceof p5b) {
                ((p5b) view).setScaled(false);
            } else if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof dx2) {
                ((dx2) view).setScaled(false);
            }
            zw2Var.h = null;
        }
    }
}
