package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jc0 extends AnimatorListenerAdapter {
    public final byte a;
    public final wc0 b;

    public jc0(wc0 wc0Var, byte b) {
        this.a = b;
        this.b = wc0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        wc0 wc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                wc0Var.f = false;
                return;
            default:
                if (wc0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wc0Var.n0(false, f);
                wc0Var.G = false;
                return;
        }
    }
}
