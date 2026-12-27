package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ud0 extends AnimatorListenerAdapter {
    public final byte a;
    public final ge0 b;

    public ud0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ge0Var.f = false;
                return;
            default:
                if (ge0Var.J) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ge0Var.x0(false, f);
                ge0Var.J = false;
                return;
        }
    }
}
