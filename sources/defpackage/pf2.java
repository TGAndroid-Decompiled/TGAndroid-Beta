package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pf2 extends AnimatorListenerAdapter {
    public final byte a;
    public final dg2 b;

    public pf2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                dg2Var.W5.O0 = true;
                dg2Var.invalidate();
                return;
            default:
                dg2Var.setSelectedBackgroundProgress(0.0f);
                return;
        }
    }
}
