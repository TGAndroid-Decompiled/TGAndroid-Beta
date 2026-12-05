package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class r92 extends n8 {
    public final t92 p;

    public r92(t92 t92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = t92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.p.H;
        if (bw1Var != null) {
            bw1Var.y6(false, true, 0.0f);
        }
    }
}
