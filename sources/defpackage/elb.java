package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class elb extends AnimatorListenerAdapter {
    public final byte a;
    public final flb b;

    public elb(flb flbVar, byte b) {
        this.a = b;
        this.b = flbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        flb flbVar = this.b;
        switch (b) {
            case 0:
                flbVar.H = 1.0f;
                flbVar.invalidate();
                flbVar.K = null;
                return;
            case 1:
                flbVar.m(((Float) flbVar.w.getAnimatedValue()).floatValue());
                flbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                flbVar.J = null;
                return;
        }
    }
}
