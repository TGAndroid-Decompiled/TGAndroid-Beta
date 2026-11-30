package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class uw2 extends m8 {
    public final ww2 o;

    public uw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ww2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ax2 ax2Var = this.o.a;
        ax2Var.k = null;
        ax2Var.K = false;
        if (ax2Var.R) {
            ax2Var.b();
        }
    }
}
