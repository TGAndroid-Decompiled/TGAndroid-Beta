package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class icb extends AnimatorListenerAdapter {
    public final byte a;
    public final jcb b;

    public icb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.E = 1.0f;
                jcbVar.invalidate();
                jcbVar.H = null;
                return;
            case 1:
                jcbVar.m(((Float) jcbVar.w.getAnimatedValue()).floatValue());
                jcbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                jcbVar.G = null;
                return;
        }
    }
}
