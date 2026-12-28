package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class kj6 extends m8 {
    public final qj6 p;

    public kj6(qj6 qj6Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = qj6Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        this.p.S0 = null;
    }
}
