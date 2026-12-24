package defpackage;

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class cc2 extends o8 {
    public final ec2 p;

    public cc2(ec2 ec2Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = ec2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yx1 yx1Var = this.p.K;
        if (yx1Var != null) {
            yx1Var.E6(false, true, 0.0f);
        }
    }
}
