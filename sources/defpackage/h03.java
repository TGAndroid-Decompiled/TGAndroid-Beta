package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class h03 extends o8 {
    public final j03 p;

    public h03(j03 j03Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = j03Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        n03 n03Var = this.p.a;
        n03Var.k = null;
        n03Var.K = false;
        if (n03Var.R) {
            n03Var.b();
        }
    }
}
