package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ge5 extends AnimatorListenerAdapter {
    public final byte a;
    public final le5 b;

    public ge5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.b.setVisibility(8);
                le5Var.F = false;
                le5Var.G = 0.0f;
                return;
            default:
                le5Var.e.setVisibility(8);
                return;
        }
    }
}
