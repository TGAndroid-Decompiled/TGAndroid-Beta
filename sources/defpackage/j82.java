package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class j82 extends m8 {
    public final l82 o;

    public j82(l82 l82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = l82Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        cv1 cv1Var = this.o.H;
        if (cv1Var != null) {
            cv1Var.x6(false, true, 0.0f);
        }
    }
}
