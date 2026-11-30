package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class l95 extends m8 {
    public final ha5 o;

    public l95(ha5 ha5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ha5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ha5 ha5Var = this.o;
        if (ha5Var.U4 != this) {
            return;
        }
        ha5Var.U4 = null;
        AnimatorSet animatorSet = ha5Var.T4;
        if (animatorSet != null) {
            animatorSet.cancel();
            ha5Var.T4 = null;
        }
        ha5Var.R1.X = true;
        ha5Var.T4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(ha5Var.L4, rn.b, 0));
        ha5Var.T4.playTogether(arrayList);
        ha5Var.T4.setDuration(220L);
        ha5Var.T4.addListener(new ln2(this, (byte) 26));
        ha5Var.T4.start();
    }
}
