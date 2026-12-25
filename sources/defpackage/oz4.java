package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oz4 extends AnimatorListenerAdapter {
    public final byte a;
    public final pz4 b;

    public oz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                v28.f(pz4Var.r.a).j(pz4Var.f);
                pz4Var.requestLayout();
                return;
            default:
                pz4Var.d = null;
                pz4Var.a = null;
                pz4Var.b = false;
                return;
        }
    }
}
