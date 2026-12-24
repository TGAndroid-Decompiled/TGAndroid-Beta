package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class cl5 extends o8 {
    public final yl5 p;

    public cl5(yl5 yl5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = yl5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        yl5 yl5Var = this.p;
        if (yl5Var.T4 != this) {
            return;
        }
        yl5Var.T4 = null;
        AnimatorSet animatorSet = yl5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            yl5Var.S4 = null;
        }
        yl5Var.Q1.X = true;
        yl5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(yl5Var.K4, up.b, 0));
        yl5Var.S4.playTogether(arrayList);
        yl5Var.S4.setDuration(220L);
        yl5Var.S4.addListener(new so4(this, (byte) 8));
        yl5Var.S4.start();
    }
}
