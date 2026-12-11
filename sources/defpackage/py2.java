package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class py2 extends o8 {
    public final ry2 p;

    public py2(ry2 ry2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ry2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vy2 vy2Var = this.p.a;
        vy2Var.k = null;
        vy2Var.K = false;
        if (vy2Var.R) {
            vy2Var.b();
        }
    }
}
