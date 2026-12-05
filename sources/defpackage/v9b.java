package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v9b extends AnimatorListenerAdapter {
    public final byte a;
    public final w9b b;

    public v9b(w9b w9bVar, byte b) {
        this.a = b;
        this.b = w9bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w9b w9bVar = this.b;
        switch (b) {
            case 0:
                w9bVar.E = 1.0f;
                w9bVar.invalidate();
                w9bVar.H = null;
                return;
            case 1:
                w9bVar.m(((Float) w9bVar.w.getAnimatedValue()).floatValue());
                w9bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                w9bVar.G = null;
                return;
        }
    }
}
