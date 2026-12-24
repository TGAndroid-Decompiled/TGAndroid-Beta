package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lc0 extends AnimatorListenerAdapter {
    public final byte a;
    public final xc0 b;

    public lc0(xc0 xc0Var, byte b) {
        this.a = b;
        this.b = xc0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        xc0 xc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                xc0Var.f = false;
                return;
            default:
                if (xc0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xc0Var.q0(false, f);
                xc0Var.G = false;
                return;
        }
    }
}
