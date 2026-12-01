package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p7b extends AnimatorListenerAdapter {
    public final byte a;
    public final q7b b;

    public p7b(q7b q7bVar, byte b) {
        this.a = b;
        this.b = q7bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q7b q7bVar = this.b;
        switch (b) {
            case 0:
                q7bVar.E = 1.0f;
                q7bVar.invalidate();
                q7bVar.H = null;
                return;
            case 1:
                q7bVar.m(((Float) q7bVar.w.getAnimatedValue()).floatValue());
                q7bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                q7bVar.G = null;
                return;
        }
    }
}
