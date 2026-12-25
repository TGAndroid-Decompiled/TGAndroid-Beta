package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ac2 extends o8 {
    public final cc2 p;

    public ac2(cc2 cc2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = cc2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        wx1 wx1Var = this.p.K;
        if (wx1Var != null) {
            wx1Var.E6(false, true, 0.0f);
        }
    }
}
