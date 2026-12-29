package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hcb extends AnimatorListenerAdapter {
    public final byte a;
    public final icb b;

    public hcb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.H = 1.0f;
                icbVar.invalidate();
                icbVar.K = null;
                return;
            case 1:
                icbVar.m(((Float) icbVar.w.getAnimatedValue()).floatValue());
                icbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                icbVar.J = null;
                return;
        }
    }
}
