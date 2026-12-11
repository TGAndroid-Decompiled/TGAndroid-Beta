package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class be5 extends o8 {
    public final xe5 p;

    public be5(xe5 xe5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = xe5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        xe5 xe5Var = this.p;
        if (xe5Var.Q4 != this) {
            return;
        }
        xe5Var.Q4 = null;
        AnimatorSet animatorSet = xe5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            xe5Var.P4 = null;
        }
        xe5Var.N1.X = true;
        xe5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(xe5Var.H4, so.b, 0));
        xe5Var.P4.playTogether(arrayList);
        xe5Var.P4.setDuration(220L);
        xe5Var.P4.addListener(new ax4(this, (byte) 4));
        xe5Var.P4.start();
    }
}
