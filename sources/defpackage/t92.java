package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class t92 extends m8 {
    public final v92 p;

    public t92(v92 v92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = v92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.p.K;
        if (yv1Var != null) {
            yv1Var.F6(false, true, 0.0f);
        }
    }
}
