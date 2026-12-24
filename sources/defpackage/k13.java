package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k13 extends o8 {
    public final l13 p;

    public k13(l13 l13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = l13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        p13 p13Var = this.p.a;
        p13Var.k = null;
        p13Var.K = false;
        if (p13Var.R) {
            p13Var.b();
        }
    }
}
