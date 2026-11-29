package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ga5 extends m8 {
    public final db5 o;

    public ga5(db5 db5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.o = db5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        db5 db5Var = this.o;
        if (db5Var.U4 != this) {
            return;
        }
        db5Var.U4 = null;
        AnimatorSet animatorSet = db5Var.T4;
        if (animatorSet != null) {
            animatorSet.cancel();
            db5Var.T4 = null;
        }
        db5Var.R1.X = true;
        db5Var.T4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(db5Var.L4, to.b, 0));
        db5Var.T4.playTogether(arrayList);
        db5Var.T4.setDuration(220L);
        db5Var.T4.addListener(new wh2(this, (byte) 28));
        db5Var.T4.start();
    }
}
