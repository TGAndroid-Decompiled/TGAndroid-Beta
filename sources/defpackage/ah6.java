package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ah6 extends n8 {
    public final gh6 p;

    public ah6(gh6 gh6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = gh6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.P0 = null;
    }
}
