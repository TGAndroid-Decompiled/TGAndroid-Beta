package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ub2 extends o8 {
    public final wb2 p;

    public ub2(wb2 wb2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = wb2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        rx1 rx1Var = this.p.K;
        if (rx1Var != null) {
            rx1Var.F6(false, true, 0.0f);
        }
    }
}
