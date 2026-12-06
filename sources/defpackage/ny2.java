package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ny2 extends o8 {
    public final py2 p;

    public ny2(py2 py2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = py2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ty2 ty2Var = this.p.a;
        ty2Var.k = null;
        ty2Var.K = false;
        if (ty2Var.R) {
            ty2Var.b();
        }
    }
}
