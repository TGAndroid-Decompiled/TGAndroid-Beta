package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rx2 extends m8 {
    public final tx2 o;

    public rx2(tx2 tx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = tx2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xx2 xx2Var = this.o.a;
        xx2Var.k = null;
        xx2Var.K = false;
        if (xx2Var.R) {
            xx2Var.b();
        }
    }
}
