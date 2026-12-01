package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ox2 extends m8 {
    public final rx2 o;

    public ox2(rx2 rx2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = rx2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        vx2 vx2Var = this.o.a;
        vx2Var.k = null;
        vx2Var.K = false;
        if (vx2Var.R) {
            vx2Var.b();
        }
        View view = vx2Var.h;
        if (view != null) {
            if (view instanceof y7b) {
                ((y7b) view).setScaled(false);
            } else if (view instanceof v7b) {
                ((v7b) view).setScaled(false);
            } else if (view instanceof zx2) {
                ((zx2) view).setScaled(false);
            }
            vx2Var.h = null;
        }
    }
}
