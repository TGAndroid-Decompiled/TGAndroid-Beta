package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class kj6 extends o8 {
    public final qj6 p;

    public kj6(qj6 qj6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = qj6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
