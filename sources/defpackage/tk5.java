package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tk5 extends o8 {
    public final pl5 p;

    public tk5(pl5 pl5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = pl5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        pl5 pl5Var = this.p;
        if (pl5Var.T4 != this) {
            return;
        }
        pl5Var.T4 = null;
        AnimatorSet animatorSet = pl5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            pl5Var.S4 = null;
        }
        pl5Var.Q1.X = true;
        pl5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(pl5Var.K4, sp.b, 0));
        pl5Var.S4.playTogether(arrayList);
        pl5Var.S4.setDuration(220L);
        pl5Var.S4.addListener(new jo4(this, (byte) 8));
        pl5Var.S4.start();
    }
}
