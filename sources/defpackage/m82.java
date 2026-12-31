package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class m82 extends o8 {
    public final o82 p;

    public m82(o82 o82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = o82Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        wu1 wu1Var = this.p.K;
        if (wu1Var != null) {
            wu1Var.F6(false, true, 0.0f);
        }
    }
}
