package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i13 extends o8 {
    public final l13 p;

    public i13(l13 l13Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = l13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        p13 p13Var = this.p.a;
        p13Var.k = null;
        p13Var.K = false;
        if (p13Var.R) {
            p13Var.b();
        }
        View view = p13Var.h;
        if (view != null) {
            if (view instanceof mmb) {
                ((mmb) view).setScaled(false);
            } else if (view instanceof jmb) {
                ((jmb) view).setScaled(false);
            } else if (view instanceof t13) {
                ((t13) view).setScaled(false);
            }
            p13Var.h = null;
        }
    }
}
