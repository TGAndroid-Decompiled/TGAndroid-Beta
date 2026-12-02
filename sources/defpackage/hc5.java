package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class hc5 extends m8 {
    public final ed5 o;

    public hc5(ed5 ed5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = ed5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        ed5 ed5Var = this.o;
        if (ed5Var.Q4 != this) {
            return;
        }
        ed5Var.Q4 = null;
        AnimatorSet animatorSet = ed5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            ed5Var.P4 = null;
        }
        ed5Var.N1.X = true;
        ed5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(ed5Var.H4, fo.b, 0));
        ed5Var.P4.playTogether(arrayList);
        ed5Var.P4.setDuration(220L);
        ed5Var.P4.addListener(new ei2(this, (byte) 28));
        ed5Var.P4.start();
    }
}
