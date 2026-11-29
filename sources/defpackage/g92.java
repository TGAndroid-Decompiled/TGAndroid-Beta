package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class g92 extends m8 {
    public final i92 o;

    public g92(i92 i92Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = i92Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.o.H;
        if (zv1Var != null) {
            zv1Var.y6(false, true, 0.0f);
        }
    }
}
