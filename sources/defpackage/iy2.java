package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class iy2 extends m8 {
    public final ly2 p;

    public iy2(ly2 ly2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ly2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        oy2 oy2Var = this.p.a;
        oy2Var.k = null;
        oy2Var.K = false;
        if (oy2Var.R) {
            oy2Var.b();
        }
        View view = oy2Var.h;
        if (view != null) {
            if (view instanceof qcb) {
                ((qcb) view).setScaled(false);
            } else if (view instanceof ncb) {
                ((ncb) view).setScaled(false);
            } else if (view instanceof sy2) {
                ((sy2) view).setScaled(false);
            }
            oy2Var.h = null;
        }
    }
}
