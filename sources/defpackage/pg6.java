package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class pg6 extends o8 {
    public final vg6 p;

    public pg6(vg6 vg6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = vg6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.S0 = null;
    }
}
