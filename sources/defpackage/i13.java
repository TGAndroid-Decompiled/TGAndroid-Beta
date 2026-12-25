package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i13 extends o8 {
    public final j13 p;

    public i13(j13 j13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = j13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        n13 n13Var = this.p.a;
        n13Var.k = null;
        n13Var.K = false;
        if (n13Var.R) {
            n13Var.b();
        }
    }
}
