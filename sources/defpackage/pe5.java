package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pe5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ue5 b;

    public pe5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                ue5Var.b.setVisibility(8);
                ue5Var.F = false;
                ue5Var.G = 0.0f;
                return;
            default:
                ue5Var.e.setVisibility(8);
                return;
        }
    }
}
