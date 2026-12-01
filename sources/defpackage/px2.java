package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class px2 extends m8 {
    public final rx2 o;

    public px2(rx2 rx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = rx2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vx2 vx2Var = this.o.a;
        vx2Var.k = null;
        vx2Var.K = false;
        if (vx2Var.R) {
            vx2Var.b();
        }
    }
}
