package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class bf5 extends o8 {
    public final xf5 p;

    public bf5(xf5 xf5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = xf5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xf5 xf5Var = this.p;
        if (xf5Var.Q4 != this) {
            return;
        }
        xf5Var.Q4 = null;
        AnimatorSet animatorSet = xf5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            xf5Var.P4 = null;
        }
        xf5Var.N1.X = true;
        xf5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(xf5Var.H4, to.b, 0));
        xf5Var.P4.playTogether(arrayList);
        xf5Var.P4.setDuration(220L);
        xf5Var.P4.addListener(new sx4(this, (byte) 5));
        xf5Var.P4.start();
    }
}
