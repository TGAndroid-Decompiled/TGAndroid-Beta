package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class gc5 extends m8 {
    public final dd5 o;

    public gc5(dd5 dd5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = dd5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        dd5 dd5Var = this.o;
        if (dd5Var.Q4 != this) {
            return;
        }
        dd5Var.Q4 = null;
        AnimatorSet animatorSet = dd5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            dd5Var.P4 = null;
        }
        dd5Var.N1.X = true;
        dd5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(dd5Var.H4, fo.b, 0));
        dd5Var.P4.playTogether(arrayList);
        dd5Var.P4.setDuration(220L);
        dd5Var.P4.addListener(new ei2(this, (byte) 28));
        dd5Var.P4.start();
    }
}
