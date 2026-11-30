package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class pa5 extends m8 {
    public final lb5 o;

    public pa5(lb5 lb5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = lb5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        lb5 lb5Var = this.o;
        if (lb5Var.U4 != this) {
            return;
        }
        lb5Var.U4 = null;
        AnimatorSet animatorSet = lb5Var.T4;
        if (animatorSet != null) {
            animatorSet.cancel();
            lb5Var.T4 = null;
        }
        lb5Var.R1.X = true;
        lb5Var.T4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(lb5Var.L4, sn.b, 0));
        lb5Var.T4.playTogether(arrayList);
        lb5Var.T4.setDuration(220L);
        lb5Var.T4.addListener(new mn2(this, (byte) 26));
        lb5Var.T4.start();
    }
}
