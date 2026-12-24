package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dmb extends AnimatorListenerAdapter {
    public final byte a;
    public final emb b;

    public dmb(emb embVar, byte b) {
        this.a = b;
        this.b = embVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        emb embVar = this.b;
        switch (b) {
            case 0:
                embVar.H = 1.0f;
                embVar.invalidate();
                embVar.K = null;
                return;
            case 1:
                embVar.m(((Float) embVar.w.getAnimatedValue()).floatValue());
                embVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                embVar.J = null;
                return;
        }
    }
}
