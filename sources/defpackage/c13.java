package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class c13 extends o8 {
    public final d13 p;

    public c13(d13 d13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = d13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        h13 h13Var = this.p.a;
        h13Var.k = null;
        h13Var.K = false;
        if (h13Var.R) {
            h13Var.b();
        }
    }
}
