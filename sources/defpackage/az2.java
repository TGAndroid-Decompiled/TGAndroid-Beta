package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class az2 extends o8 {
    public final bz2 p;

    public az2(bz2 bz2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = bz2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fz2 fz2Var = this.p.a;
        fz2Var.k = null;
        fz2Var.K = false;
        if (fz2Var.R) {
            fz2Var.b();
        }
    }
}
