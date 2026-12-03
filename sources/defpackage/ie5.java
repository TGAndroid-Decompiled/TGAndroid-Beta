package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ie5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ne5 b;

    public ie5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.b.setVisibility(8);
                ne5Var.F = false;
                ne5Var.G = 0.0f;
                return;
            default:
                ne5Var.e.setVisibility(8);
                return;
        }
    }
}
