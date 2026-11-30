package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j6b extends AnimatorListenerAdapter {
    public final byte a;
    public final k6b b;

    public j6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.E = 1.0f;
                k6bVar.invalidate();
                k6bVar.H = null;
                return;
            case 1:
                k6bVar.m(((Float) k6bVar.w.getAnimatedValue()).floatValue());
                k6bVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                k6bVar.G = null;
                return;
        }
    }
}
