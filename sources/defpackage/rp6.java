package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rp6 extends o8 {
    public final xp6 p;

    public rp6(xp6 xp6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = xp6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.S0 = null;
    }
}
