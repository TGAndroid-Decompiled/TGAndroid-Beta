package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mc5 b;

    public hc5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.b.setVisibility(8);
                mc5Var.F = false;
                mc5Var.G = 0.0f;
                return;
            default:
                mc5Var.e.setVisibility(8);
                return;
        }
    }
}
