package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lcb extends AnimatorListenerAdapter {
    public final byte a;
    public final mcb b;

    public lcb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                mcbVar.E = 1.0f;
                mcbVar.invalidate();
                mcbVar.H = null;
                return;
            case 1:
                mcbVar.m(((Float) mcbVar.w.getAnimatedValue()).floatValue());
                mcbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                mcbVar.G = null;
                return;
        }
    }
}
