package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final og5 b;

    public jf5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.P2 = null;
                return;
            case 1:
                og5Var.N1.setVisibility(4);
                og5Var.O1.setVisibility(4);
                og5Var.M1.setVisibility(4);
                return;
            default:
                og5Var.Z1 = null;
                return;
        }
    }
}
