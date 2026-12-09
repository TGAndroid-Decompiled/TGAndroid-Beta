package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class aa2 extends o8 {
    public final ca2 p;

    public aa2(ca2 ca2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ca2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        kw1 kw1Var = this.p.H;
        if (kw1Var != null) {
            kw1Var.y6(false, true, 0.0f);
        }
    }
}
