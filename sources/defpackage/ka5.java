package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ka5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lb5 b;

    public ka5(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                lb5Var.O1.setVisibility(4);
                lb5Var.P1.setVisibility(4);
                lb5Var.N1.setVisibility(4);
                return;
            default:
                lb5Var.a2 = null;
                return;
        }
    }
}
