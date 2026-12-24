package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mf5 extends o8 {
    public final jg5 p;

    public mf5(jg5 jg5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = jg5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        jg5 jg5Var = this.p;
        if (jg5Var.Q4 != this) {
            return;
        }
        jg5Var.Q4 = null;
        AnimatorSet animatorSet = jg5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            jg5Var.P4 = null;
        }
        jg5Var.N1.X = true;
        jg5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(jg5Var.H4, to.b, 0));
        jg5Var.P4.playTogether(arrayList);
        jg5Var.P4.setDuration(220L);
        jg5Var.P4.addListener(new xx4(this, (byte) 5));
        jg5Var.P4.start();
    }
}
