package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ki6 extends o8 {
    public final qi6 p;

    public ki6(qi6 qi6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = qi6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
