package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class g03 extends o8 {
    public final j03 p;

    public g03(j03 j03Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = j03Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        n03 n03Var = this.p.a;
        n03Var.k = null;
        n03Var.K = false;
        if (n03Var.R) {
            n03Var.b();
        }
        View view = n03Var.h;
        if (view != null) {
            if (view instanceof pkb) {
                ((pkb) view).setScaled(false);
            } else if (view instanceof mkb) {
                ((mkb) view).setScaled(false);
            } else if (view instanceof r03) {
                ((r03) view).setScaled(false);
            }
            n03Var.h = null;
        }
    }
}
