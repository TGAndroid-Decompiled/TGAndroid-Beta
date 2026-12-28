package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class tf5 extends m8 {
    public final mg5 p;

    public tf5(mg5 mg5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = mg5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        mg5 mg5Var = this.p;
        if (mg5Var.T4 != this) {
            return;
        }
        mg5Var.T4 = null;
        AnimatorSet animatorSet = mg5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            mg5Var.S4 = null;
        }
        mg5Var.Q1.X = true;
        mg5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(mg5Var.K4, fp.b, 0));
        mg5Var.S4.playTogether(arrayList);
        mg5Var.S4.setDuration(220L);
        mg5Var.S4.addListener(new ti4(this, (byte) 9));
        mg5Var.S4.start();
    }
}
