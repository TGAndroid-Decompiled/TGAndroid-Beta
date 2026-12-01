package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class e92 extends m8 {
    public final g92 o;

    public e92(g92 g92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = g92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ov1 ov1Var = this.o.H;
        if (ov1Var != null) {
            ov1Var.x6(false, true, 0.0f);
        }
    }
}
