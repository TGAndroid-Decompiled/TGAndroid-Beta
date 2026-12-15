package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ah5 b;

    public vg5(ah5 ah5Var, byte b) {
        this.a = b;
        this.b = ah5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ah5 ah5Var = this.b;
        switch (b) {
            case 0:
                ah5Var.b.setVisibility(8);
                ah5Var.F = false;
                ah5Var.G = 0.0f;
                return;
            default:
                ah5Var.e.setVisibility(8);
                return;
        }
    }
}
