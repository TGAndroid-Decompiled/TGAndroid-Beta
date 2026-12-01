package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lb0 extends AnimatorListenerAdapter {
    public final byte a;
    public final yb0 b;

    public lb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                yb0Var.f = false;
                return;
            default:
                if (yb0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                yb0Var.m0(false, f);
                yb0Var.G = false;
                return;
        }
    }
}
