package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ul5 b;

    public tk5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                ul5Var.N1.setVisibility(4);
                ul5Var.O1.setVisibility(4);
                ul5Var.M1.setVisibility(4);
                return;
            default:
                ul5Var.Z1 = null;
                return;
        }
    }
}
