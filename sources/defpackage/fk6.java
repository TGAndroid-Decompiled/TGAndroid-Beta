package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class fk6 extends m8 {
    public final lk6 p;

    public fk6(lk6 lk6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = lk6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.S0 = null;
    }
}
