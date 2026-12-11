package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ji6 extends o8 {
    public final pi6 p;

    public ji6(pi6 pi6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = pi6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
