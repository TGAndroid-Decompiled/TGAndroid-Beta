package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class qx2 extends m8 {
    public final tx2 o;

    public qx2(tx2 tx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
        View view = xx2Var.h;
        if (view != null) {
            if (view instanceof t5b) {
                ((t5b) view).setScaled(false);
            } else if (view instanceof q5b) {
                ((q5b) view).setScaled(false);
            } else if (view instanceof by2) {
                ((by2) view).setScaled(false);
            }
            xx2Var.h = null;
        }
    }
}
