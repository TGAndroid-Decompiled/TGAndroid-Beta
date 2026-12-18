package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class uj5 extends o8 {
    public final rk5 p;

    public uj5(rk5 rk5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = rk5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        rk5 rk5Var = this.p;
        if (rk5Var.T4 != this) {
            return;
        }
        rk5Var.T4 = null;
        AnimatorSet animatorSet = rk5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            rk5Var.S4 = null;
        }
        rk5Var.Q1.X = true;
        rk5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(rk5Var.K4, uo.b, 0));
        rk5Var.S4.playTogether(arrayList);
        rk5Var.S4.setDuration(220L);
        rk5Var.S4.addListener(new g15(this, (byte) 6));
        rk5Var.S4.start();
    }
}
