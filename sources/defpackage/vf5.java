package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vf5 extends m8 {
    public final og5 p;

    public vf5(og5 og5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = og5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        og5 og5Var = this.p;
        if (og5Var.T4 != this) {
            return;
        }
        og5Var.T4 = null;
        AnimatorSet animatorSet = og5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            og5Var.S4 = null;
        }
        og5Var.Q1.X = true;
        og5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(og5Var.K4, fp.b, 0));
        og5Var.S4.playTogether(arrayList);
        og5Var.S4.setDuration(220L);
        og5Var.S4.addListener(new ui4(this, (byte) 9));
        og5Var.S4.start();
    }
}
