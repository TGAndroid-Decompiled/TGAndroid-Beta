package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class bb2 extends o8 {
    public final db2 p;

    public bb2(db2 db2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = db2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zw1 zw1Var = this.p.K;
        if (zw1Var != null) {
            zw1Var.E6(false, true, 0.0f);
        }
    }
}
