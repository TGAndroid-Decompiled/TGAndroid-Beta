package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class qc5 extends n8 {
    public final nd5 p;

    public qc5(nd5 nd5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = nd5Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        nd5 nd5Var = this.p;
        if (nd5Var.Q4 != this) {
            return;
        }
        nd5Var.Q4 = null;
        AnimatorSet animatorSet = nd5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            nd5Var.P4 = null;
        }
        nd5Var.N1.X = true;
        nd5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(nd5Var.H4, go.b, 0));
        nd5Var.P4.playTogether(arrayList);
        nd5Var.P4.setDuration(220L);
        nd5Var.P4.addListener(new sw4(this, (byte) 2));
        nd5Var.P4.start();
    }
}
