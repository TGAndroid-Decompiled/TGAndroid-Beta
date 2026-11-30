package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tw2 extends m8 {
    public final ww2 o;

    public tw2(ww2 ww2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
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
        View view = ax2Var.h;
        if (view != null) {
            if (view instanceof m5b) {
                ((m5b) view).setScaled(false);
            } else if (view instanceof j5b) {
                ((j5b) view).setScaled(false);
            } else if (view instanceof ex2) {
                ((ex2) view).setScaled(false);
            }
            ax2Var.h = null;
        }
    }
}
