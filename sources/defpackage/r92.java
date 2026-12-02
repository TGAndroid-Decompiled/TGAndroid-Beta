package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class r92 extends m8 {
    public final t92 o;

    public r92(t92 t92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = t92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.o.H;
        if (bw1Var != null) {
            bw1Var.y6(false, true, 0.0f);
        }
    }
}
