package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bc0 extends AnimatorListenerAdapter {
    public final byte a;
    public final oc0 b;

    public bc0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                oc0Var.f = false;
                return;
            default:
                if (oc0Var.G) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                oc0Var.n0(false, f);
                oc0Var.G = false;
                return;
        }
    }
}
