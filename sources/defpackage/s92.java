package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class s92 extends m8 {
    public final u92 o;

    public s92(u92 u92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = u92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        cw1 cw1Var = this.o.H;
        if (cw1Var != null) {
            cw1Var.y6(false, true, 0.0f);
        }
    }
}
