package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ic5 extends m8 {
    public final fd5 o;

    public ic5(fd5 fd5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = fd5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fd5 fd5Var = this.o;
        if (fd5Var.Q4 != this) {
            return;
        }
        fd5Var.Q4 = null;
        AnimatorSet animatorSet = fd5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            fd5Var.P4 = null;
        }
        fd5Var.N1.X = true;
        fd5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(fd5Var.H4, go.b, 0));
        fd5Var.P4.playTogether(arrayList);
        fd5Var.P4.setDuration(220L);
        fd5Var.P4.addListener(new fi2(this, (byte) 28));
        fd5Var.P4.start();
    }
}
