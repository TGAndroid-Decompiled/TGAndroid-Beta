package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rd5 b;

    public oc5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.P2 = null;
                return;
            case 1:
                rd5Var.N1.setVisibility(4);
                rd5Var.O1.setVisibility(4);
                rd5Var.M1.setVisibility(4);
                return;
            default:
                rd5Var.Z1 = null;
                return;
        }
    }
}
