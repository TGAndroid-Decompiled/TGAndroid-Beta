package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ieb extends AnimatorListenerAdapter {
    public final byte a;
    public final jeb b;

    public ieb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.E = 1.0f;
                jebVar.invalidate();
                jebVar.H = null;
                return;
            case 1:
                jebVar.m(((Float) jebVar.w.getAnimatedValue()).floatValue());
                jebVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                jebVar.G = null;
                return;
        }
    }
}
