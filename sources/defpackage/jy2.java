package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class jy2 extends m8 {
    public final ly2 o;

    public jy2(ly2 ly2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ly2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        py2 py2Var = this.o.a;
        py2Var.k = null;
        py2Var.K = false;
        if (py2Var.R) {
            py2Var.b();
        }
    }
}
