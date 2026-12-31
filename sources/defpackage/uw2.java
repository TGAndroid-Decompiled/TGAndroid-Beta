package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class uw2 extends o8 {
    public final ww2 p;

    public uw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
    }
}
