package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k82 extends m8 {
    public final m82 o;

    public k82(m82 m82Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = m82Var;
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
